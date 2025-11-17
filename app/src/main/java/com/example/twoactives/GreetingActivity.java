package com.example.twoactives;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class GreetingActivity extends AppCompatActivity {

    private TextView txtGreeting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_greeting);

        txtGreeting = findViewById(R.id.txtGreeting);

        // Получение данных из Intent
        String name = getIntent().getStringExtra("NAME");
        int age = getIntent().getIntExtra("AGE", 0);

        // Формирование текста поздравления
        String greeting = "С днём рождения, " + name + "!\nВам " + age + " лет!";
        txtGreeting.setText(greeting);
    }
}
