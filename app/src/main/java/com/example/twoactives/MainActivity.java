package com.example.twoactives;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText editName;
    private EditText editAge;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        editName = findViewById(R.id.editName);
        editAge = findViewById(R.id.editAge);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Обработка нажатия кнопки
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editName.getText().toString();
                String ageStr = editAge.getText().toString();

                // Проверка ввода
                if (name.isEmpty() || ageStr.isEmpty()) {
                    // Можно добавить Toast с предупреждением
                    return;
                }

                int age = Integer.parseInt(ageStr);

                // Передача данных на второй экран
                Intent intent = new Intent(MainActivity.this, GreetingActivity.class);
                intent.putExtra("NAME", name);
                intent.putExtra("AGE", age);
                startActivity(intent);
            }
        });
    }
}