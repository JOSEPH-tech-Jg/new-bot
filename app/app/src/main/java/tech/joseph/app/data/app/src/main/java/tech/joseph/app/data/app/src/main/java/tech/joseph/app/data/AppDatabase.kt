package tech.joseph.app.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SymptomEntity::class, ConditionEntity::class, MedicationEntity::class, ConversationTurn::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun symptomDao(): SymptomDao
    abstract fun conditionDao(): ConditionDao
    abstract fun medicationDao(): MedicationDao
    abstract fun conversationDao(): ConversationDao
}
