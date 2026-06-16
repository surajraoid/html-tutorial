package com.tutorialspoint.htmltutorial.topic

import kotlinx.coroutines.flow.Flow

interface TopicRepo {
    suspend fun getTopics(): Flow<List<Topic>>
    suspend fun addTopic(topic: Topic)
    suspend fun updateTopic(uid: Int, flag: Boolean)
    suspend fun getNumFiles() : Int;
}