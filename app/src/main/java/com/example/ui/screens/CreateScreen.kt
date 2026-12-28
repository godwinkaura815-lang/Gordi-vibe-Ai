package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MovieFilter
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.CameraMotion
import com.example.model.CelebrityScene
import com.example.model.ColorFromHex
import com.example.model.CreateMode
import com.example.model.CreateResultState
import com.example.model.CreationItem
import com.example.model.TransformStyle
import com.example.model.VibeTemplate
import com.example.ui.components.BundledImage
import com.example.ui.components.GlossyPrimaryButton
import com.example.ui.components.MotionPreviewCard
import com.example.ui.components.SamplePreviewNoticeBanner
import com.example.ui.components.UserOrBundledImage
import com.example.ui.components.shareText
import com.example.ui.theme.CrispBorderBlue
import com.example.ui.theme.DeepRoyalInk
import com.example.ui.theme.ElectricAzure
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalSapphire
import com.example.ui.theme.ScreenWashGradient
import com.example.ui.theme.SlateBlueText
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftCloudBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

@Composable
fun CreateScreen(
    mode: CreateMode,
    imageUri: String?,
    selectedStyle: TransformStyle,
    selectedMotion: CameraMotion,
    durationSec: Int,
    selectedCelebrityScene: CelebrityScene,
    selectedVibeTemplate: VibeTemplate,
    prompt: String,
    autoPlayMotion: Boolean,
    resultState: CreateResultState,
    statusNotice: String,
    onSelectMode: (CreateMode) -> Unit,
    onImagePicked: (android.net.Uri?) -> Unit,
    onSelectStyle: (TransformStyle) -> Unit,
    onSelectMotion: (CameraMotion) -> Unit,
    onSelectDuration: (Int) -> Unit,
    onSelectCelebrityScene: (CelebrityScene) -> Unit,
    onSelectVibeTemplate: (VibeTemplate) -> Unit,
    onPromptChange: (String) -> Unit,
    onGenerate: () -> Unit,
    onSaveCreation: (CreationItem) -> Unit,
) {
    val context = LocalContext.current
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onImagePicked(uri)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenWashGradient),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Header
            item {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = mode.label,
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepRoyalInk,
                    )
                    Text(
                        text = mode.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (mode == CreateMode.PICTURE_TO_VIDEO) RoyalSapphire else SlateBlueText,
                        fontWeight = if (mode == CreateMode.PICTURE_TO_VIDEO) FontWeight.SemiBold else FontWeight.Normal,
                    )
                }
            }

            // Segmented Mode Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(CreateMode.entries) { entry ->
                        val isSelected = entry == mode
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectMode(entry) },
                            label = {
                                Text(
                                    text = entry.shortLabel,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = when (entry) {
                                        CreateMode.TRANSFORM_PICTURE -> Icons.Rounded.AutoFixHigh
                                        CreateMode.PICTURE_TO_VIDEO -> Icons.Rounded.MovieFilter
                                        CreateMode.MEET_CELEBRITY -> Icons.Rounded.Star
                                        CreateMode.VIBE_AM -> Icons.Rounded.Celebration
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = PureWhite,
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
                                .testTag("create_mode_${entry.name.lowercase()}"),
                        )
                    }
                }
            }

            // Notice Banner
            item {
                SamplePreviewNoticeBanner(notice = statusNotice, compact = true)
            }

            // Photo Upload Card (for photo-based modes)
            if (mode != CreateMode.VIBE_AM) {
                item {
                    PhotoUploadCard(
                        imageUri = imageUri,
                        onPickPhoto = {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        onClearPhoto = { onImagePicked(null) },
                        label = when (mode) {
                            CreateMode.TRANSFORM_PICTURE -> "Upload photo to transform"
                            CreateMode.PICTURE_TO_VIDEO -> "Upload photo to animate"
                            CreateMode.MEET_CELEBRITY -> "Upload your photo for the VIP scene"
                            CreateMode.VIBE_AM -> ""
                        },
                    )
                }
            }

            // Mode-Specific Controls
            item {
                AnimatedContent(targetState = mode, label = "create_mode_controls") { currentMode ->
                    when (currentMode) {
                        CreateMode.TRANSFORM_PICTURE -> {
                            StylePickerSection(
                                selectedStyle = selectedStyle,
                                onSelectStyle = onSelectStyle,
                            )
                        }

                        CreateMode.PICTURE_TO_VIDEO -> {
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                MotionPreviewCard(
                                    imageUri = imageUri,
                                    fallbackRes = selectedStyle.previewRes ?: R.drawable.img_style_cinematic,
                                    styleName = selectedStyle.displayName,
                                    motion = selectedMotion,
                                    durationSec = durationSec,
                                    autoPlay = autoPlayMotion,
                                )
                                StylePickerSection(
                                    selectedStyle = selectedStyle,
                                    onSelectStyle = onSelectStyle,
                                )
                                CameraMotionSection(
                                    selectedMotion = selectedMotion,
                                    durationSec = durationSec,
                                    onSelectMotion = onSelectMotion,
                                    onSelectDuration = onSelectDuration,
                                )
                            }
                        }

                        CreateMode.MEET_CELEBRITY -> {
                            CelebritySceneSection(
                                selectedScene = selectedCelebrityScene,
                                onSelectScene = onSelectCelebrityScene,
                            )
                        }

                        CreateMode.VIBE_AM -> {
                            VibeTemplateSection(
                                selectedTemplate = selectedVibeTemplate,
                                onSelectTemplate = onSelectVibeTemplate,
                            )
                        }
                    }
                }
            }

            // Creative Prompt / Caption Input
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = when (mode) {
                            CreateMode.TRANSFORM_PICTURE -> "Extra style note (optional)"
                            CreateMode.PICTURE_TO_VIDEO -> "Motion mood note (optional)"
                            CreateMode.MEET_CELEBRITY -> "Scene caption or event name"
                            CreateMode.VIBE_AM -> "Describe your vibe"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepRoyalInk,
                    )
                    OutlinedTextField(
                        value = prompt,
                        onValueChange = onPromptChange,
                        placeholder = {
                            Text(
                                text = when (mode) {
                                    CreateMode.TRANSFORM_PICTURE -> "e.g., Bright sapphire shimmer, crisp daylight"
                                    CreateMode.PICTURE_TO_VIDEO -> "e.g., Gentle breeze, glowing sparkles"
                                    CreateMode.MEET_CELEBRITY -> "e.g., Lagos Premiere Night VIP"
                                    CreateMode.VIBE_AM -> selectedVibeTemplate.samplePrompt
                                },
                                color = SlateBlueText.copy(alpha = 0.7f),
                            )
                        },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = PureWhite,
                            unfocusedContainerColor = PureWhite,
                            focusedBorderColor = RoyalSapphire,
                            unfocusedBorderColor = CrispBorderBlue,
                            focusedTextColor = DeepRoyalInk,
                            unfocusedTextColor = DeepRoyalInk,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_prompt_input"),
                    )
                }
            }

            // Generate Button
            item {
                GlossyPrimaryButton(
                    text = when (resultState) {
                        CreateResultState.Generating -> "Creating Preview..."
                        else -> when (mode) {
                            CreateMode.TRANSFORM_PICTURE -> "Transform Picture"
                            CreateMode.PICTURE_TO_VIDEO -> "Animate Photo Now"
                            CreateMode.MEET_CELEBRITY -> "Create Celebrity Scene"
                            CreateMode.VIBE_AM -> "Vibe Am Now!"
                        }
                    },
                    icon = Icons.Rounded.AutoAwesome,
                    isLoading = resultState is CreateResultState.Generating,
                    onClick = onGenerate,
                    testTag = "create_generate_button",
                )
            }

            // Result Output Card
            when (val state = resultState) {
                is CreateResultState.Ready -> {
                    item {
                        GeneratedResultCard(
                            item = state.creation,
                            onSave = { onSaveCreation(state.creation) },
                            onShare = {
                                shareText(
                                    context = context,
                                    title = state.creation.title,
                                    body = state.creation.resultSummary,
                                )
                            },
                        )
                    }
                }
                is CreateResultState.Error -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color(0xFFFFECEF),
                            border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.35f)),
                        ) {
                            Text(
                                text = state.message,
                                color = ErrorRose,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(14.dp),
                            )
                        }
                    }
                }
                else -> Unit
            }
        }
    }
}

