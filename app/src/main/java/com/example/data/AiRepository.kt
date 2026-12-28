package com.example.data

import com.example.R
import com.example.model.AppLanguage
import com.example.model.CameraMotion
import com.example.model.CelebrityScene
import com.example.model.ChatMessage
import com.example.model.CreateMode
import com.example.model.CreationItem
import com.example.model.StepSection
import com.example.model.Subject
import com.example.model.TransformStyle
import com.example.model.VibeTemplate
import kotlinx.coroutines.delay
import java.util.UUID

/**
 * Single repository boundary for all AI features in Gordi Vibe AI.
 * Currently backed by [SampleAiRepository] because Firebase AI Logic setup was declined.
 * Every response is clearly marked as a sample preview.
 */
interface AiRepository {
    val isLiveGeminiConnected: Boolean
    val statusNotice: String

    suspend fun askAm(
        question: String,
        subject: Subject,
        language: AppLanguage,
        imageUri: String?,
    ): ChatMessage

    suspend fun transformPicture(
        style: TransformStyle,
        prompt: String,
        imageUri: String?,
    ): CreationItem

    suspend fun transformToVideo(
        style: TransformStyle,
        motion: CameraMotion,
        durationSec: Int,
        prompt: String,
        imageUri: String?,
    ): CreationItem

    suspend fun meetCelebrity(
        scene: CelebrityScene,
        caption: String,
        imageUri: String?,
    ): CreationItem

    suspend fun createVibe(
        template: VibeTemplate,
        prompt: String,
        language: AppLanguage,
    ): CreationItem
}

class SampleAiRepository : AiRepository {
    override val isLiveGeminiConnected: Boolean = false
    override val statusNotice: String =
        "Sample preview — live Gemini AI features require Firebase AI Logic."

    override suspend fun askAm(
        question: String,
        subject: Subject,
        language: AppLanguage,
        imageUri: String?,
    ): ChatMessage {
        delay(650)
        val q = question.trim()
        val hasImage = !imageUri.isNullOrBlank()
        val resolvedSubject = if (subject == Subject.ALL) detectSubject(q) else subject
        val isPidgin = language == AppLanguage.PIDGIN

        val solution = buildTeacherSolution(
            question = q.ifBlank { if (hasImage) "Solve the question in my uploaded photo" else "Explain this topic" },
            subject = resolvedSubject,
            isPidgin = isPidgin,
            hasImage = hasImage,
        )

        return ChatMessage(
            id = UUID.randomUUID().toString(),
            isUser = false,
            text = solution.intro,
            subject = resolvedSubject,
            language = language,
            steps = solution.steps,
            formulaOrRule = solution.formula,
            finalAnswer = solution.finalAnswer,
            teacherTip = solution.tip,
            isSamplePreview = true,
        )
    }

    override suspend fun transformPicture(
        style: TransformStyle,
        prompt: String,
        imageUri: String?,
    ): CreationItem {
        delay(850)
        val note = prompt.trim().ifBlank { "Clean bright portrait polish" }
        val backdrop = style.previewRes ?: R.drawable.img_hero_gordi
        return CreationItem(
            id = UUID.randomUUID().toString(),
            mode = CreateMode.TRANSFORM_PICTURE,
            title = "${style.displayName} Style Preview",
            subtitle = if (imageUri != null) "Applied to your uploaded photo" else "Sample ${style.displayName} showcase",
            resultSummary = "${style.promptSummary} Direction: \"$note\".\n\n$statusNotice",
            styleName = style.displayName,
            imageUri = imageUri,
            backdropRes = backdrop,
            badgeColorHex = style.tintHex,
            isSamplePreview = true,
        )
    }

