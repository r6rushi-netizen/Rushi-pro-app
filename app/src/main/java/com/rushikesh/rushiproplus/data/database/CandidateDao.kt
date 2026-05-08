package com.rushikesh.rushiproplus.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CandidateDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCandidate(candidate: CandidateEntity): Long

    @Delete
    suspend fun deleteCandidate(candidate: CandidateEntity)

    @Update
    suspend fun updateCandidate(candidate: CandidateEntity)

    @Query("SELECT * FROM candidates ORDER BY createdAt DESC")
    fun getAllCandidates(): Flow<List<CandidateEntity>>

    @Query("SELECT * FROM candidates WHERE name LIKE '%' || :query || '%' OR designation LIKE '%' || :query || '%' OR skills LIKE '%' || :query || '%' ORDER BY createdAt DESC")
    fun searchCandidates(query: String): Flow<List<CandidateEntity>>

    @Query("SELECT COUNT(*) FROM candidates")
    suspend fun getCandidateCount(): Int

    @Query("DELETE FROM candidates WHERE id = :id")
    suspend fun deleteCandidateById(id: Int)
}
