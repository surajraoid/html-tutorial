package com.tutorialspoint.htmltutorial

import android.app.Application
import androidx.room.Room
import com.tutorialspoint.htmltutorial.topic.TopicRepo
import com.tutorialspoint.htmltutorial.topic.TopicRepoImpl
import com.tutorialspoint.htmltutorial.topic.AppDatabase
import org.koin.core.context.startKoin
import org.koin.dsl.bind
import org.koin.dsl.module

class KoinApp:Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin{
            modules(
                module{
                    single {
                        Room.databaseBuilder(
                            this@KoinApp,
                            AppDatabase::class.java,
                            "database16",
                        ).fallbackToDestructiveMigration()
                            .build()
                    }
                    single {
                        TopicRepoImpl(database = get())
                    } bind TopicRepo::class
                }
            )
        }
    }
}