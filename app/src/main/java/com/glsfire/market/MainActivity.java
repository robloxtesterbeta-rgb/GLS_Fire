package com.glsfire.market;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private double balance = 0.0;
    private int youCoolBroUses = 0;
    private boolean isVasyaBanned = false;

    private TextView balanceText;
    private EditText promoInput, adminNameInput, adminAmountInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        balanceText = findViewById(R.id.balance_text);
        promoInput = findViewById(R.id.promo_input);
        adminNameInput = findViewById(R.id.admin_name_input);
        adminAmountInput = findViewById(R.id.admin_amount_input);

        Button promoBtn = findViewById(R.id.promo_button);
        Button adminBtn = findViewById(R.id.admin_add_button);
        Button banBtn = findViewById(R.id.ban_button);

        updateBalance();

        promoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = promoInput.getText().toString().toUpperCase();
                if (code.equals("DFFF-GUI-MEE")) {
                    balance += 25.0;
                    Toast.makeText(MainActivity.this, "Успех! +25 руб.", Toast.LENGTH_SHORT).show();
                    promoInput.setText("");
                } else if (code.equals("YOU-COOL-BRO$")) {
                    if (youCoolBroUses < 10) {
                        balance += 500.0;
                        youCoolBroUses++;
                        Toast.makeText(MainActivity.this, "Успех! +500 руб. Использовано: " + youCoolBroUses + "/10", Toast.LENGTH_SHORT).show();
                        promoInput.setText("");
                    } else {
                        Toast.makeText(MainActivity.this, "Ошибка: Лимит кода исчерпан!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Неверный код", Toast.LENGTH_SHORT).show();
                }
                updateBalance();
            }
        });

        adminBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = adminNameInput.getText().toString();
                String amountStr = adminAmountInput.getText().toString();
                if (!name.isEmpty() && !amountStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Вы начислили " + amountStr + " руб. другу " + name, Toast.LENGTH_LONG).show();
                    adminNameInput.setText("");
                    adminAmountInput.setText("");
                } else {
                    Toast.makeText(MainActivity.this, "Введите имя и сумму", Toast.LENGTH_SHORT).show();
                }
            }
        });

        banBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isVasyaBanned = !isVasyaBanned;
                if (isVasyaBanned) {
                    banBtn.setText("Разбанить Васю");
                    banBtn.setBackgroundColor(0xFF00FF00);
                    Toast.makeText(MainActivity.this, "Вася забанен!", Toast.LENGTH_SHORT).show();
                } else {
                    banBtn.setText("Забанить Васю");
                    banBtn.setBackgroundColor(0xFFFF0000);
                }
            }
        });
    }

    private void updateBalance() {
        balanceText.setText("Баланс: " + balance + " руб.");
    }
}
