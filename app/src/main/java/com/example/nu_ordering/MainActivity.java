package com.example.nu_ordering;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.app.AlertDialog;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin, btnRegister;
    TextView txtForgotPassword, txtTogglePassword;

    boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);
        txtTogglePassword = findViewById(R.id.txtTogglePassword);

        btnLogin.setOnClickListener(v -> {

            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this,
                        "Please fill in all fields!",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            SharedPreferences preferences =
                    getSharedPreferences("NU_ORDERING_ACCOUNTS", MODE_PRIVATE);

            String savedPassword =
                    preferences.getString("password_" + username, null);

            boolean validLogin =
                    (username.equals("student") && password.equals("12345"))
                            || (savedPassword != null && savedPassword.equals(password));

            if (validLogin) {

                Toast.makeText(this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        MainActivity.this,
                        DashboardActivity.class
                );

                String fullName = preferences.getString(
                        "name_" + username, username
                );

                intent.putExtra("username", fullName);
                startActivity(intent);

            } else {

                Toast.makeText(this,
                        "Invalid username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    RegisterActivity.class
            );
            startActivity(intent);
        });

        txtTogglePassword.setOnClickListener(v -> {

            if (passwordVisible) {

                edtPassword.setTransformationMethod(
                        PasswordTransformationMethod.getInstance()
                );

                txtTogglePassword.setText("◉");
                passwordVisible = false;

            } else {

                edtPassword.setTransformationMethod(
                        HideReturnsTransformationMethod.getInstance()
                );

                txtTogglePassword.setText("⊙");
                passwordVisible = true;
            }

            edtPassword.setSelection(edtPassword.getText().length());
        });

        txtForgotPassword.setOnClickListener(v -> {

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Forgot Password?")
                    .setMessage("For the demo account, use password 12345. If you registered an account and forgot your password, please contact the system administrator.")
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .show();
        });
    }
}