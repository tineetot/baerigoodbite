// BORRES, KRISTINE JOICE B.
// INF259

package com.example.borres_foodapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link OrderReceiptActivity#newInstance} factory method to
 * create an instance of this fragment.
 */
import androidx.appcompat.app.AppCompatActivity;

public class OrderReceiptActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_receipt);

        // get the order details sent from the orderactivity file through the use of intent
        Intent data = getIntent();
        String name = data.getStringExtra("customerName");
        String food = data.getStringExtra("foodName");
        String address = data.getStringExtra("address");
        int qty = data.getIntExtra("quantity", 0);
        double price = data.getDoubleExtra("foodPrice", 0);
        double total = data.getDoubleExtra("total", 0);

        int percent = 0;
        if (total >= 1000) percent = 10;
        else if (total >= 500) percent = 5;

        double discount = total * percent / 100;
        double finalAmount = total - discount;

        // displays the picture of the foods and the details on the 'receipt'
        ((ImageView) findViewById(R.id.finalorderPicture))
                .setImageResource(data.getIntExtra("foodImage", 0));
        setLine(R.id.finalOrderName, food);
        setLine(R.id.finalQuantity, qty + " × " + peso(price));
        setLine(R.id.finalCustomerName, name);
        setLine(R.id.finalDelAddress, address);
        setLine(R.id.originalAmount, peso(total));
        setLine(R.id.discountTag, "Discount (" + percent + "%)");
        setLine(R.id.finalDiscount, "−" + peso(discount));
        setLine(R.id.finalAmountPrice, peso(finalAmount));

        // logcat line to see and check if the order is correctly received
        Log.d("OrderReceipt", "Order received: " + name + ", " + food
                + " x" + qty + ", final " + peso(finalAmount));

        findViewById(R.id.backtoMenu).setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }

    private void setLine(int id, String text) {
        ((TextView) findViewById(id)).setText(text);
    }

    private String peso(double amount) {
        return String.format("₱%.2f", amount);
    }
}