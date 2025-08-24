package com.example.productcard;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView productImage;
    TextView productName, productPrice;
    Button buyButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        productImage = findViewById(R.id.product_image);
        productName = findViewById(R.id.product_name);
        productPrice = findViewById(R.id.product_price);
        buyButton = findViewById(R.id.buy_button);

        // Set product details dynamically
        productName.setText("IQOO 12 pro");
        productPrice.setText("₹56,000");
        productImage.setImageResource(R.drawable.backlog);

        buyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,
                        "Added to Cart: " + productName.getText(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}