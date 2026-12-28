package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.BottomTab
import com.example.ui.GordiViewModel
import com.example.ui.components.CreationPreviewDialog
import com.example.ui.components.shareText
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.CreateScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.theme.CrispBorderBlue
import com.example.ui.theme.GordiVibeTheme
import com.example.ui.theme.IceWhiteBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalSapphire
import com.example.ui.theme.SlateBlueText
import com.example.ui.theme.SoftBlueTint

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        setContent {
            GordiVibeTheme {
                GordiVibeApp()
            }
        }
    }
}

@Composable
fun GordiVibeApp(
    viewModel: GordiViewModel = viewModel(),
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val savedCreations by viewModel.savedCreations.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val activeSubject by viewModel.activeSubject.collectAsStateWithLifecycle()
    val chatInput by viewModel.chatInput.collectAsStateWithLifecycle()
    val pendingChatImageUri by viewModel.pendingChatImageUri.collectAsStateWithLifecycle()
    val isChatLoading by viewModel.isChatLoading.collectAsStateWithLifecycle()

    val activeCreateMode by viewModel.activeCreateMode.collectAsStateWithLifecycle()
    val createImageUri by viewModel.createImageUri.collectAsStateWithLifecycle()
    val selectedStyle by viewModel.selectedStyle.collectAsStateWithLifecycle()
    val selectedMotion by viewModel.selectedMotion.collectAsStateWithLifecycle()
    val selectedDurationSec by viewModel.selectedDurationSec.collectAsStateWithLifecycle()
    val selectedCelebrityScene by viewModel.selectedCelebrityScene.collectAsStateWithLifecycle()
    val selectedVibeTemplate by viewModel.selectedVibeTemplate.collectAsStateWithLifecycle()
    val createPrompt by viewModel.createPrompt.collectAsStateWithLifecycle()
    val createResultState by viewModel.createResultState.collectAsStateWithLifecycle()
    val previewingCreation by viewModel.previewingCreation.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    // Return to Home tab on system back when on secondary tabs
    BackHandler(enabled = currentTab != BottomTab.HOME) {
        viewModel.selectTab(BottomTab.HOME)
    }

    LaunchedEffect(snackbarMessage) {
        val message = snackbarMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(message)
        viewModel.consumeMessage()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = IceWhiteBg,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            Surface(
                color = PureWhite,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, CrispBorderBlue),
            ) {
                NavigationBar(
                    containerColor = PureWhite,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets.navigationBars,
                ) {
                    BottomTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationBarItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label,
                                )
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = RoyalSapphire,
                                selectedTextColor = RoyalSapphire,
                                unselectedIconColor = SlateBlueText,
                                unselectedTextColor = SlateBlueText,
                                indicatorColor = SoftBlueTint,
                            ),
                            modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}"),
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
                when (tab) {
                    BottomTab.HOME -> HomeScreen(
                        preferences = preferences,
                        recentCreations = savedCreations,
                        statusNotice = viewModel.aiStatusNotice,
                        onSelectLanguage = viewModel::setLanguage,
                        onOpenAskAm = viewModel::openChatWithSubject,
                        onOpenCreateMode = viewModel::openCreateMode,
                        onPreviewCreation = viewModel::openPreview,
                    )

                    BottomTab.CREATE -> CreateScreen(
                        mode = activeCreateMode,
                        imageUri = createImageUri,
                        selectedStyle = selectedStyle,
                        selectedMotion = selectedMotion,
                        durationSec = selectedDurationSec,
                        selectedCelebrityScene = selectedCelebrityScene,
                        selectedVibeTemplate = selectedVibeTemplate,
                        prompt = createPrompt,
                        autoPlayMotion = preferences.autoPlayMotion,
                        resultState = createResultState,
                        statusNotice = viewModel.aiStatusNotice,
                        onSelectMode = viewModel::setCreateMode,
                        onImagePicked = viewModel::setCreateImage,
                        onSelectStyle = viewModel::selectStyle,
                        onSelectMotion = viewModel::selectMotion,
                        onSelectDuration = viewModel::selectDuration,
                        onSelectCelebrityScene = viewModel::selectCelebrityScene,
                        onSelectVibeTemplate = viewModel::selectVibeTemplate,
                        onPromptChange = viewModel::updateCreatePrompt,
                        onGenerate = viewModel::generateCreation,
                        onSaveCreation = viewModel::saveCreationAgain,
                    )

                    BottomTab.CHAT -> ChatScreen(
                        messages = chatMessages,
                        activeSubject = activeSubject,
                        language = preferences.defaultLanguage,
                        inputText = chatInput,
                        pendingImageUri = pendingChatImageUri,
                        isLoading = isChatLoading,
                        statusNotice = viewModel.aiStatusNotice,
                        onSelectLanguage = viewModel::setLanguage,
                        onSelectSubject = viewModel::selectSubject,
                        onInputChange = viewModel::updateChatInput,
                        onImagePicked = viewModel::setPendingChatImage,
                        onSend = viewModel::sendChatMessage,
                        onClearChat = viewModel::clearChat,
                        onCopied = { viewModel.showMessage("Answer copied!") },
                    )

                    BottomTab.PROFILE -> ProfileScreen(
                        preferences = preferences,
                        savedCreations = savedCreations,
                        onUpdateName = viewModel::setDisplayName,
                        onSelectLanguage = viewModel::setLanguage,
                        onSelectFavoriteSubject = viewModel::setFavoriteSubject,
                        onToggleAutoPlay = viewModel::setAutoPlayMotion,
                        onPreviewCreation = viewModel::openPreview,
                        onDeleteCreation = viewModel::deleteCreation,
                    )
                }
            }
        }
    }

    previewingCreation?.let { item ->
        CreationPreviewDialog(
            item = item,
            onDismiss = viewModel::closePreview,
            onShare = {
                shareText(
                    context = context,
                    title = item.title,
                    body = item.resultSummary,
                )
            },
            onDelete = { viewModel.deleteCreation(item.id) },
        )
    }
}
