package com.tutorialspoint.htmltutorial.topic

import android.app.Application
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow


@Entity(tableName = "topic")
data class Topic(
    @PrimaryKey val uid: Int,
    @ColumnInfo(name="topicName") val topicName: String,
    @ColumnInfo(name="isChecked") var isChecked: Boolean
)

@Dao
interface TopicDao {
    @Query("SELECT * FROM topic")
    fun getAll(): Flow<List<Topic>>

    @Query("SELECT COUNT(*) FROM topic")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg topics: Topic)

    @Query("UPDATE topic SET isChecked=(:flag) WHERE uid = (:uid)")
    suspend fun updateTopic(uid: Int, flag: Boolean)

    @Delete
    suspend fun delete(topic: Topic)
}

@Database(entities = [Topic::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun topicDao(): TopicDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "topicDatabase"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

class TopicViewModel(application: Application) : ViewModel() {

    private val topicRepository:TopicRepository

    init {
        val userDB = AppDatabase.getDatabase(application)
        val userDao = userDB.topicDao()
        topicRepository = TopicRepository(userDao)
    }

    fun fetchAllTopics() : Flow<List<Topic>>{
        return  topicRepository.fetchAllTopics
    }

    fun insertTopic(topic: Topic){
        // Should be in scope
    }
}

class TopicRepository(private val topicDao:TopicDao) {

    val fetchAllTopics: Flow<List<Topic>> = topicDao.getAll()

    suspend fun insertTopic(topic: Topic) {
        topicDao.insertAll(topic)
    }

    suspend fun updateTopic(uid: Int, isChecked: Boolean){
        topicDao.updateTopic(uid, isChecked)
    }
}
