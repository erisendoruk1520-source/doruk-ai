package com.doruk.ai.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.doruk.ai.data.local.dao.ChatMessageDao
import com.doruk.ai.data.local.dao.ChatSessionDao
import com.doruk.ai.data.local.dao.UserMemoryDao
import com.doruk.ai.data.local.entity.ChatMessageEntity
import com.doruk.ai.data.local.entity.ChatSessionEntity
import com.doruk.ai.data.local.entity.UserMemoryEntity
import com.doruk.ai.data.local.converter.DateConverter

@Database(
    entities = [
        ChatSessionEntity::class,
        ChatMessageEntity::class,
        UserMemoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverter::class)
abstract class DorukDatabase : RoomDatabase() {
    abstract fun chatSessionDao(): ChatSessionDao
    abstract fun chatMessageDao(): ChatMessageDao
    abstract fun userMemoryDao(): UserMemoryDao

    companion object {
        @Volatile
        private var instance: DorukDatabase? = null

        fun getInstance(context: Context): DorukDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    DorukDatabase::class.java,
                    "doruk_database"
                ).build().also { instance = it }
            }
        }
    }
}
