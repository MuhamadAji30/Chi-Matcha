package com.example.chimatcha;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenChrome.apply(this);
        setContentView(R.layout.activity_home);
        DrawerHelper.setup(this, DrawerHelper.SCREEN_HOME);

        findViewById(R.id.cardMenu).setOnClickListener(view ->
                startActivity(new Intent(HomeActivity.this, MenuActivity.class)));

        findViewById(R.id.cardBranch).setOnClickListener(view ->
                startActivity(new Intent(HomeActivity.this, BranchActivity.class)));

        findViewById(R.id.cardProfile).setOnClickListener(view ->
                Toast.makeText(this, "Profile screen belum dibuat.", Toast.LENGTH_SHORT).show());
    }
}
