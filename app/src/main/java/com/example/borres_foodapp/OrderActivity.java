package com.example.borres_foodapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        String foodName = getIntent().getStringExtra("foodName");
        double price = getIntent().getDoubleExtra("foodPrice", 0);
        Log.d("OrderActivity", "Received: " + foodName + " at " + price);

        // display the selected food/drink's details on the top card part
        ((TextView) findViewById(R.id.nameOrder)).setText(foodName);
        ((TextView) findViewById(R.id.priceOrder)).setText(String.format("₱%.2f / item", price));

        // connects all the input fields to their IDs in the design view
        ImageView picture = findViewById(R.id.pictureOrder);
        picture.setImageResource(getIntent().getIntExtra("foodImage", 0));
        EditText edtName = findViewById(R.id.nameCustomer);
        EditText edtQty = findViewById(R.id.quantityOrder);
        EditText edtAddress = findViewById(R.id.delAddress);
        TextView txtTotal = findViewById(R.id.totalValue);

        // makes sure that a number is inputted in the quantity part (not a letter)

        findViewById(R.id.calculateTotal).setOnClickListener(v -> {
            String qtyText = edtQty.getText().toString().trim();
            if (qtyText.isEmpty() || Integer.parseInt(qtyText) <= 0) {
                edtQty.setError("Enter a quantity");
                return;
            }
            double total = price * Integer.parseInt(qtyText);
            txtTotal.setText(String.format("₱%.2f", total));
        });

        // gets all the input from users and also initiates the toast to create an error message
        // when a field is empty. it should all be NOT null
        findViewById(R.id.orderPlace).setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String qtyText = edtQty.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();

            if (name.isEmpty() || qtyText.isEmpty() || address.isEmpty()
                    || Integer.parseInt(qtyText) <= 0) {
                Toast.makeText(this, "Kindly fill out all fields first.", Toast.LENGTH_SHORT).show();
                return;
            }

            // compile all the details into an explicit intent (another file) and opens
            // the activity receipt screen
            int qty = Integer.parseInt(qtyText);
            Intent intent = new Intent(this, OrderReceiptActivity.class);
            intent.putExtra("customerName", name);
            intent.putExtra("foodName", foodName);
            intent.putExtra("quantity", qty);
            intent.putExtra("address", address);
            intent.putExtra("total", price * qty);
            intent.putExtra("foodPrice", price);
            intent.putExtra("foodImage", getIntent().getIntExtra("foodImage", 0));
            startActivity(intent);
        });
    }
}