    override suspend fun transformToVideo(
        style: TransformStyle,
        motion: CameraMotion,
        durationSec: Int,
        prompt: String,
        imageUri: String?,
    ): CreationItem {
        delay(950)
        val note = prompt.trim().ifBlank { "Smooth radiant motion" }
        val backdrop = style.previewRes ?: R.drawable.img_style_cinematic
        return CreationItem(
            id = UUID.randomUUID().toString(),
            mode = CreateMode.PICTURE_TO_VIDEO,
            title = "${style.displayName} Motion · ${durationSec}s",
            subtitle = "Your Photo. Now In Motion. (${motion.label})",
            resultSummary = "Previewing ${motion.label.lowercase()} animation over ${style.displayName} lighting grade ($durationSec seconds). Direction: \"$note\".\n\n$statusNotice",
            styleName = style.displayName,
            motionName = motion.label,
            durationSec = durationSec,
            imageUri = imageUri,
            backdropRes = backdrop,
            badgeColorHex = style.tintHex,
            isSamplePreview = true,
        )
    }

    override suspend fun meetCelebrity(
        scene: CelebrityScene,
        caption: String,
        imageUri: String?,
    ): CreationItem {
        delay(850)
        val cleanCaption = caption.trim().ifBlank { "Caught shining live on the blue carpet!" }
        return CreationItem(
            id = UUID.randomUUID().toString(),
            mode = CreateMode.MEET_CELEBRITY,
            title = scene.displayName,
            subtitle = scene.venue,
            resultSummary = "Celebrity-style VIP scene framed at ${scene.venue} with bright studio flash highlights. Caption: \"$cleanCaption\".\n\n$statusNotice",
            styleName = scene.displayName,
            imageUri = imageUri,
            backdropRes = scene.previewRes,
            badgeColorHex = 0xFF0A58F6,
            isSamplePreview = true,
        )
    }

    override suspend fun createVibe(
        template: VibeTemplate,
        prompt: String,
        language: AppLanguage,
    ): CreationItem {
        delay(750)
        val cleanPrompt = prompt.trim().ifBlank { template.samplePrompt }
        val vibeOutput = when (template) {
            VibeTemplate.AFRO_COMIC -> if (language == AppLanguage.PIDGIN) {
                "Title: SUPER GORDI · LAGOS FLASH\nTagline: \"Zero dulling, full brilliance!\"\nConcept: Bright sapphire cape, lightning sky streaks, comic starburst border featuring \"$cleanPrompt\"."
            } else {
                "Title: SKYWARD LEGEND\nTagline: \"Bright energy. Bold moves.\"\nConcept: Electric blue & white cel-shaded comic poster highlighting \"$cleanPrompt\"."
            }
            VibeTemplate.MOVIE_TITLE -> if (language == AppLanguage.PIDGIN) {
                "Now Showing: BIG VIBE CHRONICLES\n\"One squad. One dream. Pure soft life.\"\nFeatured plot: $cleanPrompt."
            } else {
                "Now Showing: THE BRIGHT HORIZON\n\"Every moment deserves the big screen.\"\nFeatured synopsis: $cleanPrompt."
            }
            VibeTemplate.BIRTHDAY_FLYER -> if (language == AppLanguage.PIDGIN) {
                "Happy Birthday Champion!\nMore grace, fresh wins, and soft life steady! Dedicated to: $cleanPrompt."
            } else {
                "Wishing You a Royal Birthday!\nBright skies, joyful moments, and endless milestones ahead. For: $cleanPrompt."
            }
            VibeTemplate.HYPE_CAPTION -> if (language == AppLanguage.PIDGIN) {
                "1. \"No noise, just clean drip and pure blue sky energy.\"\n2. \"If e no shine, e no be Gordi Vibe!\"\n3. \"Camera ready, pressure low, standards high.\" — $cleanPrompt"
            } else {
                "1. \"Crisp energy, bright skies, zero compromises.\"\n2. \"Built for the spotlight, styled in pure clarity.\"\n3. \"Fresh drop, timeless vibe.\" — $cleanPrompt"
            }
            VibeTemplate.CAMPUS_QUOTE -> if (language == AppLanguage.PIDGIN) {
                "\"Read small today, smile big when result land. You get this!\" — Study boost for: $cleanPrompt"
            } else {
                "\"Consistent small steps build unshakable confidence on exam day.\" — Focus note for: $cleanPrompt"
            }
            VibeTemplate.GLOW_UP_BIO -> if (language == AppLanguage.PIDGIN) {
                "Big thinker • Clean vibes • Building my future one smart move at a time. Love: $cleanPrompt."
            } else {
                "Curious creator • Bright mindset • Turning ideas into standout moments. Passions: $cleanPrompt."
            }
        }

        return CreationItem(
            id = UUID.randomUUID().toString(),
            mode = CreateMode.VIBE_AM,
            title = template.displayName,
            subtitle = template.badge,
            resultSummary = "$vibeOutput\n\n$statusNotice",
            styleName = template.displayName,
            backdropRes = if (template == VibeTemplate.BIRTHDAY_FLYER) R.drawable.img_style_royal else R.drawable.img_hero_gordi,
            badgeColorHex = template.accentHex,
            isSamplePreview = true,
        )
    }

