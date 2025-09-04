package tech.joseph.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class SymptomEntity(
    @PrimaryKey val id: String,
    val name: String,
    val synonyms: String
)

@Entity
data class ConditionEntity(
    @PrimaryKey val id: String,
    val name: String,
    val summary: String
)

@Entity
data class MedicationEntity(
    @PrimaryKey val id: String,
    val name: String,
    val indications: String,
    val interactions: String,
    val cautions: String
)

@Entity(primaryKeys = ["ts","text"])
data class ConversationTurn(
    val ts: Long,
    val role: String,
    val text: String,
    val mode: String
)
