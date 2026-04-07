package com.example.smartclassroompollingapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class VoteActivity extends AppCompatActivity {

    TextView tvQuestion;
    RadioGroup radioGroup;
    Button btnVote;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vote);

        tvQuestion = findViewById(R.id.tvQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        btnVote = findViewById(R.id.btnVote);

        dbHelper = new DBHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor pollCursor = db.rawQuery("SELECT * FROM polls LIMIT 1", null);

        if (pollCursor.moveToFirst()) {
            int pollId = pollCursor.getInt(0);
            tvQuestion.setTextColor(ContextCompat.getColor(this, R.color.colorOnBackground));
            tvQuestion.setText(pollCursor.getString(1));

            Cursor options = db.rawQuery("SELECT * FROM options WHERE poll_id=" + pollId, null);
            while (options.moveToNext()) {
                RadioButton rb = new RadioButton(this);
                rb.setTextColor(ContextCompat.getColor(this, R.color.colorOnBackground));
                rb.setText(options.getString(2));
                rb.setId(options.getInt(0));
                radioGroup.addView(rb);
            }
            options.close();
        }
        pollCursor.close();

        btnVote.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.colorPrimary));
        btnVote.setTextColor(ContextCompat.getColor(this, R.color.colorOnPrimary));

        btnVote.setOnClickListener(v -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId != -1) {
                SQLiteDatabase db1 = dbHelper.getWritableDatabase();
                db1.execSQL("UPDATE options SET votes = votes + 1 WHERE id=" + selectedId);
                Toast.makeText(this, "Vote Submitted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Select an option", Toast.LENGTH_SHORT).show();
            }
        });
    }
}