    private fun detectSubject(q: String): Subject {
        val low = q.lowercase()
        return when {
            listOf("x²", "x^2", "solve", "equation", "triangle", "fraction", "percent", "algebra", "2x").any { it in low } -> Subject.MATH
            listOf("velocity", "accelerat", "force", "newton", "mass", "energy", "ohm", "speed", "distance", "circuit").any { it in low } -> Subject.PHYSICS
            listOf("balance", "h2", "h₂", "o2", "o₂", "atom", "acid", "ph", "mole", "chemical", "reaction").any { it in low } -> Subject.CHEMISTRY
            listOf("cell", "photosynthesis", "mitosis", "dna", "organ", "plant", "blood", "ecosystem").any { it in low } -> Subject.BIOLOGY
            listOf("active", "passive", "verb", "noun", "grammar", "essay", "sentence", "tense").any { it in low } -> Subject.ENGLISH
            listOf("simile", "metaphor", "poem", "novel", "drama", "irony").any { it in low } -> Subject.LITERATURE
            listOf("demand", "supply", "inflation", "gdp", "market", "price").any { it in low } -> Subject.ECONOMICS
            listOf("government", "democracy", "executive", "legislat", "judiciar", "constitution").any { it in low } -> Subject.GOVERNMENT
            listOf("binary", "algorithm", "cpu", "python", "code", "loop", "decimal").any { it in low } -> Subject.COMPUTER
            else -> Subject.MATH
        }
    }

    private data class TeacherSolution(
        val intro: String,
        val steps: List<StepSection>,
        val formula: String?,
        val finalAnswer: String,
        val tip: String,
    )

