package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Student::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studentDao(): StudentDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val databaseCallback =
            object : RoomDatabase.Callback() {

                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)

                    db.execSQL(
                        """
                        INSERT INTO students
                        (name, course, yearLevel)
                        VALUES
                        ('Juan Dela Cruz', 'BSIT', 1),
                        ('Maria Santos', 'BSCS', 2),
                        ('Pedro Reyes', 'BSIT', 3),
                        ('Ana Garcia', 'BSCS', 4),
                        ('Mark Bautista', 'BSIT', 5)
                        """.trimIndent()
                    )
                }
            }

        fun getInstance(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                    .addCallback(databaseCallback)
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
        }
    }
}
