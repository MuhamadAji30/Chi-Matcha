package com.example.chimatcha;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class ProductDetailActivity extends Activity {
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_DESCRIPTION = "extra_description";
    public static final String EXTRA_PRICE = "extra_price";
    public static final String EXTRA_IMAGE = "extra_image";

    private int quantity = 1;
    private int unitPrice = 45000;
    private TextView quantityText;
    private TextView orderButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenChrome.apply(this);
        setContentView(R.layout.activity_product_detail);

        TextView title = findViewById(R.id.productTitle);
        TextView price = findViewById(R.id.productPrice);
        TextView description = findViewById(R.id.productDescription);
        ImageView image = findViewById(R.id.productImage);
        quantityText = findViewById(R.id.quantityText);
        orderButton = findViewById(R.id.orderButton);

        String productTitle = getIntent().getStringExtra(EXTRA_TITLE);
        String productDescription = getIntent().getStringExtra(EXTRA_DESCRIPTION);
        unitPrice = getIntent().getIntExtra(EXTRA_PRICE, 45000);
        int imageRes = getIntent().getIntExtra(EXTRA_IMAGE, R.drawable.product_latte);

        if (productTitle == null) {
            productTitle = "Classic Matcha Latte";
        }
        if (productDescription == null) {
            productDescription = "Rich and creamy traditional matcha. Sourced from Uji, Kyoto. Meticulously whisked to a smooth, frothy perfection, offering a balanced, earthy flavor profile with a subtle natural sweetness.";
        }

        title.setText(formatTitle(productTitle));
        price.setText(formatPrice(unitPrice));
        description.setText(productDescription);
        image.setImageResource(imageRes);

        setupSpinner(R.id.spinnerIce, R.array.ice_levels);
        setupSpinner(R.id.spinnerSweet, R.array.sweet_levels);

        ImageButton minus = findViewById(R.id.buttonMinus);
        ImageButton plus = findViewById(R.id.buttonPlus);

        minus.setOnClickListener(view -> {
            if (quantity > 1) {
                quantity--;
                updateOrder();
            }
        });

        plus.setOnClickListener(view -> {
            quantity++;
            updateOrder();
        });

        orderButton.setOnClickListener(view ->
                Toast.makeText(this, "Pesanan ditambahkan.", Toast.LENGTH_SHORT).show());

        updateOrder();
    }

    private void setupSpinner(int spinnerId, int arrayId) {
        Spinner spinner = findViewById(spinnerId);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                arrayId,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(2);
    }

    private String formatTitle(String title) {
        if ("Classic Matcha Latte".equals(title)) {
            return "Classic Matcha\nLatte";
        }
        return title;
    }

    private void updateOrder() {
        quantityText.setText(String.valueOf(quantity));
        orderButton.setText(String.format(Locale.US, "Order Now   %s", formatPrice(unitPrice * quantity)));
    }

    private String formatPrice(int price) {
        return String.format(Locale.US, "Rp. %,d", price);
    }
}
