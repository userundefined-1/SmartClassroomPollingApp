package com.example.smartclassroompollingapp;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class CreatePollActivity extends AppCompatActivity {

    EditText etQuestion, etOption1, etOption2;
    Button btnSave;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_poll);

        etQuestion = findViewById(R.id.etQuestion);
        etOption1 = findViewById(R.id.etOption1);
        etOption2 = findViewById(R.id.etOption2);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new DBHelper(this);

        // Apply theme colors dynamically
        int colorOnBackground = ContextCompat.getColor(this, R.color.colorOnBackground);
        int colorPrimary = ContextCompat.getColor(this, R.color.colorPrimary);
        int colorOnPrimary = ContextCompat.getColor(this, R.color.colorOnPrimary);

        etQuestion.setTextColor(colorOnBackground);
        etOption1.setTextColor(colorOnBackground);
        etOption2.setTextColor(colorOnBackground);

        etQuestion.setHintTextColor(colorPrimary);
        etOption1.setHintTextColor(colorPrimary);
        etOption2.setHintTextColor(colorPrimary);

        btnSave.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.colorPrimary));
        btnSave.setTextColor(colorOnPrimary);

        btnSave.setOnClickListener(v -> {
            String question = etQuestion.getText().toString().trim();
            String opt1 = etOption1.getText().toString().trim();
            String opt2 = etOption2.getText().toString().trim();

            if (question.isEmpty() || opt1.isEmpty() || opt2.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            try {
                ContentValues pollValues = new ContentValues();
                pollValues.put("question", question);
                long pollId = db.insert("polls", null, pollValues);

                ContentValues option1 = new ContentValues();
                option1.put("poll_id", pollId);
                option1.put("option_text", opt1);
                option1.put("votes", 0);
                db.insert("options", null, option1);

                ContentValues option2 = new ContentValues();
                option2.put("poll_id", pollId);
                option2.put("option_text", opt2);
                option2.put("votes", 0);
                db.insert("options", null, option2);

                Toast.makeText(this, "Poll Saved", Toast.LENGTH_SHORT).show();
                finish();

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}