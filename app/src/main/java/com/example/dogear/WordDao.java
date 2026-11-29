package com.example.dogear;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;
@Dao
public interface WordDao {
    @Query("SELECT * FROM Word")
    public List<Word> getAll();

    @Insert
    public void insertWord(Word w);
}
