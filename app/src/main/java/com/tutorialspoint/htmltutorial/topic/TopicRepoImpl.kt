package com.tutorialspoint.htmltutorial.topic

import kotlinx.coroutines.flow.Flow
import java.util.Locale

class TopicRepoImpl(private val database: AppDatabase) : TopicRepo{

    private val dao = database.topicDao()
    override suspend fun getTopics(): Flow<List<Topic>> {
        return dao.getAll();
    }

    override suspend fun addTopic(topic: Topic) {
        dao.insertAll(topic)
    }

    override suspend fun updateTopic(uid: Int, flag: Boolean) {
        dao.updateTopic(uid, flag)
    }

    override suspend fun getNumFiles(): Int {
        return dao.getCount();
    }


}