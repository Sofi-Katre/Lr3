package com.example.lr3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.os.Handler;
import android.os.Looper;

import java.util.Timer;
import java.util.TimerTask;
import java.util.HashSet;
import java.util.Set;

import android.view.Window; // Импорт для работы с окном
import android.view.WindowManager; // Импорт для работы с WindowManager

public class MainActivity extends AppCompatActivity {

    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btn4;

    private TextView studentTextView;
    private TextView exchangeTextView;
    private TextView groupTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Найдем каждую кнопку по их id
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);

        // Инициализация TextView по их id
        studentTextView = findViewById(R.id.student);
        exchangeTextView = findViewById(R.id.exchange);
        groupTextView = findViewById(R.id.group);

        // Нажатие на 1-ю кнопку (Toast на 2 секунды)
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Создаем и показываем Toast
                final Toast toast = Toast.makeText(getApplicationContext(), "1 кнопка нажата", Toast.LENGTH_LONG);
                toast.show();
                // Используем Timer для отмены Toast через 2 секунды
                Timer timer = new Timer();
                timer.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        toast.cancel();
                    }
                }, 2000); // 2000 миллисекунд = 2 секунды
            }
        });

        // Нажатие на 2-ю кнопку (Toast на 3.5 секунды)
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toast.LENGTH_LONG показывает сообщение примерно 3.5 секунды
                Toast.makeText(getApplicationContext(), "2 кнопка нажата", Toast.LENGTH_LONG).show();
            }
        });

        // Нажатие на 3-ю кнопку (Диалоговое окно)
        btn3.setOnClickListener(v -> {
            // Создаем кастомную разметку для заголовка
            LayoutInflater inflater = getLayoutInflater();
            View customTitleView = inflater.inflate(R.layout.custom_dialog_title, null);
            ImageView icon = customTitleView.findViewById(R.id.dialog_icon);
            TextView title = customTitleView.findViewById(R.id.dialog_title_text);

            // Указываем, что иконка — это test_icon.png из drawable
            icon.setImageResource(R.drawable.test_icon);
            title.setText("Кнопка 3 нажата");

            // Создание и показ диалогового окна
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setCustomTitle(customTitleView)
                    .setMessage("Сделать ли текст кнопок красным цветом?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        // При нажатии "Да" красим текст всех кнопок в красный цвет
                        btn1.setTextColor(Color.RED);
                        btn2.setTextColor(Color.RED);
                        btn3.setTextColor(Color.RED);
                        btn4.setTextColor(Color.RED);
                    })
                    .setNegativeButton("Отмена", (dialog, which) -> {
                        // При нажатии "Отмена" оставляем текст черным
                        btn1.setTextColor(Color.BLACK);
                        btn2.setTextColor(Color.BLACK);
                        btn3.setTextColor(Color.BLACK);
                        btn4.setTextColor(Color.BLACK);
                    });
            AlertDialog dialog = builder.create();
            dialog.show();
        });

        btn4.setOnClickListener(v -> {
            showMultipleChoiceDialog();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void showMultipleChoiceDialog(){
        // Задаем список персонажей
        String[] characters = {"Грин Торбинс", "Гендальф", "Леголас", "Бильбо", "Фродо", "Трандуин"};
        boolean[] checkedItems = new boolean[characters.length];
        Set<String> correctAnswers = new HashSet<>();
        correctAnswers.add("Гендальф");
        correctAnswers.add("Леголас");
        correctAnswers.add("Фродо");

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Пройдите тест\nКто состоял в братстве кольца?")
                .setMultiChoiceItems(characters, checkedItems, (dialog, which, isChecked) -> {
                    // Логика при выборе или снятии выбора с элемента
                })
                .setPositiveButton("Готово", (dialog, which) -> {
                    Set<String> userAnswers = new HashSet<>();
                    for (int i = 0; i < checkedItems.length; i++) {
                        if (checkedItems[i]) {
                            userAnswers.add(characters[i]);
                        }
                    }

                    if (userAnswers.equals(correctAnswers)) {
                        // Все правильно: выводим Toast
                        Toast.makeText(this, "Вы знаток Толкина!", Toast.LENGTH_LONG).show();
                    } else {
                        // Неправильно: скрываем все на 10 секунд
                        setAllViewsVisibility(View.GONE);
                        // Использование Handler с Looper.getMainLooper()
                        new Handler(Looper.getMainLooper()).postDelayed(() -> {
                            setAllViewsVisibility(View.VISIBLE);
                        }, 10000); // 10000 миллисекунд = 10 секунд
                    }
                })
                .setNegativeButton("Отмена", (dialog, which) -> dialog.dismiss());
        AlertDialog dialog = builder.create();

        // **Код для полноэкранного режима**
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = WindowManager.LayoutParams.MATCH_PARENT;
            layoutParams.height = WindowManager.LayoutParams.MATCH_PARENT;
            window.setAttributes(layoutParams);
        }

        dialog.show();
    }

    // Вспомогательный метод для скрытия/отображения всех кнопок и TextView
    private void setAllViewsVisibility(int visibility) {
        btn1.setVisibility(visibility);
        btn2.setVisibility(visibility);
        btn3.setVisibility(visibility);
        btn4.setVisibility(visibility);
        studentTextView.setVisibility(visibility);
        exchangeTextView.setVisibility(visibility);
        groupTextView.setVisibility(visibility);
    }
}