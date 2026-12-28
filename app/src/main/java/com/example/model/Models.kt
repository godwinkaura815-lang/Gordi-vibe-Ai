package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MovieFilter
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhotoCameraFront
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

enum class BottomTab(val label: String, val icon: ImageVector) {
    HOME("Home", Icons.Rounded.Home),
    CREATE("Create", Icons.Rounded.AutoFixHigh),
    CHAT("Chat", Icons.Rounded.ChatBubble),
    PROFILE("Profile", Icons.Rounded.Person),
}

enum class CreateMode(val label: String, val shortLabel: String, val subtitle: String) {
    TRANSFORM_PICTURE(
        label = "Transform Picture",
        shortLabel = "Photo Style",
        subtitle = "Upgrade any photo with bright AI studio styles",
    ),
    PICTURE_TO_VIDEO(
        label = "Picture to Video",
        shortLabel = "To Video",
        subtitle = "Your Photo. Now In Motion.",
    ),
    MEET_CELEBRITY(
        label = "Meet Celebrity",
        shortLabel = "Celebrity",
        subtitle = "Create a blue-carpet celebrity-style scene",
    ),
    VIBE_AM(
        label = "Vibe Am",
        shortLabel = "Vibe Am",
        subtitle = "Fun AI posters, hype captions & creative drops",
    ),
}

enum class AppLanguage(val label: String, val shortLabel: String, val greeting: String) {
    ENGLISH("English", "EN", "Ready to ask, transform & vibe?"),
    PIDGIN("Nigerian Pidgin", "Pidgin", "How far? Wetin we dey solve today?"),
}

enum class Subject(
    val displayName: String,
    val shortName: String,
    val icon: ImageVector,
    val samplePromptEn: String,
    val samplePromptPidgin: String,
) {
    ALL(
        displayName = "All Subjects",
        shortName = "All",
        icon = Icons.Rounded.AutoAwesome,
        samplePromptEn = "Solve 2x + 7 = 19 step by step",
        samplePromptPidgin = "Abeg solve 2x + 7 = 19 step by step like teacher",
    ),
    MATH(
        displayName = "Mathematics",
        shortName = "Maths",
        icon = Icons.Rounded.Calculate,
        samplePromptEn = "Solve x² - 5x + 6 = 0 step by step",
        samplePromptPidgin = "How I go solve x² - 5x + 6 = 0? Break am down well",
    ),
    PHYSICS(
        displayName = "Physics",
        shortName = "Physics",
        icon = Icons.Rounded.Speed,
        samplePromptEn = "A car accelerates from rest at 3 m/s² for 8 s. Find distance.",
        samplePromptPidgin = "Motor start from rest accelerate at 3 m/s² for 8 s. Wetin be the distance?",
    ),
    CHEMISTRY(
        displayName = "Chemistry",
        shortName = "Chemistry",
        icon = Icons.Rounded.Science,
        samplePromptEn = "Balance the equation: H₂ + O₂ → H₂O and explain.",
        samplePromptPidgin = "Balance this equation H₂ + O₂ → H₂O make e make sense",
    ),
    BIOLOGY(
        displayName = "Biology",
        shortName = "Biology",
        icon = Icons.Rounded.Biotech,
        samplePromptEn = "Explain photosynthesis with its word and chemical equation.",
        samplePromptPidgin = "Explain photosynthesis for me sharp sharp with equation",
    ),
    ENGLISH(
        displayName = "English",
        shortName = "English",
        icon = Icons.Rounded.MenuBook,
        samplePromptEn = "Explain active vs passive voice with 3 easy examples.",
        samplePromptPidgin = "Show me difference between active and passive voice with example",
    ),
    LITERATURE(
        displayName = "Literature",
        shortName = "Lit",
        icon = Icons.Rounded.AutoAwesome,
        samplePromptEn = "What is the difference between a simile and a metaphor?",
        samplePromptPidgin = "Wetin be difference between simile and metaphor?",
    ),
    ECONOMICS(
        displayName = "Economics",
        shortName = "Econ",
        icon = Icons.Rounded.TrendingUp,
        samplePromptEn = "Explain the law of demand and supply clearly.",
        samplePromptPidgin = "Explain law of demand and supply like market matter",
    ),
    GOVERNMENT(
        displayName = "Government",
        shortName = "Govt",
        icon = Icons.Rounded.Gavel,
        samplePromptEn = "List 3 arms of government and their key functions.",
        samplePromptPidgin = "Wetin be the 3 arms of government and their work?",
    ),
    COMPUTER(
        displayName = "Computer Science",
        shortName = "Tech",
        icon = Icons.Rounded.Code,
        samplePromptEn = "Convert binary 1101 to decimal step by step.",
        samplePromptPidgin = "Convert binary 1101 to decimal step by step for me",
    ),
}

