package tech.joseph.app.knowledge

import tech.joseph.app.data.ConditionEntity
import tech.joseph.app.data.MedicationEntity

interface KnowledgeRepository {
    suspend fun searchBySymptom(symptom: String): List<ConditionEntity>
    suspend fun getMedication(name: String): MedicationEntity?
}
