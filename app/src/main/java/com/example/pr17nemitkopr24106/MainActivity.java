package com.example.pr17nemitkopr24106;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText et1, et2, et3, et4;
    Button btnAdd, btnRead;
    SQLiteOpenHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1); et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3); et4 = findViewById(R.id.et4);
        btnAdd = findViewById(R.id.btnAdd);
        btnRead = findViewById(R.id.btnRead);


        dbHelper = new SQLiteOpenHelper(this, "myDB", null, 1) {
            @Override
            public void onCreate(SQLiteDatabase db) {
                db.execSQL("create table users (id integer primary key autoincrement, t1 text, t2 text, n1 integer, n2 integer);");
            }
            @Override
            public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}
        };

        // Тут кнопка добавить
        btnAdd.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put("t1", et1.getText().toString());
            cv.put("t2", et2.getText().toString());
            cv.put("n1", Integer.parseInt(et3.getText().toString()));
            cv.put("n2", Integer.parseInt(et4.getText().toString()));

            db.insert("users", null, cv);
            Log.d("myLogs", "Данные сохранены!");
        });

        // Кнопка для лога
        btnRead.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor c = db.query("users", null, null, null, null, null, null);
            if (c.moveToFirst()) {
                do {
                    Log.d("myLogs", "ID: " + c.getInt(0) + " | " + c.getString(1) + " | " + c.getString(2) + " | " + c.getInt(3) + " | " + c.getInt(4));
                } while (c.moveToNext());
            }
            c.close();
        });
    }
}