enum class TransformStyle(
    val displayName: String,
    val tagline: String,
    val icon: ImageVector,
    @DrawableRes val previewRes: Int?,
    val tintHex: Long,
    val accentHex: Long,
    val promptSummary: String,
) {
    ROYAL(
        displayName = "Royal",
        tagline = "Sapphire silk, marble glow & subtle gold trim",
        icon = Icons.Rounded.Diamond,
        previewRes = R.drawable.img_style_royal,
        tintHex = 0xFF0A58F6,
        accentHex = 0xFFD98A08,
        promptSummary = "Regal sunlit palace aesthetic with sapphire blue accents, crisp ivory highlights, and luminous gold crown shimmer.",
    ),
    STUDIO(
        displayName = "Studio",
        tagline = "Crisp softbox lighting & glossy magazine finish",
        icon = Icons.Rounded.CameraAlt,
        previewRes = null,
        tintHex = 0xFF3E68FF,
        accentHex = 0xFF47B8FF,
        promptSummary = "High-key bright white cyclorama studio portrait with soft blue rim light, razor-sharp detail, and luxury editorial polish.",
    ),
    CINEMATIC(
        displayName = "Cinematic",
        tagline = "Anamorphic sky flare & widescreen depth",
        icon = Icons.Rounded.MovieFilter,
        previewRes = R.drawable.img_style_cinematic,
        tintHex = 0xFF0D74E8,
        accentHex = 0xFF42C2FF,
        promptSummary = "Bright daytime cinema grade with crisp azure skies, subtle blue anamorphic lens flare, and smooth shallow depth of field.",
    ),
    TRADITIONAL(
        displayName = "Traditional",
        tagline = "Rich woven heritage & festive bright elegance",
        icon = Icons.Rounded.Palette,
        previewRes = null,
        tintHex = 0xFF0A8F82,
        accentHex = 0xFFF5A623,
        promptSummary = "Vibrant contemporary Nigerian heritage styling with crisp indigo-and-white woven motifs, warm daylight glow, and celebratory poise.",
    ),
}

enum class CameraMotion(val label: String, val description: String) {
    ZOOM_IN("Slow Push-In", "Smooth cinematic zoom toward center"),
    ORBIT_PAN("Soft Orbit Pan", "Gentle horizontal drift with light sweep"),
    RISE_GLIDE("Skyline Rise", "Graceful upward glide with sparkle shimmer"),
}

enum class CelebrityScene(
    val displayName: String,
    val venue: String,
    val icon: ImageVector,
    @DrawableRes val previewRes: Int,
) {
    BLUE_CARPET("Blue Carpet Premiere", "Glossy Sapphire Runway", Icons.Rounded.Star, R.drawable.img_celebrity_scene),
    VIP_LOUNGE("Backstage VIP Lounge", "Press Flash Suite", Icons.Rounded.Diamond, R.drawable.img_hero_gordi),
    MAGAZINE_SHOOT("Rooftop Cover Shoot", "Skyline Daylight Deck", Icons.Rounded.PhotoCameraFront, R.drawable.img_style_cinematic),
    AWARD_STAGE("Award Night Stage", "Bright Crystal Spotlight", Icons.Rounded.Celebration, R.drawable.img_celebrity_scene),
    PALACE_GALA("Royal Gala Arrival", "Marble Archway Carpet", Icons.Rounded.Public, R.drawable.img_style_royal),
}

enum class VibeTemplate(
    val displayName: String,
    val badge: String,
    val samplePrompt: String,
    val accentHex: Long,
) {
    AFRO_COMIC("Afro-Comic Poster", "Trending", "Make me a bright blue superhero comic poster from Lagos", 0xFF0A58F6),
    MOVIE_TITLE("Naija Movie Card", "Cinema", "Action-comedy blockbuster starring me and my crew", 0xFF287BFF),
    BIRTHDAY_FLYER("Royal Birthday Flyer", "Popular", "Happy birthday Chidi — celebrating grace, joy and big wins", 0xFFD98A08),
    HYPE_CAPTION("Hype Caption Pack", "Social", "Fresh white-and-blue outfit drop for Friday hangout", 0xFF0A8F82),
    CAMPUS_QUOTE("Campus Legend Quote", "Study", "Motivation for WAEC & JAMB exam week in bright vibes", 0xFF4D5DF9),
    GLOW_UP_BIO("Glow-Up Bio", "Profile", "Confident creative student who loves tech, football & music", 0xFF1A84E8),
}

data class StepSection(
    val heading: String,
    val body: String,
)

data class ChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val subject: Subject,
    val language: AppLanguage,
    val imageUri: String? = null,
    val steps: List<StepSection> = emptyList(),
    val formulaOrRule: String? = null,
    val finalAnswer: String? = null,
    val teacherTip: String? = null,
    val isSamplePreview: Boolean = false,
    val timestampMs: Long = System.currentTimeMillis(),
)

data class CreationItem(
    val id: String,
    val mode: CreateMode,
    val title: String,
    val subtitle: String,
    val resultSummary: String,
    val styleName: String? = null,
    val motionName: String? = null,
    val durationSec: Int? = null,
    val imageUri: String? = null,
    @DrawableRes val backdropRes: Int = R.drawable.img_hero_gordi,
    val badgeColorHex: Long = 0xFF0A58F6,
    val isSamplePreview: Boolean = true,
    val createdAtMs: Long = System.currentTimeMillis(),
)

data class UserPreferences(
    val displayName: String = "Gordi Creator",
    val defaultLanguage: AppLanguage = AppLanguage.ENGLISH,
    val favoriteSubject: Subject = Subject.MATH,
    val autoPlayMotion: Boolean = true,
    val questionsAskedCount: Int = 0,
)

sealed interface CreateResultState {
    data object Idle : CreateResultState
    data object Generating : CreateResultState
    data class Ready(val creation: CreationItem) : CreateResultState
    data class Error(val message: String) : CreateResultState
}

fun ColorFromHex(hex: Long): Color = Color(hex)
