
package com.delosreyes.act3_appdev;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        EditText edtEmail =
                findViewById(R.id.editTextTextEmailAddress);

        EditText edtPassword =
                findViewById(R.id.editTextTextPassword2);

        Button btnLogin = findViewById(R.id.button);

        TextView textviewGoToRegister =
                findViewById(R.id.textviewGoToRegister);

        // LOGIN BUTTON
        btnLogin.setOnClickListener(v -> {

            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString();

            SharedPreferences preferences =
                    getSharedPreferences("UserAccount", MODE_PRIVATE);

            String savedEmail = preferences.getString("email", "");
            String savedPassword = preferences.getString("password", "");

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Please enter email and password",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (email.equalsIgnoreCase(savedEmail)
                    && password.equals(savedPassword)
                    && !savedEmail.isEmpty()) {

                Toast.makeText(this,
                        "Login successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        MainActivity.this, HomeActivity.class);

                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this,
                        "Invalid email or password",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // GO TO REGISTER
        textviewGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