@Composable
private fun PhotoUploadCard(
    imageUri: String?,
    label: String,
    onPickPhoto: () -> Unit,
    onClearPhoto: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onPickPhoto)
            .testTag("create_upload_photo_card"),
        shape = RoundedCornerShape(22.dp),
        color = PureWhite,
        border = BorderStroke(1.5.dp, if (imageUri != null) RoyalSapphire else CrispBorderBlue),
        shadowElevation = 2.dp,
    ) {
        if (imageUri != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = "Selected photo",
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(16.dp)),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Photo ready!",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalSapphire,
                    )
                    Text(
                        text = "Tap to swap image",
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueText,
                    )
                }
                IconButton(
                    onClick = onClearPhoto,
                    modifier = Modifier.testTag("create_clear_photo_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Remove photo",
                        tint = SlateBlueText,
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Surface(
                    modifier = Modifier.size(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = SoftBlueTint,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.AddPhotoAlternate,
                            contentDescription = "Upload photo",
                            tint = RoyalSapphire,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepRoyalInk,
                    )
                    Text(
                        text = "Uses secure Android Photo Picker · No storage permission needed",
                        style = MaterialTheme.typography.bodySmall,
                        color = SlateBlueText,
                    )
                }
            }
        }
    }
}

@Composable
private fun StylePickerSection(
    selectedStyle: TransformStyle,
    onSelectStyle: (TransformStyle) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Choose Style",
            style = MaterialTheme.typography.titleMedium,
            color = DeepRoyalInk,
        )
        val styles = TransformStyle.entries
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StyleOptionCard(styles[0], styles[0] == selectedStyle, { onSelectStyle(styles[0]) }, Modifier.weight(1f))
                StyleOptionCard(styles[1], styles[1] == selectedStyle, { onSelectStyle(styles[1]) }, Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StyleOptionCard(styles[2], styles[2] == selectedStyle, { onSelectStyle(styles[2]) }, Modifier.weight(1f))
                StyleOptionCard(styles[3], styles[3] == selectedStyle, { onSelectStyle(styles[3]) }, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun StyleOptionCard(
    style: TransformStyle,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tintColor = ColorFromHex(style.tintHex)
    val accentColor = ColorFromHex(style.accentHex)

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("style_card_${style.name.lowercase()}"),
        shape = RoundedCornerShape(20.dp),
        color = PureWhite,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) RoyalSapphire else CrispBorderBlue),
        shadowElevation = if (selected) 4.dp else 1.dp,
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp),
            ) {
                if (style.previewRes != null) {
                    BundledImage(
                        resId = style.previewRes,
                        contentDescription = style.displayName,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    listOf(tintColor.copy(alpha = 0.22f), accentColor.copy(alpha = 0.14f), PureWhite)
                                )
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = style.icon,
                            contentDescription = null,
                            tint = tintColor,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                }
                if (selected) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(24.dp),
                        shape = CircleShape,
                        color = RoyalSapphire,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Selected",
                                tint = PureWhite,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = style.displayName,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (selected) RoyalSapphire else DeepRoyalInk,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = style.tagline,
                    style = MaterialTheme.typography.labelSmall,
                    color = SlateBlueText,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun CameraMotionSection(
    selectedMotion: CameraMotion,
    durationSec: Int,
    onSelectMotion: (CameraMotion) -> Unit,
    onSelectDuration: (Int) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Camera Motion",
            style = MaterialTheme.typography.titleMedium,
            color = DeepRoyalInk,
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(CameraMotion.entries) { motion ->
                val isSelected = motion == selectedMotion
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectMotion(motion) },
                    label = { Text(motion.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = PureWhite,
                        selectedContainerColor = SoftBlueTint,
                        selectedLabelColor = RoyalSapphire,
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        borderColor = CrispBorderBlue,
                        selectedBorderColor = RoyalSapphire,
                    ),
                    modifier = Modifier.heightIn(min = 48.dp),
                )
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Duration:",
                style = MaterialTheme.typography.labelLarge,
                color = SlateBlueText,
            )
            listOf(5, 10, 15).forEach { sec ->
                val isSelected = sec == durationSec
                Surface(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectDuration(sec) }
                        .border(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) RoyalSapphire else CrispBorderBlue,
                            shape = RoundedCornerShape(14.dp),
                        ),
                    color = if (isSelected) SoftBlueTint else PureWhite,
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "${sec}s",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isSelected) RoyalSapphire else DeepRoyalInk,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CelebritySceneSection(
    selectedScene: CelebrityScene,
    onSelectScene: (CelebrityScene) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Pick Celebrity Scene",
            style = MaterialTheme.typography.titleMedium,
            color = DeepRoyalInk,
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(CelebrityScene.entries) { scene ->
                val isSelected = scene == selectedScene
                Surface(
                    modifier = Modifier
                        .width(172.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelectScene(scene) }
                        .testTag("celebrity_scene_${scene.name.lowercase()}"),
                    shape = RoundedCornerShape(20.dp),
                    color = PureWhite,
                    border = BorderStroke(
                        if (isSelected) 2.dp else 1.dp,
                        if (isSelected) RoyalSapphire else CrispBorderBlue,
                    ),
                    shadowElevation = if (isSelected) 4.dp else 1.dp,
                ) {
                    Column {
                        BundledImage(
                            resId = scene.previewRes,
                            contentDescription = scene.displayName,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f),
                        )
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = scene.displayName,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isSelected) RoyalSapphire else DeepRoyalInk,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = scene.venue,
                                style = MaterialTheme.typography.labelSmall,
                                color = SlateBlueText,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VibeTemplateSection(
    selectedTemplate: VibeTemplate,
    onSelectTemplate: (VibeTemplate) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Pick Fun AI Creation",
            style = MaterialTheme.typography.titleMedium,
            color = DeepRoyalInk,
        )
        val chunks = VibeTemplate.entries.chunked(2)
        chunks.forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                rowItems.forEach { template ->
                    val isSelected = template == selectedTemplate
                    val accent = ColorFromHex(template.accentHex)
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectTemplate(template) }
                            .testTag("vibe_template_${template.name.lowercase()}"),
                        shape = RoundedCornerShape(18.dp),
                        color = if (isSelected) SoftBlueTint else PureWhite,
                        border = BorderStroke(
                            if (isSelected) 2.dp else 1.dp,
                            if (isSelected) RoyalSapphire else CrispBorderBlue,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = accent.copy(alpha = 0.14f),
                            ) {
                                Text(
                                    text = template.badge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                )
                            }
                            Text(
                                text = template.displayName,
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepRoyalInk,
                                maxLines = 2,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GeneratedResultCard(
    item: CreationItem,
    onSave: () -> Unit,
    onShare: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("create_result_card"),
        shape = RoundedCornerShape(24.dp),
        color = PureWhite,
        border = BorderStroke(1.5.dp, RoyalSapphire.copy(alpha = 0.35f)),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(shape = CircleShape, color = SuccessGreenContainer) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = SuccessGreen,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "Preview Saved!",
                            style = MaterialTheme.typography.labelSmall,
                            color = SuccessGreen,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Text(
                    text = item.mode.shortLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricAzure,
                )
            }

            UserOrBundledImage(
                imageUri = item.imageUri,
                fallbackRes = item.backdropRes,
                contentDescription = item.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(18.dp)),
            )

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepRoyalInk,
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ElectricAzure,
                )
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SoftCloudBg,
            ) {
                Text(
                    text = item.resultSummary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepRoyalInk,
                    modifier = Modifier.padding(14.dp),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = onSave,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("result_save_button"),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CrispBorderBlue),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = RoyalSapphire),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BookmarkAdded,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save")
                }
                Button(
                    onClick = onShare,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("result_share_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalSapphire),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share")
                }
            }
        }
    }
}
