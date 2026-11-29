package com.example.dogear;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Usage
        AppDataBase db = Room.databaseBuilder(getApplicationContext(), AppDataBase.class, "dbDogear").build();
        WordDao wordDao = db.wordDao();
        TextView t = findViewById(R.id.test);

        ExecutorService e = Executors.newSingleThreadExecutor();
        e.execute(() ->{
            Word w1 = new Word("test1");
            Word w2 = new Word("test2");
            Word w3 = new Word("test3");
            wordDao.insertWord(w1);
            wordDao.insertWord(w2);
            wordDao.insertWord(w3);
            List<Word> Words = wordDao.getAll();

            StringBuilder s = new StringBuilder();
            for(Word w : Words){
                s.append(w.getWord());
            }
            runOnUiThread(()-> t.setText(s.toString()));

        });



    }
}