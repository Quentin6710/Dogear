package com.example.dogear;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(entities = {Word.class}, version = 1, exportSchema = false)
abstract class AppDataBase extends RoomDatabase {
    abstract WordDao wordDao();
}
