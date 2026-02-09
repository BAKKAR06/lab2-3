package com.example.lab2_3;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvInfo;
    private EditText etInput;
    private Button bControl;

    private int guess;             // Случайное число
    private boolean gameFinished;  // Флаг окончания игры

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация компонентов
        tvInfo = findViewById(R.id.textView1);
        etInput = findViewById(R.id.editText1);
        bControl = findViewById(R.id.button1);

        // Генерация случайного числа
        guess = (int)(Math.random() * 10);
        gameFinished = false;

        // Установка стартового текста
        tvInfo.setText(getString(R.string.try_to_guess));
        bControl.setText(getString(R.string.input_value));
    }

    // Метод, вызываемый при нажатии кнопки
    public void onClick(View v) {
        if (!gameFinished) {
            // Получаем число от пользователя
            String inputStr = etInput.getText().toString().trim();

            if (inputStr.isEmpty()) {
                tvInfo.setText(getString(R.string.hint_input));
                return;
            }

            int inp = Integer.parseInt(inputStr);

            // Сравнение с загаданным числом
            if (inp > guess) {
                tvInfo.setText(getString(R.string.ahead));
            } else if (inp < guess) {
                tvInfo.setText(getString(R.string.behind));
            } else {
                tvInfo.setText(getString(R.string.hit));
                bControl.setText(getString(R.string.play_more));
                gameFinished = true;
            }
        } else {
            // Сброс игры
            guess = (int)(Math.random() * 10);
            bControl.setText(getString(R.string.input_value));
            tvInfo.setText(getString(R.string.try_to_guess));
            gameFinished = false;
        }

        // Очистка поля ввода
        etInput.setText("");
    }
}
