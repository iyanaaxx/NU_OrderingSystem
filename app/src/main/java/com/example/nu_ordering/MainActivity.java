
package com.example.nu_ordering;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username = edtUsername.getText()
                    .toString().trim();

            String password = edtPassword.getText()
                    .toString();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(MainActivity.this,
                        "Warning: Please fill in all fields!",
                        Toast.LENGTH_SHORT).show();

            } else if (username.equals("student") &&
                    password.equals("12345")) {

                Toast.makeText(MainActivity.this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        MainActivity.this,
                        DashboardActivity.class
                );

                intent.putExtra("username", username);

                startActivity(intent);

            } else {

                Toast.makeText(MainActivity.this,
                        "Invalid username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
