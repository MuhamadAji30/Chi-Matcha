package com.example.chimatcha;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MenuActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenChrome.apply(this);
        setContentView(R.layout.activity_menu);
        DrawerHelper.setup(this, DrawerHelper.SCREEN_MENU);

        bindProduct(R.id.cardLatte, R.id.buttonLatte,
                "Classic Matcha Latte",
                "Rich and creamy traditional matcha. Sourced from Uji, Kyoto. Meticulously whisked to a smooth, frothy perfection, offering a balanced, earthy flavor profile with a subtle natural sweetness.",
                45000,
                R.drawable.product_latte);

        bindProduct(R.id.cardStrawberry, R.id.buttonStrawberry,
                "Strawberry Iced Matcha",
                "Fresh strawberry puree layered with creamy milk and ceremonial matcha foam. A bright, soft, and refreshing drink for slow afternoons.",
                48000,
                R.drawable.product_strawberry);

        bindProduct(R.id.cardCheesecake, R.id.buttonCheesecake,
                "Matcha Cheesecake",
                "Rich, creamy cheesecake infused with robust matcha, set on a buttery graham cracker base with a clean earthy finish.",
                38000,
                R.drawable.product_cheesecake);

        bindProduct(R.id.cardAffogato, R.id.buttonAffogato,
                "Matcha Affogato",
                "A decadent dessert of premium vanilla bean ice cream drowned in a shot of thick, hot ceremonial matcha.",
                45000,
                R.drawable.product_affogato);
    }

    private void bindProduct(int cardId, int buttonId, String title, String description, int price, int imageRes) {
        View.OnClickListener listener = view -> openProduct(title, description, price, imageRes);
        findViewById(cardId).setOnClickListener(listener);
        findViewById(buttonId).setOnClickListener(listener);
    }

    private void openProduct(String title, String description, int price, int imageRes) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra(ProductDetailActivity.EXTRA_TITLE, title);
        intent.putExtra(ProductDetailActivity.EXTRA_DESCRIPTION, description);
        intent.putExtra(ProductDetailActivity.EXTRA_PRICE, price);
        intent.putExtra(ProductDetailActivity.EXTRA_IMAGE, imageRes);
        startActivity(intent);
    }
}
