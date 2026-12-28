package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.Subject
import com.example.ui.components.LanguagePillToggle
import com.example.ui.components.SamplePreviewNoticeBanner
import com.example.ui.theme.CrispBorderBlue
import com.example.ui.theme.DeepRoyalInk
import com.example.ui.theme.ElectricAzure
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalGoldAccent
import com.example.ui.theme.RoyalGoldContainer
import com.example.ui.theme.RoyalSapphire
import com.example.ui.theme.ScreenWashGradient
import com.example.ui.theme.SlateBlueText
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftCloudBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

@Composable
fun ChatScreen(
    messages: List<ChatMessage>,
    activeSubject: Subject,
    language: AppLanguage,
    inputText: String,
    pendingImageUri: String?,
    isLoading: Boolean,
    statusNotice: String,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectSubject: (Subject) -> Unit,
    onInputChange: (String) -> Unit,
    onImagePicked: (android.net.Uri?) -> Unit,
    onSend: (String?) -> Unit,
    onClearChat: () -> Unit,
    onCopied: () -> Unit,
) {
    val listState = rememberLazyListState()
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onImagePicked(uri)
    }

    LaunchedEffect(messages.size, isLoading) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenWashGradient)
            .imePadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
        ) {
            // Top Chat Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PureWhite)
                    .padding(start = 16.dp, end = 8.dp, top = 10.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Ask Am Tutor",
                            style = MaterialTheme.typography.headlineSmall,
                            color = DeepRoyalInk,
                        )
                        Text(
                            text = if (language == AppLanguage.PIDGIN) {
                                "Ask in Pidgin or snap question photo"
                            } else {
                                "Step-by-step teacher · All subjects"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricAzure,
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        LanguagePillToggle(selected = language, onSelect = onSelectLanguage)
                        if (messages.isNotEmpty()) {
                            IconButton(
                                onClick = onClearChat,
                                modifier = Modifier.testTag("chat_clear_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteSweep,
                                    contentDescription = "Clear chat",
                                    tint = SlateBlueText,
                                )
                            }
                        }
                    }
                }

                // Subject Selector Pills
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(Subject.entries) { subject ->
                        val isSelected = subject == activeSubject
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectSubject(subject) },
                            label = { Text(subject.shortName) },
                            leadingIcon = {
                                Icon(
                                    imageVector = subject.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = SoftCloudBg,
                                labelColor = SlateBlueText,
                                iconColor = RoyalSapphire,
                                selectedContainerColor = RoyalSapphire,
                                selectedLabelColor = PureWhite,
                                selectedLeadingIconColor = PureWhite,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = CrispBorderBlue,
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("chat_subject_${subject.name.lowercase()}"),
                        )
                    }
                }

                SamplePreviewNoticeBanner(
                    notice = statusNotice,
                    compact = true,
                    modifier = Modifier.padding(end = 8.dp),
                )
            }

            // Messages List
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (messages.isEmpty()) {
                    item {
                        AskAmEmptyState(
                            activeSubject = activeSubject,
                            language = language,
                            onPickStarter = { prompt -> onSend(prompt) },
                            onPickPhoto = {
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                        )
                    }
                } else {
                    items(messages, key = { it.id }) { msg ->
                        if (msg.isUser) {
                            UserMessageBubble(msg)
                        } else {
                            TeacherMessageCard(
                                msg = msg,
                                onCopy = {
                                    val fullText = buildString {
                                        appendLine(msg.text)
                                        msg.steps.forEach { appendLine("${it.heading}: ${it.body}") }
                                        msg.formulaOrRule?.let { appendLine("Formula: $it") }
                                        msg.finalAnswer?.let { appendLine("Final Answer: $it") }
                                        msg.teacherTip?.let { appendLine("Tip: $it") }
                                    }.trim()
                                    clipboard.setText(AnnotatedString(fullText))
                                    onCopied()
                                },
                                onFollowUp = { followUp -> onSend(followUp) },
                            )
                        }
                    }
                }

                if (isLoading) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = PureWhite,
                            border = BorderStroke(1.dp, CrispBorderBlue),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = RoyalSapphire,
                                )
                                Text(
                                    text = if (language == AppLanguage.PIDGIN) {
                                        "Teacher dey break am down..."
                                    } else {
                                        "Preparing step-by-step explanation..."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueText,
                                )
                            }
                        }
                    }
                }
            }

            // Sticky Bottom Composer
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = PureWhite,
                shadowElevation = 6.dp,
                border = BorderStroke(1.dp, CrispBorderBlue),
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                    if (!pendingImageUri.isNullOrBlank()) {
                        Surface(
                            modifier = Modifier.padding(bottom = 8.dp),
                            shape = RoundedCornerShape(14.dp),
                            color = SoftBlueTint,
                        ) {
                            Row(
                                modifier = Modifier.padding(6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                AsyncImage(
                                    model = pendingImageUri,
                                    contentDescription = "Question photo preview",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                )
                                Text(
                                    text = "Question photo attached",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = RoyalSapphire,
                                    modifier = Modifier.weight(1f),
                                )
                                IconButton(
                                    onClick = { onImagePicked(null) },
                                    modifier = Modifier.testTag("chat_remove_photo_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Remove photo",
                                        tint = SlateBlueText,
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        IconButton(
                            onClick = {
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(SoftBlueTint)
                                .testTag("chat_upload_photo_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AddPhotoAlternate,
                                contentDescription = "Upload photo of a question",
                                tint = RoyalSapphire,
                            )
                        }

                        OutlinedTextField(
                            value = inputText,
                            onValueChange = onInputChange,
                            placeholder = {
                                Text(
                                    text = if (language == AppLanguage.PIDGIN) {
                                        "Ask any question here..."
                                    } else {
                                        "Ask any school question..."
                                    },
                                    color = SlateBlueText.copy(alpha = 0.7f),
                                )
                            },
                            maxLines = 3,
                            shape = RoundedCornerShape(22.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = SoftCloudBg,
                                unfocusedContainerColor = SoftCloudBg,
                                focusedBorderColor = RoyalSapphire,
                                unfocusedBorderColor = CrispBorderBlue,
                                focusedTextColor = DeepRoyalInk,
                                unfocusedTextColor = DeepRoyalInk,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("chat_input_field"),
                        )

                        IconButton(
                            onClick = { onSend(null) },
                            enabled = !isLoading && (inputText.isNotBlank() || pendingImageUri != null),
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(
                                    if (!isLoading && (inputText.isNotBlank() || pendingImageUri != null)) {
                                        RoyalSapphire
                                    } else {
                                        SoftBlueTint
                                    }
                                )
                                .testTag("chat_send_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = "Send question",
                                tint = if (!isLoading && (inputText.isNotBlank() || pendingImageUri != null)) {
                                    PureWhite
                                } else {
                                    SlateBlueText.copy(alpha = 0.5f)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AskAmEmptyState(
    activeSubject: Subject,
    language: AppLanguage,
    onPickStarter: (String) -> Unit,
    onPickPhoto: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Surface(
            modifier = Modifier.size(68.dp),
            shape = RoundedCornerShape(22.dp),
            color = SoftBlueTint,
            border = BorderStroke(1.dp, CrispBorderBlue),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = null,
                    tint = RoyalSapphire,
                    modifier = Modifier.size(34.dp),
                )
            }
        }
        Text(
            text = if (language == AppLanguage.PIDGIN) {
                "Wetin you wan learn today?"
            } else {
                "Your Step-by-Step AI Teacher"
            },
            style = MaterialTheme.typography.headlineSmall,
            color = DeepRoyalInk,
        )
        Text(
            text = if (language == AppLanguage.PIDGIN) {
                "Type your Mathematics, Physics, Chemistry, Biology or English question — or snap photo make I explain am step by step!"
            } else {
                "Ask Maths, Physics, Chemistry, Biology, English, or upload a photo of any homework problem."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = SlateBlueText,
            modifier = Modifier.padding(horizontal = 12.dp),
        )

        val starters = listOf(
            Subject.MATH,
            Subject.PHYSICS,
            Subject.CHEMISTRY,
            Subject.BIOLOGY,
            Subject.ENGLISH,
        ).let { list ->
            if (activeSubject != Subject.ALL && activeSubject !in list) listOf(activeSubject) + list.take(3) else list
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            starters.forEach { subj ->
                val prompt = if (language == AppLanguage.PIDGIN) subj.samplePromptPidgin else subj.samplePromptEn
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onPickStarter(prompt) }
                        .testTag("chat_starter_${subj.name.lowercase()}"),
                    shape = RoundedCornerShape(16.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, CrispBorderBlue),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(SoftBlueTint),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = subj.icon,
                                contentDescription = null,
                                tint = RoyalSapphire,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = subj.displayName,
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricAzure,
                            )
                            Text(
                                text = prompt,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepRoyalInk,
                            )
                        }
                    }
                }
            }
        }

        Surface(
            modifier = Modifier
                .clip(CircleShape)
                .clickable(onClick = onPickPhoto)
                .testTag("chat_empty_snap_photo"),
            shape = CircleShape,
            color = SoftBlueTint,
            border = BorderStroke(1.dp, RoyalSapphire.copy(alpha = 0.25f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.AddPhotoAlternate,
                    contentDescription = null,
                    tint = RoyalSapphire,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "Upload a photo of a question",
                    style = MaterialTheme.typography.labelLarge,
                    color = RoyalSapphire,
                )
            }
        }
    }
}

@Composable
private fun UserMessageBubble(msg: ChatMessage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.End,
    ) {
        Surface(
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 6.dp),
            color = RoyalSapphire,
            shadowElevation = 2.dp,
            modifier = Modifier.widthIn(max = 310.dp),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (!msg.imageUri.isNullOrBlank()) {
                    AsyncImage(
                        model = msg.imageUri,
                        contentDescription = "Uploaded question photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(12.dp)),
                    )
                }
                Text(
                    text = msg.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = PureWhite,
                )
                Text(
                    text = "${msg.subject.shortName} · ${msg.language.shortLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = PureWhite.copy(alpha = 0.78f),
                )
            }
        }
    }
}

@Composable
private fun TeacherMessageCard(
    msg: ChatMessage,
    onCopy: () -> Unit,
    onFollowUp: (String) -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(topStart = 6.dp, topEnd = 22.dp, bottomStart = 22.dp, bottomEnd = 22.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, CrispBorderBlue),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Badge row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Surface(shape = CircleShape, color = SoftBlueTint) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = RoyalSapphire,
                                modifier = Modifier.size(13.dp),
                            )
                            Text(
                                text = "${msg.subject.shortName} · ${msg.language.shortLabel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalSapphire,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                    if (msg.isSamplePreview) {
                        Surface(shape = CircleShape, color = RoyalGoldContainer) {
                            Text(
                                text = "Sample",
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalGoldAccent,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            )
                        }
                    }
                }
                IconButton(
                    onClick = onCopy,
                    modifier = Modifier.testTag("chat_copy_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = "Copy answer",
                        tint = SlateBlueText,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }

            Text(
                text = msg.text,
                style = MaterialTheme.typography.bodyMedium,
                color = DeepRoyalInk,
            )

            // Step-by-step cards
            msg.steps.forEach { step ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SoftCloudBg,
                    border = BorderStroke(1.dp, CrispBorderBlue.copy(alpha = 0.7f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = step.heading,
                            style = MaterialTheme.typography.labelMedium,
                            color = RoyalSapphire,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = step.body,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepRoyalInk,
                        )
                    }
                }
            }

            // Formula / Key rule
            if (!msg.formulaOrRule.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SoftBlueTint,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Key Rule: ${msg.formulaOrRule}",
                        style = MaterialTheme.typography.bodySmall,
                        color = DeepRoyalInk,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }

            // Final Answer Highlight
            if (!msg.finalAnswer.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SuccessGreenContainer,
                    border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.28f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = SuccessGreen,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = "Final Answer: ${msg.finalAnswer}",
                            style = MaterialTheme.typography.titleSmall,
                            color = SuccessGreen,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            // Teacher Tip
            if (!msg.teacherTip.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = RoyalGoldAccent,
                        modifier = Modifier
                            .size(16.dp)
                            .padding(top = 2.dp),
                    )
                    Text(
                        text = msg.teacherTip,
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueText,
                    )
                }
            }

            // Follow-up action pills
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 2.dp),
            ) {
                val simplerPrompt = if (msg.language == AppLanguage.PIDGIN) {
                    "Explain am simpler for me"
                } else {
                    "Explain this simpler"
                }
                val practicePrompt = if (msg.language == AppLanguage.PIDGIN) {
                    "Give me one practice question"
                } else {
                    "Give me a similar practice question"
                }
                Surface(
                    shape = CircleShape,
                    color = SoftBlueTint,
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onFollowUp(simplerPrompt) },
                ) {
                    Text(
                        text = "Explain simpler",
                        style = MaterialTheme.typography.labelSmall,
                        color = RoyalSapphire,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = SoftCloudBg,
                    border = BorderStroke(1.dp, CrispBorderBlue),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onFollowUp(practicePrompt) },
                ) {
                    Text(
                        text = "Practice question",
                        style = MaterialTheme.typography.labelSmall,
                        color = DeepRoyalInk,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
            }
        }
    }
}
