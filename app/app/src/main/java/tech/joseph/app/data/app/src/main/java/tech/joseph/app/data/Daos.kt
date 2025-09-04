package tech.joseph.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SymptomDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg symptoms: SymptomEntity)

    @Query("SELECT * FROM SymptomEntity WHERE name LIKE '%' || :q || '%' OR synonyms LIKE '%' || :q || '%' LIMIT 20")
    suspend fun search(q: String): List<SymptomEntity>
}

@Dao
interface ConditionDao {
    @Query("SELECT * FROM ConditionEntity WHERE name LIKE '%' || :q || '%' LIMIT 20")
    suspend fun search(q: String): List<ConditionEntity>
}

@Dao
interface MedicationDao {
    @Query("SELECT * FROM MedicationEntity WHERE name LIKE '%' || :q || '%' LIMIT 20")
    suspend fun search(q: String): List<MedicationEntity>
}

@Dao
interface ConversationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(turn: ConversationTurn)
}
