package com.example.smartclassroompollingapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class ResultActivity extends AppCompatActivity {

    LinearLayout layout;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        layout = findViewById(R.id.resultLayout);
        dbHelper = new DBHelper(this);

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM options", null);

        int totalVotes = 0;
        if (cursor.moveToFirst()) {
            do {
                totalVotes += cursor.getInt(3);
            } while (cursor.moveToNext());
        }

        if (cursor.moveToFirst()) {
            do {
                String option = cursor.getString(2);
                int votes = cursor.getInt(3);

                TextView tv = new TextView(this);
                tv.setText(option + " - " + votes + " votes");
                tv.setTextColor(ContextCompat.getColor(this, R.color.colorOnBackground));
                tv.setTextSize(16);
                tv.setPadding(0, 10, 0, 10);

                ProgressBar pb = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
                int percent = totalVotes == 0 ? 0 : (votes * 100 / totalVotes);
                pb.setProgress(percent);
                pb.setProgressTintList(ContextCompat.getColorStateList(this, R.color.colorPrimary));

                layout.addView(tv);
                layout.addView(pb);

            } while (cursor.moveToNext());
        }

        cursor.close();
    }
}