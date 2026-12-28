package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.R
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.CreateMode
import com.example.model.CreationItem
import com.example.model.StepSection
import com.example.model.Subject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Entity(tableName = "creations")
data class CreationEntity(
    @PrimaryKey val id: String,
    val mode: String,
    val title: String,
    val subtitle: String,
    val resultSummary: String,
    val styleName: String?,
    val motionName: String?,
    val durationSec: Int?,
    val imageUri: String?,
    val backdropRes: Int,
    val badgeColorHex: Long,
    val isSamplePreview: Boolean,
    val createdAtMs: Long,
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String,
    val isUser: Boolean,
    val text: String,
    val subject: String,
    val language: String,
    val imageUri: String?,
    val stepsSerialized: String,
    val formulaOrRule: String?,
    val finalAnswer: String?,
    val teacherTip: String?,
    val isSamplePreview: Boolean,
    val timestampMs: Long,
)

@Dao
interface CreationDao {
    @Query("SELECT * FROM creations ORDER BY createdAtMs DESC")
    fun observeAll(): Flow<List<CreationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: CreationEntity)

    @Query("DELETE FROM creations WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_messages ORDER BY timestampMs ASC")
    fun observeAll(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: ChatMessageEntity)

    @Query("DELETE FROM chat_messages")
    suspend fun clearAll()
}

@Database(
    entities = [CreationEntity::class, ChatMessageEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class GordiDatabase : RoomDatabase() {
    abstract fun creationDao(): CreationDao
    abstract fun chatMessageDao(): ChatMessageDao

    companion object {
        @Volatile
        private var INSTANCE: GordiDatabase? = null

        fun getInstance(context: Context): GordiDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GordiDatabase::class.java,
                    "gordi_vibe_db",
                ).fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

private const val STEP_SEP = "||STEP||"
private const val FIELD_SEP = "||FIELD||"

fun CreationItem.toEntity() = CreationEntity(
    id = id,
    mode = mode.name,
    title = title,
    subtitle = subtitle,
    resultSummary = resultSummary,
    styleName = styleName,
    motionName = motionName,
    durationSec = durationSec,
    imageUri = imageUri,
    backdropRes = backdropRes,
    badgeColorHex = badgeColorHex,
    isSamplePreview = isSamplePreview,
    createdAtMs = createdAtMs,
)

fun CreationEntity.toDomain() = CreationItem(
    id = id,
    mode = runCatching { CreateMode.valueOf(mode) }.getOrDefault(CreateMode.TRANSFORM_PICTURE),
    title = title,
    subtitle = subtitle,
    resultSummary = resultSummary,
    styleName = styleName,
    motionName = motionName,
    durationSec = durationSec,
    imageUri = imageUri,
    backdropRes = if (backdropRes != 0) backdropRes else R.drawable.img_hero_gordi,
    badgeColorHex = badgeColorHex,
    isSamplePreview = isSamplePreview,
    createdAtMs = createdAtMs,
)

fun ChatMessage.toEntity() = ChatMessageEntity(
    id = id,
    isUser = isUser,
    text = text,
    subject = subject.name,
    language = language.name,
    imageUri = imageUri,
    stepsSerialized = steps.joinToString(STEP_SEP) { "${it.heading}$FIELD_SEP${it.body}" },
    formulaOrRule = formulaOrRule,
    finalAnswer = finalAnswer,
    teacherTip = teacherTip,
    isSamplePreview = isSamplePreview,
    timestampMs = timestampMs,
)

fun ChatMessageEntity.toDomain(): ChatMessage {
    val parsedSteps = if (stepsSerialized.isBlank()) {
        emptyList()
    } else {
        stepsSerialized.split(STEP_SEP).mapNotNull { part ->
            val fields = part.split(FIELD_SEP)
            if (fields.size == 2) StepSection(fields[0], fields[1]) else null
        }
    }
    return ChatMessage(
        id = id,
        isUser = isUser,
        text = text,
        subject = runCatching { Subject.valueOf(subject) }.getOrDefault(Subject.ALL),
        language = runCatching { AppLanguage.valueOf(language) }.getOrDefault(AppLanguage.ENGLISH),
        imageUri = imageUri,
        steps = parsedSteps,
        formulaOrRule = formulaOrRule,
        finalAnswer = finalAnswer,
        teacherTip = teacherTip,
        isSamplePreview = isSamplePreview,
        timestampMs = timestampMs,
    )
}

class LocalStorageRepository(database: GordiDatabase) {
    private val creationDao = database.creationDao()
    private val chatDao = database.chatMessageDao()

    val creations: Flow<List<CreationItem>> =
        creationDao.observeAll().map { list -> list.map { it.toDomain() } }

    val messages: Flow<List<ChatMessage>> =
        chatDao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun saveCreation(item: CreationItem) = creationDao.insert(item.toEntity())
    suspend fun deleteCreation(id: String) = creationDao.deleteById(id)
    suspend fun saveMessage(message: ChatMessage) = chatDao.insert(message.toEntity())
    suspend fun clearChat() = chatDao.clearAll()
}
