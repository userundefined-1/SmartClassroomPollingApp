package com.example.smartclassroompollingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCreate, btnVote, btnResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCreate = findViewById(R.id.btnCreate);
        btnVote = findViewById(R.id.btnVote);
        btnResult = findViewById(R.id.btnResult);

        btnCreate.setOnClickListener(v -> startActivity(new Intent(this, CreatePollActivity.class)));
        btnVote.setOnClickListener(v -> startActivity(new Intent(this, VoteActivity.class)));
        btnResult.setOnClickListener(v -> startActivity(new Intent(this, ResultActivity.class)));
    }
}