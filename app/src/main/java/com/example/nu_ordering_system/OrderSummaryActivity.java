
package com.example.nu_ordering_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

public class OrderSummaryActivity extends AppCompatActivity {

    // IMAGE SIZE SETTINGS
    private static final int IMAGE_WIDTH = 90;
    private static final int IMAGE_HEIGHT = 80;
    private static final int IMAGE_TEXT_SPACE = 15;
    private static final int ITEM_SPACE = 15;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView txtCustomer = findViewById(R.id.txtCustomer);
        TextView txtTotal = findViewById(R.id.txtTotal);

        LinearLayout orderItemsContainer =
                findViewById(R.id.orderItemsContainer);

        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        Button btnBackDashboard = findViewById(R.id.btnBackDashboard);

        // GET CUSTOMER NAME
        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtCustomer.setText("Customer: " + username);

        // GET SELECTED SWEETS
        ArrayList<String> orderNames =
                getIntent().getStringArrayListExtra("orderNames");

        ArrayList<Integer> orderPrices =
                getIntent().getIntegerArrayListExtra("orderPrices");

        if (orderNames == null) {
            orderNames = new ArrayList<>();
        }

        if (orderPrices == null) {
            orderPrices = new ArrayList<>();
        }

        StringBuilder orderDetails = new StringBuilder();

        int total = 0;

        int itemCount = Math.min(
                orderNames.size(),
                orderPrices.size());

        // DISPLAY ONLY SELECTED SWEETS
        for (int i = 0; i < itemCount; i++) {

            String item = orderNames.get(i);
            int price = orderPrices.get(i);

            // CREATE ITEM ROW
            LinearLayout itemRow = new LinearLayout(this);

            itemRow.setOrientation(LinearLayout.HORIZONTAL);
            itemRow.setGravity(Gravity.CENTER_VERTICAL);

            LinearLayout.LayoutParams rowParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);

            rowParams.bottomMargin = dpToPx(ITEM_SPACE);

            itemRow.setLayoutParams(rowParams);

            // GET MATCHING FOOD IMAGE
            int imageResource = getFoodImage(item);

            // DISPLAY IMAGE ONLY IF SELECTED ITEM HAS AN IMAGE
            if (imageResource != 0) {

                ImageView foodImage = new ImageView(this);

                LinearLayout.LayoutParams imageParams =
                        new LinearLayout.LayoutParams(
                                dpToPx(IMAGE_WIDTH),
                                dpToPx(IMAGE_HEIGHT));

                imageParams.setMarginEnd(
                        dpToPx(IMAGE_TEXT_SPACE));

                foodImage.setLayoutParams(imageParams);

                foodImage.setImageResource(imageResource);

                foodImage.setScaleType(
                        ImageView.ScaleType.FIT_CENTER);

                foodImage.setContentDescription(item);

                itemRow.addView(foodImage);
            }

            // FOOD NAME AND PRICE
            LinearLayout detailsLayout = new LinearLayout(this);

            detailsLayout.setOrientation(LinearLayout.VERTICAL);

            TextView foodName = new TextView(this);

            foodName.setText(item);
            foodName.setTextSize(18);
            foodName.setTextColor(0xFF000000);
            foodName.setTypeface(
                    null,
                    android.graphics.Typeface.BOLD);

            TextView foodPrice = new TextView(this);

            foodPrice.setText("₱" + price);
            foodPrice.setTextSize(16);
            foodPrice.setTextColor(0xFF333333);

            detailsLayout.addView(foodName);
            detailsLayout.addView(foodPrice);

            itemRow.addView(detailsLayout);

            // ADD SELECTED ITEM TO SUMMARY
            orderItemsContainer.addView(itemRow);

            // CALCULATE TOTAL
            orderDetails.append(item)
                    .append(" - ₱")
                    .append(price)
                    .append("\n");

            total += price;
        }

        // IF NO ITEMS ARE SELECTED
        if (itemCount == 0) {

            TextView emptyMessage = new TextView(this);

            emptyMessage.setText("No items selected.");
            emptyMessage.setTextSize(16);

            orderItemsContainer.addView(emptyMessage);
        }

        // DISPLAY TOTAL
        txtTotal.setText(String.format(
                Locale.getDefault(),
                "Total: ₱%d",
                total));

        // SHARE ORDER
        final String customer = username;

        final String shareMessage =
                "NU ORDERING SYSTEM\n\n" +
                        "Customer: " + customer + "\n\n" +
                        "Order:\n" + orderDetails +
                        "\nTotal: ₱" + total;

        btnShareOrder.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(
                    Intent.EXTRA_TEXT,
                    shareMessage);

            startActivity(Intent.createChooser(
                    share,
                    "Share Order"));
        });

        // BACK TO DASHBOARD
        btnBackDashboard.setOnClickListener(v -> {
            finish();
        });
    }

    // MATCH FOOD NAME WITH EXISTING DRAWABLE IMAGE
    private int getFoodImage(String foodName) {

        switch (foodName.toLowerCase(Locale.ROOT).trim()) {

            case "ice cream":
                return R.drawable.ice_cream;

            case "cake":
                return R.drawable.cake;

            case "donut":
                return R.drawable.donut;

            case "milkshake":
                return R.drawable.milkshake;

            default:
                return 0;
        }
    }

    // CONVERT DP TO PIXELS
    private int dpToPx(int dp) {

        return (int) (dp *
                getResources().getDisplayMetrics().density);
    }
}
 