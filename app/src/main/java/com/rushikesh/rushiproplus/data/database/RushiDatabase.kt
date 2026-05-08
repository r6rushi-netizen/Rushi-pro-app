package com.rushikesh.rushiproplus.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [CandidateEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RushiDatabase : RoomDatabase() {

    abstract fun candidateDao(): CandidateDao

    companion object {
        @Volatile
        private var INSTANCE: RushiDatabase? = null

        fun getDatabase(context: Context): RushiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RushiDatabase::class.java,
                    "rushi_pro_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
