package com.tutorialspoint.htmltutorial

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorialspoint.htmltutorial.topic.Topic
import com.tutorialspoint.htmltutorial.topic.TopicRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class HomeTopicViewModel:ViewModel(), KoinComponent {
    private val repo: TopicRepo by inject()
    private val _topics:MutableStateFlow<List<Topic>> = MutableStateFlow(emptyList())
    val todos = _topics.asStateFlow()

    init {
        isRecordExist()
        getTopics()
    }

    private fun getTopics(){
        viewModelScope.launch(Dispatchers.IO){
            repo.getTopics().collect{data->
                _topics.update { data }
            }
        }

    }

    fun updateTopic(uid: Int, isChecked: Boolean){
        viewModelScope.launch(Dispatchers.IO){
            repo.updateTopic(uid, isChecked)
        }
    }

    fun isRecordExist() {
        viewModelScope.launch(Dispatchers.IO) {
            val count = repo.getNumFiles()
            if (count == 0) {
                val initialTopics = listOf(
                    Topic(1, "HTML Introduction", false),
                    Topic(2, "HTML Elements", false),
                    Topic(3, "HTML Attributes", false),
                    Topic(4, "HTML Headings", false),
                    Topic(5, "HTML Paragraphs", false),
                    Topic(6, "HTML Styles", false),
                    Topic(7, "HTML Links", false),
                    Topic(8, "HTML Tables", false),
                    Topic(9, "HTML Lists", false),
                    Topic(10, "HTML Block and Inline Elements", false),
                    Topic(11, "HTML Div Element", false),
                    Topic(12, "HTML class Attribute", false),
                    Topic(13, "HTML id Attribute", false),
                    Topic(14, "HTML File Paths", false),
                    Topic(15, "HTML - The Head Element", false),
                    Topic(16, "HTML Forms", false)
                )
                initialTopics.forEach { repo.addTopic(it) }
            }
        }
    }

}