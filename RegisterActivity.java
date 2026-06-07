package com.example.chimatcha;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class RegisterActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenChrome.apply(this);
        setContentView(R.layout.activity_register);

        View register = findViewById(R.id.buttonRegister);
        TextView login = findViewById(R.id.linkLogin);
        login.setPaintFlags(login.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

        View.OnClickListener goHome = view -> {
            Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
            startActivity(intent);
        };

        register.setOnClickListener(goHome);
        login.setOnClickListener(goHome);
    }
}
