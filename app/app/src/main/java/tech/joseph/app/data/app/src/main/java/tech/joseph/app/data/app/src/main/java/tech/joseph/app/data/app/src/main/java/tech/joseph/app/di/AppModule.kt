package tech.joseph.app.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import tech.joseph.app.data.AppDatabase
import tech.joseph.app.knowledge.RemoteKnowledgeRepository
import tech.joseph.app.knowledge.KnowledgeRepository
import tech.joseph.app.nlu.NluEngine
import tech.joseph.app.nlu.SimpleNluEngine
import tech.joseph.app.voice.FirebaseVoiceService
import tech.joseph.app.voice.VoiceService
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(appContext: Context): AppDatabase {
        return Room.databaseBuilder(appContext, AppDatabase::class.java, "joseph-db").build()
    }

    @Provides
    @Singleton
    fun provideVoiceService(appContext: Context): VoiceService = FirebaseVoiceService(appContext)

    @Provides
    @Singleton
    fun provideNluEngine(): NluEngine = SimpleNluEngine()

    @Provides
    @Singleton
    fun provideKnowledgeRepository(): KnowledgeRepository = RemoteKnowledgeRepository()
}
