package com.jacqulin.gainly.core.database.di

import android.content.Context
import androidx.room.Room
import com.jacqulin.gainly.core.database.GainlyDatabase
import com.jacqulin.gainly.core.database.dao.FriendDao
import com.jacqulin.gainly.core.database.dao.WorkoutDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    internal fun provideDatabase(@ApplicationContext context: Context): GainlyDatabase {
        val db = Room.databaseBuilder(
            context,
            GainlyDatabase::class.java,
            "db"
        )
            .fallbackToDestructiveMigration(true)
//            .addMigrations(FriendsDatabase.MIGRATION_1_2, FriendsDatabase.MIGRATION_2_3)
            .build()
        return db
    }

    @Provides
    internal fun provideFriendDao(db: GainlyDatabase): FriendDao = db.friendDao()

    @Provides
    internal fun provideWorkoutDao(db: GainlyDatabase): WorkoutDao = db.workoutDao()
}
