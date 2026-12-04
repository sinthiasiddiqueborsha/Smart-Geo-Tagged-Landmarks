package com.example.smartlandmarks.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.smartlandmarks.data.local.dao.LandmarkDao
import com.example.smartlandmarks.data.local.dao.PendingQueueDao
import com.example.smartlandmarks.data.local.dao.VisitRecordDao
import com.example.smartlandmarks.data.local.entity.LandmarkEntity
import com.example.smartlandmarks.data.local.entity.PendingQueueEntity
import com.example.smartlandmarks.data.local.entity.VisitRecordEntity

@Database(
    entities = [LandmarkEntity::class, VisitRecordEntity::class, PendingQueueEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun landmarkDao(): LandmarkDao
    abstract fun visitRecordDao(): VisitRecordDao
    abstract fun pendingQueueDao(): PendingQueueDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smart_landmarks_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
