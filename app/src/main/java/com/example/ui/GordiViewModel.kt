package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiRepository
import com.example.data.GordiDatabase
import com.example.data.LocalStorageRepository
import com.example.data.SampleAiRepository
import com.example.data.UserPreferencesStore
import com.example.model.AppLanguage
import com.example.model.BottomTab
import com.example.model.CameraMotion
import com.example.model.CelebrityScene
import com.example.model.ChatMessage
import com.example.model.CreateMode
import com.example.model.CreateResultState
import com.example.model.CreationItem
import com.example.model.Subject
import com.example.model.TransformStyle
import com.example.model.UserPreferences
import com.example.model.VibeTemplate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class GordiViewModel(application: Application) : AndroidViewModel(application) {
    private val aiRepository: AiRepository = SampleAiRepository()
    private val prefsStore = UserPreferencesStore(application)
    private val storage = LocalStorageRepository(GordiDatabase.getInstance(application))

    val aiStatusNotice: String = aiRepository.statusNotice

    val preferences: StateFlow<UserPreferences> = prefsStore.preferences.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserPreferences(),
    )

    val savedCreations: StateFlow<List<CreationItem>> = storage.creations.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    val chatMessages: StateFlow<List<ChatMessage>> = storage.messages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    private val _currentTab = MutableStateFlow(BottomTab.HOME)
    val currentTab: StateFlow<BottomTab> = _currentTab.asStateFlow()

    private val _activeCreateMode = MutableStateFlow(CreateMode.TRANSFORM_PICTURE)
    val activeCreateMode: StateFlow<CreateMode> = _activeCreateMode.asStateFlow()

    private val _activeSubject = MutableStateFlow(Subject.ALL)
    val activeSubject: StateFlow<Subject> = _activeSubject.asStateFlow()

    private val _chatInput = MutableStateFlow("")
    val chatInput: StateFlow<String> = _chatInput.asStateFlow()

    private val _pendingChatImageUri = MutableStateFlow<String?>(null)
    val pendingChatImageUri: StateFlow<String?> = _pendingChatImageUri.asStateFlow()

    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    // Create Studio state
    private val _createImageUri = MutableStateFlow<String?>(null)
    val createImageUri: StateFlow<String?> = _createImageUri.asStateFlow()

    private val _selectedStyle = MutableStateFlow(TransformStyle.ROYAL)
    val selectedStyle: StateFlow<TransformStyle> = _selectedStyle.asStateFlow()

    private val _selectedMotion = MutableStateFlow(CameraMotion.ZOOM_IN)
    val selectedMotion: StateFlow<CameraMotion> = _selectedMotion.asStateFlow()

    private val _selectedDurationSec = MutableStateFlow(10)
    val selectedDurationSec: StateFlow<Int> = _selectedDurationSec.asStateFlow()

    private val _selectedCelebrityScene = MutableStateFlow(CelebrityScene.BLUE_CARPET)
    val selectedCelebrityScene: StateFlow<CelebrityScene> = _selectedCelebrityScene.asStateFlow()

    private val _selectedVibeTemplate = MutableStateFlow(VibeTemplate.AFRO_COMIC)
    val selectedVibeTemplate: StateFlow<VibeTemplate> = _selectedVibeTemplate.asStateFlow()

    private val _createPrompt = MutableStateFlow("")
    val createPrompt: StateFlow<String> = _createPrompt.asStateFlow()

    private val _createResultState = MutableStateFlow<CreateResultState>(CreateResultState.Idle)
    val createResultState: StateFlow<CreateResultState> = _createResultState.asStateFlow()

    private val _previewingCreation = MutableStateFlow<CreationItem?>(null)
    val previewingCreation: StateFlow<CreationItem?> = _previewingCreation.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun selectTab(tab: BottomTab) {
        _currentTab.value = tab
    }

    fun openCreateMode(mode: CreateMode) {
        _activeCreateMode.value = mode
        _createResultState.value = CreateResultState.Idle
        _currentTab.value = BottomTab.CREATE
    }

    fun openChatWithSubject(subject: Subject, prefillPrompt: Boolean = false) {
        _activeSubject.value = subject
        if (prefillPrompt) {
            val lang = preferences.value.defaultLanguage
            _chatInput.value = if (lang == AppLanguage.PIDGIN) subject.samplePromptPidgin else subject.samplePromptEn
        }
        _currentTab.value = BottomTab.CHAT
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsStore.setDefaultLanguage(language)
        }
    }

    fun setDisplayName(name: String) {
        viewModelScope.launch {
            prefsStore.setDisplayName(name)
            showMessage("Profile name updated")
        }
    }

    fun setFavoriteSubject(subject: Subject) {
        viewModelScope.launch {
            prefsStore.setFavoriteSubject(subject)
        }
    }

    fun setAutoPlayMotion(enabled: Boolean) {
        viewModelScope.launch {
            prefsStore.setAutoPlayMotion(enabled)
        }
    }

    fun selectSubject(subject: Subject) {
        _activeSubject.value = subject
    }

    fun updateChatInput(value: String) {
        _chatInput.value = value
    }

    fun setPendingChatImage(uri: Uri?) {
        _pendingChatImageUri.value = uri?.toString()
    }

    fun sendChatMessage(overrideText: String? = null) {
        val raw = (overrideText ?: _chatInput.value).trim()
        val imageUri = _pendingChatImageUri.value
        if (raw.isEmpty() && imageUri == null) return
        if (_isChatLoading.value) return

        val questionText = raw.ifEmpty { "Please solve the question in this uploaded photo step by step." }
        val subject = _activeSubject.value
        val language = preferences.value.defaultLanguage

        _chatInput.value = ""
        _pendingChatImageUri.value = null
        _isChatLoading.value = true

        viewModelScope.launch {
            try {
                val userMessage = ChatMessage(
                    id = UUID.randomUUID().toString(),
                    isUser = true,
                    text = questionText,
                    subject = subject,
                    language = language,
                    imageUri = imageUri,
                    isSamplePreview = false,
                )
                storage.saveMessage(userMessage)
                prefsStore.incrementQuestionsAsked()

                val reply = aiRepository.askAm(
                    question = questionText,
                    subject = subject,
                    language = language,
                    imageUri = imageUri,
                )
                storage.saveMessage(reply)
            } catch (e: Exception) {
                showMessage(e.localizedMessage ?: "Unable to answer right now.")
            } finally {
                _isChatLoading.value = false
            }
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            storage.clearChat()
            showMessage("Chat cleared")
        }
    }

    fun setCreateMode(mode: CreateMode) {
        _activeCreateMode.value = mode
        _createResultState.value = CreateResultState.Idle
    }

    fun setCreateImage(uri: Uri?) {
        _createImageUri.value = uri?.toString()
    }

    fun selectStyle(style: TransformStyle) {
        _selectedStyle.value = style
    }

    fun selectMotion(motion: CameraMotion) {
        _selectedMotion.value = motion
    }

    fun selectDuration(seconds: Int) {
        _selectedDurationSec.value = seconds
    }

    fun selectCelebrityScene(scene: CelebrityScene) {
        _selectedCelebrityScene.value = scene
    }

    fun selectVibeTemplate(template: VibeTemplate) {
        _selectedVibeTemplate.value = template
        if (_createPrompt.value.isBlank()) {
            _createPrompt.value = template.samplePrompt
        }
    }

    fun updateCreatePrompt(text: String) {
        _createPrompt.value = text
    }

    fun generateCreation() {
        val mode = _activeCreateMode.value
        val prompt = _createPrompt.value
        val imageUri = _createImageUri.value
        val lang = preferences.value.defaultLanguage

        viewModelScope.launch {
            _createResultState.value = CreateResultState.Generating
            try {
                val result = when (mode) {
                    CreateMode.TRANSFORM_PICTURE -> aiRepository.transformPicture(
                        style = _selectedStyle.value,
                        prompt = prompt,
                        imageUri = imageUri,
                    )
                    CreateMode.PICTURE_TO_VIDEO -> aiRepository.transformToVideo(
                        style = _selectedStyle.value,
                        motion = _selectedMotion.value,
                        durationSec = _selectedDurationSec.value,
                        prompt = prompt,
                        imageUri = imageUri,
                    )
                    CreateMode.MEET_CELEBRITY -> aiRepository.meetCelebrity(
                        scene = _selectedCelebrityScene.value,
                        caption = prompt,
                        imageUri = imageUri,
                    )
                    CreateMode.VIBE_AM -> aiRepository.createVibe(
                        template = _selectedVibeTemplate.value,
                        prompt = prompt,
                        language = lang,
                    )
                }
                _createResultState.value = CreateResultState.Ready(result)
                storage.saveCreation(result)
            } catch (e: Exception) {
                _createResultState.value = CreateResultState.Error(
                    e.localizedMessage ?: "Preview generation failed."
                )
            }
        }
    }

    fun saveCreationAgain(item: CreationItem) {
        viewModelScope.launch {
            storage.saveCreation(item)
            showMessage("Saved to Profile Creations!")
        }
    }

    fun deleteCreation(id: String) {
        viewModelScope.launch {
            storage.deleteCreation(id)
            if (_previewingCreation.value?.id == id) {
                _previewingCreation.value = null
            }
            showMessage("Creation removed")
        }
    }

    fun openPreview(item: CreationItem) {
        _previewingCreation.value = item
    }

    fun closePreview() {
        _previewingCreation.value = null
    }

    fun showMessage(msg: String) {
        _snackbarMessage.value = msg
    }

    fun consumeMessage() {
        _snackbarMessage.value = null
    }
}
