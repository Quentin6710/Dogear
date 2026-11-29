package com.example.dogear;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "word")
public class Word {
    @PrimaryKey(autoGenerate = true) int id;
    @ColumnInfo(name="word") String word;
    @ColumnInfo(name="definition") String defintion;
    @ColumnInfo(name="sentence") String sentence;
    @ColumnInfo(name="date_added") long  dateAdded;
    @ColumnInfo(name="next_test") long  nextTest;
    @ColumnInfo(name="last_tested") long  lastTested;
    @ColumnInfo(name="test_count") int testCount;
    @ColumnInfo(name="interval_days") int  intervalDays;
    @ColumnInfo(name="case_factor") double caseFactor;
    @ColumnInfo(name="learning_step") int learningStep;

    Word(String word){
        this.word = word;
    }
    String getWord(){
        return this.word;
    }
}