    private fun buildTeacherSolution(
        question: String,
        subject: Subject,
        isPidgin: Boolean,
        hasImage: Boolean,
    ): TeacherSolution {
        val photoPrefix = if (hasImage) {
            if (isPidgin) "I don see the photo you snap! " else "I received your question photo! "
        } else {
            ""
        }

        val low = question.lowercase()

        // Smart sample worked examples for key school subjects
        if ("2x + 7 = 19" in low || (subject == Subject.MATH && "2x" in low)) {
            return TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "No worry at all — make we break this linear equation down gentle gentle:"
                } else {
                    "Great question! Let's solve this linear equation step by step like a classroom walkthrough:"
                },
                steps = listOf(
                    StepSection(
                        "Step 1 · Write the equation",
                        "2x + 7 = 19",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Comot 7 from both sides" else "Step 2 · Subtract 7 from both sides",
                        "2x + 7 − 7 = 19 − 7  →  2x = 12",
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Divide both sides by 2" else "Step 3 · Divide both sides by 2",
                        "2x ÷ 2 = 12 ÷ 2  →  x = 6",
                    ),
                    StepSection(
                        if (isPidgin) "Step 4 · Check am well" else "Step 4 · Verify your answer",
                        "2(6) + 7 = 12 + 7 = 19 ✓",
                    ),
                ),
                formula = "Balance rule: do the exact same operation to both sides of the equals sign.",
                finalAnswer = "x = 6",
                tip = if (isPidgin) {
                    "Always plug your answer back inside the original question so you go sure 100%!"
                } else {
                    "Always substitute your result back into the original equation to confirm."
                },
            )
        }

        return when (subject) {
            Subject.MATH -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "Oya, make we solve \"x² − 5x + 6 = 0\" step by step (sample Mathematics walkthrough for \"$question\"):"
                } else {
                    "Let's work through a clear Mathematics example (sample walkthrough for \"$question\"):"
                },
                steps = listOf(
                    StepSection(
                        if (isPidgin) "Step 1 · Spot a, b, and c" else "Step 1 · Identify coefficients",
                        "In x² − 5x + 6 = 0, we have a = 1, b = −5, and c = 6.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Find two numbers" else "Step 2 · Find factor pair",
                        "We need two numbers that multiply to +6 and add up to −5. Those numbers are −2 and −3.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Factorise the bracket" else "Step 3 · Write in factored form",
                        "(x − 2)(x − 3) = 0",
                    ),
                    StepSection(
                        if (isPidgin) "Step 4 · Set each bracket to zero" else "Step 4 · Solve each factor",
                        "x − 2 = 0 → x = 2   OR   x − 3 = 0 → x = 3",
                    ),
                ),
                formula = "x² + (p + q)x + pq = (x + p)(x + q)",
                finalAnswer = "x = 2 or x = 3",
                tip = if (isPidgin) {
                    "Check am: (−2) × (−3) = +6 and (−2) + (−3) = −5. E correct well!"
                } else {
                    "Quick check: 2² − 5(2) + 6 = 0 and 3² − 5(3) + 6 = 0."
                },
            )

            Subject.PHYSICS -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "Physics sweet when you follow the formula! Here be sample step-by-step solution:"
                } else {
                    "Here is a step-by-step Physics motion walkthrough (sample preview):"
                },
                steps = listOf(
                    StepSection(
                        if (isPidgin) "Step 1 · List wetin dem give you" else "Step 1 · List known values",
                        "Initial velocity u = 0 m/s (from rest), acceleration a = 3 m/s², time t = 8 s.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Pick the right equation" else "Step 2 · Choose the kinematic equation",
                        "Use s = ut + ½at² because we want distance (s) and we know u, a, and t.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Put numbers inside" else "Step 3 · Substitute the values",
                        "s = (0)(8) + ½ × 3 × 8² = 0 + 1.5 × 64 = 96 m",
                    ),
                ),
                formula = "s = ut + ½at²",
                finalAnswer = "s = 96 metres",
                tip = if (isPidgin) {
                    "No forget unit o! Distance for Physics always carry metres (m)."
                } else {
                    "Always include SI units (metres, seconds, m/s²) in your final Physics answer."
                },
            )

            Subject.CHEMISTRY -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "Make we balance chemical equation without stress (sample Chemistry guide):"
                } else {
                    "Let's balance the chemical equation carefully atom by atom (sample preview):"
                },
                steps = listOf(
                    StepSection(
                        "Step 1 · Write unbalanced equation",
                        "H₂ + O₂ → H₂O",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Count atoms for left and right" else "Step 2 · Count atoms on each side",
                        "Left: H = 2, O = 2  |  Right: H = 2, O = 1 (Oxygen never balance yet!)",
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Put 2 in front of H₂O and H₂" else "Step 3 · Place coefficients",
                        "2H₂ + O₂ → 2H₂O  →  Left: H = 4, O = 2  |  Right: H = 4, O = 2 ✓",
                    ),
                ),
                formula = "Law of Conservation of Mass: atoms on reactants side = atoms on products side.",
                finalAnswer = "2H₂ + O₂ → 2H₂O",
                tip = if (isPidgin) {
                    "Only change the big number in front (coefficient), never change the small subscript!"
                } else {
                    "Adjust coefficients in front of molecules—never change chemical subscripts."
                },
            )

            Subject.BIOLOGY -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "Photosynthesis na how green plant dey cook im own food with sunlight! Check the steps:"
                } else {
                    "Photosynthesis is how green plants convert sunlight into chemical food energy (sample preview):"
                },
                steps = listOf(
                    StepSection(
                        if (isPidgin) "Step 1 · Wetin plant collect?" else "Step 1 · Raw materials absorbed",
                        "Roots absorb water (H₂O) while leaves take in carbon dioxide (CO₂) through stomata.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Wetin trigger am?" else "Step 2 · Light energy capture",
                        "Chlorophyll inside chloroplasts traps sunlight energy.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Wetin come out?" else "Step 3 · Products released",
                        "The plant produces glucose (food) and releases oxygen (O₂) into the air.",
                    ),
                ),
                formula = "6CO₂ + 6H₂O —(sunlight & chlorophyll)→ C₆H₁₂O₆ + 6O₂",
                finalAnswer = "Glucose (C₆H₁₂O₆) + Oxygen (O₂)",
                tip = if (isPidgin) {
                    "Remember: CO₂ + Water + Sunlight = Glucose + Oxygen. Easy to pass exam!"
                } else {
                    "Memorize both the word equation and balanced symbol equation for exams."
                },
            )

            Subject.ENGLISH -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "English grammar easy when you spot who dey do the action! Check this sample breakdown:"
                } else {
                    "The easiest way to tell active from passive voice is to look at who performs the action (sample preview):"
                },
                steps = listOf(
                    StepSection(
                        "Step 1 · Active Voice",
                        "Subject DOES the action: \"Ada solved the math problem.\"",
                    ),
                    StepSection(
                        "Step 2 · Passive Voice",
                        "Subject RECEIVES the action: \"The math problem was solved by Ada.\"",
                    ),
                    StepSection(
                        "Step 3 · More Examples",
                        "Active: \"The teacher praised him.\" → Passive: \"He was praised by the teacher.\"",
                    ),
                ),
                formula = "Passive Voice = Object + form of 'be' + Past Participle (+ by Subject)",
                finalAnswer = "Active = doer first · Passive = receiver first",
                tip = if (isPidgin) {
                    "Use active voice for sharp, strong essay writing!"
                } else {
                    "Prefer active voice for clearer, punchier essays and reports."
                },
            )

            else -> TeacherSolution(
                intro = photoPrefix + if (isPidgin) {
                    "Nice ${subject.displayName} question! Here be clean sample teacher breakdown for \"$question\":"
                } else {
                    "Here is a clear ${subject.displayName} sample teacher walkthrough for \"$question\":"
                },
                steps = listOf(
                    StepSection(
                        if (isPidgin) "Step 1 · Understand the main idea" else "Step 1 · Identify the core concept",
                        "Focus on the exact key term asked in ${subject.displayName} before writing your explanation.",
                    ),
                    StepSection(
                        if (isPidgin) "Step 2 · Break am into key points" else "Step 2 · Structure 2–3 clear points",
                        if (subject == Subject.COMPUTER) {
                            "For binary 1101₂: (1×8) + (1×4) + (0×2) + (1×1) = 8 + 4 + 0 + 1 = 13₁₀."
                        } else if (subject == Subject.GOVERNMENT) {
                            "1. Executive (implements laws), 2. Legislature (makes laws), 3. Judiciary (interprets laws)."
                        } else if (subject == Subject.ECONOMICS) {
                            "When price rises, quantity demanded falls (ceteris paribus) while quantity supplied usually rises."
                        } else {
                            "Simile compares using 'like' or 'as' (brave as a lion). Metaphor states it directly (he is a lion)."
                        },
                    ),
                    StepSection(
                        if (isPidgin) "Step 3 · Give one sharp example" else "Step 3 · Support with an example",
                        "Backing every definition with one clean example earns extra exam marks.",
                    ),
                ),
                formula = if (subject == Subject.COMPUTER) "Positional weights: 8 · 4 · 2 · 1" else null,
                finalAnswer = if (subject == Subject.COMPUTER) "1101₂ = 13₁₀" else "Structured ${subject.displayName} key points ready",
                tip = if (isPidgin) {
                    "Connect Firebase AI Logic for full live answers to any custom ${subject.displayName} question!"
                } else {
                    "Enable Firebase AI Logic to unlock live Gemini answers for any custom ${subject.displayName} question."
                },
            )
        }
    }
}
