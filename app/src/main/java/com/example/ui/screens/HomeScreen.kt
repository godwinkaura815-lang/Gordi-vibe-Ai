package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.MovieFilter
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.CreateMode
import com.example.model.CreationItem
import com.example.model.Subject
import com.example.model.UserPreferences
import com.example.ui.components.BundledImage
import com.example.ui.components.LanguagePillToggle
import com.example.ui.components.SamplePreviewNoticeBanner
import com.example.ui.components.UserOrBundledImage
import com.example.ui.theme.BrightSkyCyan
import com.example.ui.theme.CrispBorderBlue
import com.example.ui.theme.DeepRoyalInk
import com.example.ui.theme.ElectricAzure
import com.example.ui.theme.HeroSapphireGradient
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalGoldAccent
import com.example.ui.theme.RoyalGoldContainer
import com.example.ui.theme.RoyalSapphire
import com.example.ui.theme.ScreenWashGradient
import com.example.ui.theme.SlateBlueText
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftCloudBg
import com.example.ui.theme.StudioViolet
import com.example.ui.theme.StudioVioletContainer
import com.example.ui.theme.TraditionalTeal
import com.example.ui.theme.TraditionalTealContainer

@Composable
fun HomeScreen(
    preferences: UserPreferences,
    recentCreations: List<CreationItem>,
    statusNotice: String,
    onSelectLanguage: (AppLanguage) -> Unit,
    onOpenAskAm: (Subject, Boolean) -> Unit,
    onOpenCreateMode: (CreateMode) -> Unit,
    onPreviewCreation: (CreationItem) -> Unit,
) {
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
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Top Brand Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        BundledImage(
                            resId = R.drawable.ic_gordi_logo,
                            contentDescription = "Gordi Vibe AI logo",
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp)),
                        )
                        Column {
                            Text(
                                text = "Gordi Vibe AI",
                                style = MaterialTheme.typography.headlineSmall,
                                color = DeepRoyalInk,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                            )
                            Text(
                                text = "Ask am, transform am, vibe am",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricAzure,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    LanguagePillToggle(
                        selected = preferences.defaultLanguage,
                        onSelect = onSelectLanguage,
                    )
                }
            }

            // Shiny Hero Banner
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(26.dp))
                        .clickable { onOpenAskAm(preferences.favoriteSubject, false) }
                        .testTag("home_hero_banner"),
                    shape = RoundedCornerShape(26.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, CrispBorderBlue),
                    shadowElevation = 6.dp,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp),
                    ) {
                        BundledImage(
                            resId = R.drawable.img_hero_gordi,
                            contentDescription = "Gordi Vibe AI crystal hero banner",
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            PureWhite.copy(alpha = 0.94f),
                                            PureWhite.copy(alpha = 0.80f),
                                            PureWhite.copy(alpha = 0.16f),
                                        )
                                    )
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = SoftBlueTint,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = RoyalSapphire,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "Hi, ${preferences.displayName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = RoyalSapphire,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                    )
                                }
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (preferences.defaultLanguage == AppLanguage.PIDGIN) {
                                        "Wetin we dey\ncreate today?"
                                    } else {
                                        "Bright ideas.\nInstant AI vibes."
                                    },
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DeepRoyalInk,
                                )
                                Text(
                                    text = preferences.defaultLanguage.greeting,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueText,
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(RoyalSapphire)
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                            ) {
                                Text(
                                    text = "Start Ask Am",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PureWhite,
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = PureWhite,
                                    modifier = Modifier.size(15.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Compact Sample Mode Notice
            item {
                SamplePreviewNoticeBanner(notice = statusNotice, compact = true)
            }

            // Section Title
            item {
                Text(
                    text = "Explore AI Studio",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepRoyalInk,
                )
            }

            // Feature 1: Ask Am (Primary Full-Width Glossy Card)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onOpenAskAm(Subject.ALL, false) }
                        .testTag("home_card_ask_am"),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.Transparent,
                    shadowElevation = 5.dp,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(HeroSapphireGradient)
                            .padding(20.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Surface(
                                modifier = Modifier.size(56.dp),
                                shape = RoundedCornerShape(18.dp),
                                color = PureWhite.copy(alpha = 0.22f),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.ChatBubble,
                                        contentDescription = "Ask Am chat tutor",
                                        tint = PureWhite,
                                        modifier = Modifier.size(28.dp),
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        text = "Ask Am",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = PureWhite,
                                    )
                                    Surface(
                                        shape = CircleShape,
                                        color = PureWhite.copy(alpha = 0.25f),
                                    ) {
                                        Text(
                                            text = "EN · Pidgin",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        )
                                    }
                                }
                                Text(
                                    text = "Step-by-step teacher for Maths, Physics, Chemistry, Biology, English & snap question photos.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.92f),
                                    maxLines = 2,
                                )
                            }
                            Surface(
                                modifier = Modifier.size(36.dp),
                                shape = CircleShape,
                                color = PureWhite,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = RoyalSapphire,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Features 2 & 3 Row: Transform Picture + Picture to Video
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    FeatureTileCard(
                        title = "Transform Picture",
                        subtitle = "Royal · Studio · Cinematic · Traditional",
                        badge = "4 Styles",
                        icon = Icons.Rounded.AutoFixHigh,
                        iconTint = RoyalSapphire,
                        badgeBg = SoftBlueTint,
                        previewRes = R.drawable.img_style_royal,
                        onClick = { onOpenCreateMode(CreateMode.TRANSFORM_PICTURE) },
                        testTag = "home_card_transform_picture",
                        modifier = Modifier.weight(1f),
                    )
                    FeatureTileCard(
                        title = "Picture to Video",
                        subtitle = "Your Photo. Now In Motion.",
                        badge = "Motion",
                        icon = Icons.Rounded.MovieFilter,
                        iconTint = StudioViolet,
                        badgeBg = StudioVioletContainer,
                        previewRes = R.drawable.img_style_cinematic,
                        onClick = { onOpenCreateMode(CreateMode.PICTURE_TO_VIDEO) },
                        testTag = "home_card_picture_to_video",
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Features 4 & 5 Row: Meet Celebrity + Vibe Am
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    FeatureTileCard(
                        title = "Meet Celebrity",
                        subtitle = "Create a blue-carpet VIP photo scene",
                        badge = "VIP Scene",
                        icon = Icons.Rounded.Star,
                        iconTint = RoyalGoldAccent,
                        badgeBg = RoyalGoldContainer,
                        previewRes = R.drawable.img_celebrity_scene,
                        onClick = { onOpenCreateMode(CreateMode.MEET_CELEBRITY) },
                        testTag = "home_card_meet_celebrity",
                        modifier = Modifier.weight(1f),
                    )
                    FeatureTileCard(
                        title = "Vibe Am",
                        subtitle = "Posters, flyers, hype captions & quotes",
                        badge = "Fun AI",
                        icon = Icons.Rounded.Celebration,
                        iconTint = TraditionalTeal,
                        badgeBg = TraditionalTealContainer,
                        previewRes = R.drawable.img_hero_gordi,
                        onClick = { onOpenCreateMode(CreateMode.VIBE_AM) },
                        testTag = "home_card_vibe_am",
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Quick Study Subjects Strip
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "Jump into a Subject",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepRoyalInk,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { onOpenAskAm(Subject.ALL, false) }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                .testTag("home_snap_question_link"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CameraAlt,
                                contentDescription = null,
                                tint = RoyalSapphire,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = "Snap Photo",
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalSapphire,
                            )
                        }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        val subjects = listOf(
                            Subject.MATH,
                            Subject.PHYSICS,
                            Subject.CHEMISTRY,
                            Subject.BIOLOGY,
                            Subject.ENGLISH,
                            Subject.LITERATURE,
                            Subject.ECONOMICS,
                            Subject.GOVERNMENT,
                            Subject.COMPUTER,
                        )
                        items(subjects) { subject ->
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onOpenAskAm(subject, true) }
                                    .testTag("home_subject_${subject.name.lowercase()}"),
                                shape = RoundedCornerShape(16.dp),
                                color = PureWhite,
                                border = BorderStroke(1.dp, CrispBorderBlue),
                                shadowElevation = 1.dp,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(SoftBlueTint),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            imageVector = subject.icon,
                                            contentDescription = subject.displayName,
                                            tint = RoyalSapphire,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                    Text(
                                        text = subject.shortName,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DeepRoyalInk,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Recent Creations Strip
            if (recentCreations.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Recent Creations",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepRoyalInk,
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(recentCreations.take(6), key = { it.id }) { item ->
                                Surface(
                                    modifier = Modifier
                                        .width(164.dp)
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { onPreviewCreation(item) }
                                        .testTag("recent_creation_${item.id}"),
                                    shape = RoundedCornerShape(20.dp),
                                    color = PureWhite,
                                    border = BorderStroke(1.dp, CrispBorderBlue),
                                    shadowElevation = 2.dp,
                                ) {
                                    Column {
                                        UserOrBundledImage(
                                            imageUri = item.imageUri,
                                            fallbackRes = item.backdropRes,
                                            contentDescription = item.title,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .aspectRatio(4f / 3f),
                                        )
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = item.title,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = DeepRoyalInk,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Text(
                                                text = item.mode.shortLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = ElectricAzure,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureTileCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    iconTint: Color,
    badgeBg: Color,
    previewRes: Int,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(22.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, CrispBorderBlue),
        shadowElevation = 3.dp,
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(92.dp)
                    .background(SoftCloudBg),
            ) {
                BundledImage(
                    resId = previewRes,
                    contentDescription = title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, PureWhite.copy(alpha = 0.65f))
                            )
                        ),
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    shape = CircleShape,
                    color = PureWhite.copy(alpha = 0.94f),
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = iconTint,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .size(34.dp),
                    shape = CircleShape,
                    color = badgeBg,
                    border = BorderStroke(1.dp, PureWhite),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepRoyalInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateBlueText,
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
