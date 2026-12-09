package com.example.nu_ordering;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText edtFullName, edtRegUsername, edtRegPassword, edtConfirmPassword;
    Button btnCreateAccount, btnBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtFullName = findViewById(R.id.edtFullName);
        edtRegUsername = findViewById(R.id.edtRegUsername);
        edtRegPassword = findViewById(R.id.edtRegPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);

        btnCreateAccount.setOnClickListener(v -> {

            String fullName = edtFullName.getText().toString().trim();
            String username = edtRegUsername.getText().toString().trim();
            String password = edtRegPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            if (fullName.isEmpty() || username.isEmpty()
                    || password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(this,
                        "Please fill in all fields!",
                        Toast.LENGTH_SHORT).show();

            } else if (password.length() < 5) {

                Toast.makeText(this,
                        "Password must contain at least 5 characters.",
                        Toast.LENGTH_SHORT).show();

            } else if (!password.equals(confirmPassword)) {

                Toast.makeText(this,
                        "Passwords do not match!",
                        Toast.LENGTH_SHORT).show();

            } else {

                SharedPreferences preferences =
                        getSharedPreferences("NU_ORDERING_ACCOUNTS", MODE_PRIVATE);

                String existingAccount =
                        preferences.getString("password_" + username, null);

                if (existingAccount != null) {

                    Toast.makeText(this,
                            "Username already exists!",
                            Toast.LENGTH_SHORT).show();

                } else {

                    preferences.edit()
                            .putString("name_" + username, fullName)
                            .putString("password_" + username, password)
                            .apply();

                    Toast.makeText(this,
                            "Registration successful!",
                            Toast.LENGTH_LONG).show();

                    finish();
                }
            }
        });

        btnBackToLogin.setOnClickListener(v -> finish());
    }
}