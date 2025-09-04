package tech.joseph.app.knowledge

import tech.joseph.app.data.ConditionEntity
import tech.joseph.app.data.MedicationEntity

class RemoteKnowledgeRepository : KnowledgeRepository {
    override suspend fun searchBySymptom(symptom: String): List<ConditionEntity> {
        return listOf(ConditionEntity("c1", "Tension headache", "Common headache often from stress or dehydration."))
    }

    override suspend fun getMedication(name: String): MedicationEntity? {
        return MedicationEntity("m1", "Ibuprofen", "Pain and fever", "Warfarin: increased bleeding risk", "Avoid if allergic or with severe kidney disease")
    }
}
