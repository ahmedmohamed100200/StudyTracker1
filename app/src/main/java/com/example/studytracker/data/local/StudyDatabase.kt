package com.example.studytracker.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.studytracker.data.local.dao.TopicDao
import com.example.studytracker.data.local.entity.TopicEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [TopicEntity::class], version = 1, exportSchema = false)
abstract class StudyDatabase : RoomDatabase() {

    abstract fun topicDao(): TopicDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        fun getInstance(context: Context): StudyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StudyDatabase::class.java,
                    "study_tracker_database",
                )
                    .addCallback(StudyDatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class StudyDatabaseCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateInitialTopics(database.topicDao())
                    }
                }
            }

            private suspend fun populateInitialTopics(topicDao: TopicDao) {
                val initialTopics = listOf(
                    TopicEntity(
                        title = "Kotlin Basics",
                        isDone = true,
                        note = "Learn Kotlin variables and functions",
                    ),
                    TopicEntity(
                        title = "Jetpack Compose",
                        isDone = false,
                        note = "Learn how to build UI",
                    ),
                    TopicEntity(
                        title = "Kotlin OOP",
                        isDone = true,
                        note = "Learn classes and inheritance",
                    ),
                    TopicEntity(
                        title = "Android Development",
                        isDone = true,
                        note = "Learn Android development",
                    ),
                    TopicEntity(
                        title = "Functions in Kotlin",
                        isDone = true,
                        note = "Learn Kotlin functions",
                    ),
                )
                for (topic in initialTopics) {
                    topicDao.insertTopic(topic)
                }
            }
        }
    }
}
