
package com.example.nu_ordering_system;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private ArrayList<String> orderNames = new ArrayList<>();
    private ArrayList<Integer> orderPrices = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.textView8);

        Button btnViewOrder = findViewById(R.id.button3);
        Button btnMilkshake = findViewById(R.id.button4);
        Button btnDonut = findViewById(R.id.button5);
        Button btnIceCream = findViewById(R.id.button6);
        Button btnCake = findViewById(R.id.button7);

        // Get username from MainActivity
        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        // Declare customerName here
        final String customerName = username;

        txtWelcome.setText("Welcome, " + customerName + "!");

        // Sweet selection buttons
        btnMilkshake.setOnClickListener(v ->
                toggleItem(btnMilkshake, "Milkshake", 60));

        btnDonut.setOnClickListener(v ->
                toggleItem(btnDonut, "Donut", 30));

        btnIceCream.setOnClickListener(v ->
                toggleItem(btnIceCream, "Ice Cream", 40));

        btnCake.setOnClickListener(v ->
                toggleItem(btnCake, "Cake", 120));

        // View Order button
        btnViewOrder.setOnClickListener(v -> {

            if (orderNames.isEmpty()) {

                Toast.makeText(this,
                        "Please select at least one sweet!",
                        Toast.LENGTH_SHORT).show();

            } else {

                Intent intent = new Intent(
                        DashboardActivity.this,
                        OrderSummaryActivity.class);

                intent.putExtra("username", customerName);

                intent.putStringArrayListExtra(
                        "orderNames", orderNames);

                intent.putIntegerArrayListExtra(
                        "orderPrices", orderPrices);

                startActivity(intent);
            }
        });
    }

    private void toggleItem(Button button, String itemName, int price) {

        int index = orderNames.indexOf(itemName);

        if (index == -1) {

            orderNames.add(itemName);
            orderPrices.add(price);

            button.setText(itemName + " - Added");

            Toast.makeText(this,
                    itemName + " added!",
                    Toast.LENGTH_SHORT).show();

        } else {

            orderNames.remove(index);
            orderPrices.remove(index);

            button.setText(itemName);

            Toast.makeText(this,
                    itemName + " removed!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
 