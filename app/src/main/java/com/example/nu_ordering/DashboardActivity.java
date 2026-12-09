
package com.example.nu_ordering;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome, txtSummary;
    RadioGroup radioGroupFood;
    Button btnViewOrder, btnShare;

    String selectedFood = "";
    String username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtSummary = findViewById(R.id.txtSummary);
        radioGroupFood = findViewById(R.id.radioGroupFood);
        btnViewOrder = findViewById(R.id.btnViewOrder);
        btnShare = findViewById(R.id.btnShare);

        username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText(getString(
                R.string.welcome_user, username));

        btnViewOrder.setOnClickListener(v -> {

            int selectedId =
                    radioGroupFood.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this,
                        R.string.select_food_error,
                        Toast.LENGTH_SHORT).show();
                return;
            }

            selectedFood = getSelectedFood(selectedId);
            int price = getPrice(selectedFood);

            txtSummary.setText(getString(
                    R.string.order_summary,
                    selectedFood,
                    price,
                    username
            ));
        });

        btnShare.setOnClickListener(v -> {

            int selectedId =
                    radioGroupFood.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this,
                        R.string.select_food_error,
                        Toast.LENGTH_SHORT).show();
                return;
            }

            selectedFood = getSelectedFood(selectedId);
            int price = getPrice(selectedFood);

            String orderDetails = getString(
                    R.string.share_order,
                    username,
                    selectedFood,
                    price
            );

            Intent shareIntent =
                    new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT, orderDetails);

            startActivity(Intent.createChooser(
                    shareIntent,
                    getString(R.string.share_order_title)
            ));
        });
    }

    private String getSelectedFood(int selectedId) {

        if (selectedId == R.id.rbBurger) {
            return "Burger";
        } else if (selectedId == R.id.rbFries) {
            return "Fries";
        } else if (selectedId == R.id.rbIcedTea) {
            return "Iced Tea";
        }

        return "";
    }

    private int getPrice(String food) {

        switch (food) {
            case "Burger":
                return 65;

            case "Fries":
                return 45;

            case "Iced Tea":
                return 35;

            default:
                return 0;
        }
    }
}
