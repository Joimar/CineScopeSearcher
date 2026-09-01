package com.example.cinescopesearcher.data.local

import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import com.example.cinescopesearcher.data.local.entities.MovieEntity

@Database(entities = [MovieEntity::class], version = 1, exportSchema = false)
abstract class MovieDatabase: RoomDatabase() {
    abstract fun movieDao(): MovieDao

    companion object
    {
        @Volatile
        private var INSTANCE: MovieDatabase? = null

        fun getInstance(context:Context): MovieDatabase
        {
            return INSTANCE ?: synchronized(this)
            {
                val instance = Room.databaseBuilder(context.applicationContext,
                    MovieDatabase::class.java,
                    "cinescope_database").build()
                INSTANCE = instance
                instance
            }
        }
    }
}