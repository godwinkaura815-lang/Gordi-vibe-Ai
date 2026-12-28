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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.CreationItem
import com.example.model.Subject
import com.example.model.UserPreferences
import com.example.ui.components.LanguagePillToggle
import com.example.ui.components.UserOrBundledImage
import com.example.ui.components.shareText
import com.example.ui.theme.CrispBorderBlue
import com.example.ui.theme.DeepRoyalInk
import com.example.ui.theme.ElectricAzure
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.HeroSapphireGradient
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalSapphire
import com.example.ui.theme.ScreenWashGradient
import com.example.ui.theme.SlateBlueText
import com.example.ui.theme.SoftBlueTint
import com.example.ui.theme.SoftCloudBg
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer

@Composable
fun ProfileScreen(
    preferences: UserPreferences,
    savedCreations: List<CreationItem>,
    onUpdateName: (String) -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectFavoriteSubject: (Subject) -> Unit,
    onToggleAutoPlay: (Boolean) -> Unit,
    onPreviewCreation: (CreationItem) -> Unit,
    onDeleteCreation: (String) -> Unit,
) {
    val context = LocalContext.current
    var showEditNameDialog by remember { mutableStateOf(false) }

    val initials = remember(preferences.displayName) {
        preferences.displayName
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercaseChar().toString() }
            .ifBlank { "GV" }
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
            // Profile Hero Card
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(HeroSapphireGradient)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Surface(
                                modifier = Modifier.size(60.dp),
                                shape = CircleShape,
                                color = PureWhite,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = initials,
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = RoyalSapphire,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = preferences.displayName,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = PureWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Ask am, transform am, vibe am",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.88f),
                                )
                            }
                            IconButton(
                                onClick = { showEditNameDialog = true },
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(PureWhite.copy(alpha = 0.2f))
                                    .testTag("profile_edit_name_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Edit,
                                    contentDescription = "Edit display name",
                                    tint = PureWhite,
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            ProfileStatPill(
                                label = "Asked",
                                value = preferences.questionsAskedCount.toString(),
                                modifier = Modifier.weight(1f),
                            )
                            ProfileStatPill(
                                label = "Creations",
                                value = savedCreations.size.toString(),
                                modifier = Modifier.weight(1f),
                            )
                            ProfileStatPill(
                                label = "Mode",
                                value = preferences.defaultLanguage.shortLabel,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }

            // AI Connection Status Card
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = WarningAmberContainer,
                    border = BorderStroke(1.dp, WarningAmber.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Surface(
                            modifier = Modifier.size(40.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = PureWhite,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.CloudOff,
                                    contentDescription = null,
                                    tint = WarningAmber,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "Sample Preview Mode",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepRoyalInk,
                            )
                            Text(
                                text = "Live Gemini chat, photo Q&A, image styling, and AI generation require Firebase AI Logic. Sample responses are currently shown across all AI features.",
                                style = MaterialTheme.typography.bodySmall,
                                color = DeepRoyalInk.copy(alpha = 0.85f),
                            )
                        }
                    }
                }
            }

            // Preferences Card
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, CrispBorderBlue),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Text(
                            text = "Preferences",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepRoyalInk,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Ask Am Language",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepRoyalInk,
                                )
                                Text(
                                    text = "English or Nigerian Pidgin",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueText,
                                )
                            }
                            LanguagePillToggle(
                                selected = preferences.defaultLanguage,
                                onSelect = onSelectLanguage,
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Favorite Subject",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepRoyalInk,
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                val options = listOf(
                                    Subject.MATH,
                                    Subject.PHYSICS,
                                    Subject.CHEMISTRY,
                                    Subject.BIOLOGY,
                                    Subject.ENGLISH,
                                    Subject.COMPUTER,
                                )
                                items(options) { subject ->
                                    val isSelected = subject == preferences.favoriteSubject
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { onSelectFavoriteSubject(subject) },
                                        label = { Text(subject.shortName) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            containerColor = SoftCloudBg,
                                            selectedContainerColor = RoyalSapphire,
                                            selectedLabelColor = PureWhite,
                                        ),
                                        border = FilterChipDefaults.filterChipBorder(
                                            enabled = true,
                                            selected = isSelected,
                                            borderColor = CrispBorderBlue,
                                        ),
                                        modifier = Modifier.heightIn(min = 48.dp),
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Auto-Play Motion Preview",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepRoyalInk,
                                )
                                Text(
                                    text = "Animate Picture to Video studio automatically",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueText,
                                )
                            }
                            Switch(
                                checked = preferences.autoPlayMotion,
                                onCheckedChange = onToggleAutoPlay,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = RoyalSapphire,
                                    checkedThumbColor = PureWhite,
                                ),
                                modifier = Modifier.testTag("profile_autoplay_switch"),
                            )
                        }
                    }
                }
            }

            // Saved Creations Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "Saved Creations (${savedCreations.size})",
                        style = MaterialTheme.typography.titleLarge,
                        color = DeepRoyalInk,
                    )
                }
            }

            if (savedCreations.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, CrispBorderBlue),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ElectricAzure,
                                modifier = Modifier.size(32.dp),
                            )
                            Text(
                                text = "No creations saved yet",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepRoyalInk,
                            )
                            Text(
                                text = "Head to Create to transform photos, animate pictures, meet celebrities, or vibe am!",
                                style = MaterialTheme.typography.bodySmall,
                                color = SlateBlueText,
                            )
                        }
                    }
                }
            } else {
                items(savedCreations, key = { it.id }) { item ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, CrispBorderBlue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onPreviewCreation(item) }
                            .testTag("profile_creation_${item.id}"),
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            UserOrBundledImage(
                                imageUri = item.imageUri,
                                fallbackRes = item.backdropRes,
                                contentDescription = item.title,
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(14.dp)),
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DeepRoyalInk,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = item.mode.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricAzure,
                                )
                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateBlueText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            IconButton(
                                onClick = { onDeleteCreation(item.id) },
                                modifier = Modifier.testTag("profile_delete_${item.id}"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteOutline,
                                    contentDescription = "Delete creation",
                                    tint = ErrorRose,
                                )
                            }
                        }
                    }
                }
            }

            // Share App Button
            item {
                OutlinedButton(
                    onClick = {
                        shareText(
                            context = context,
                            title = "Gordi Vibe AI",
                            body = "Ask am, transform am, vibe am! Check out this bright AI tutor & creative studio app.",
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("profile_share_app_button"),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, CrispBorderBlue),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = PureWhite,
                        contentColor = RoyalSapphire,
                    ),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share Gordi Vibe AI")
                }
            }
        }
    }

    if (showEditNameDialog) {
        var nameInput by remember { mutableStateOf(preferences.displayName) }
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            containerColor = PureWhite,
            title = {
                Text(
                    text = "Edit Creator Name",
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepRoyalInk,
                )
            },
            text = {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("profile_name_input"),
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateName(nameInput)
                        showEditNameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalSapphire),
                    modifier = Modifier.testTag("profile_name_save_button"),
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text("Cancel", color = SlateBlueText)
                }
            },
        )
    }
}

@Composable
private fun ProfileStatPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = PureWhite.copy(alpha = 0.2f),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = PureWhite,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = PureWhite.copy(alpha = 0.88f),
            )
        }
    }
}
