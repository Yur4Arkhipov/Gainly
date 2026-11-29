package com.jacqulin.gainly.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jacqulin.gainly.core.database.dao.FriendDao
import com.jacqulin.gainly.core.database.dao.WorkoutDao
import com.jacqulin.gainly.core.database.entity.ExerciseEntity
import com.jacqulin.gainly.core.database.entity.FriendEntity
import com.jacqulin.gainly.core.database.entity.SetEntity
import com.jacqulin.gainly.core.database.entity.WorkoutEntity

@Database(
    entities = [
        FriendEntity::class,
        WorkoutEntity::class,
        ExerciseEntity::class,
        SetEntity::class
    ],
    version = 2
)
abstract class GainlyDatabase : RoomDatabase() {
    abstract fun friendDao(): FriendDao
    abstract fun workoutDao(): WorkoutDao

    companion object {
//        val MIGRATION_1_2 = object : Migration(1, 2) {
//            override fun migrate(db: SupportSQLiteDatabase) {
//                db.execSQL("ALTER TABLE meal ADD COLUMN imageUri TEXT")
//            }
//        }
//
//        val MIGRATION_2_3 = object : Migration(2, 3) {
//            override fun migrate(db: SupportSQLiteDatabase) {
//                db.execSQL("ALTER TABLE meal ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
//            }
//        }
    }
}
