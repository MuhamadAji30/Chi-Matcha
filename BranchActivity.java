package com.example.chimatcha;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class BranchActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScreenChrome.apply(this);
        setContentView(R.layout.activity_branch);
        DrawerHelper.setup(this, DrawerHelper.SCREEN_BRANCH);

        findViewById(R.id.buttonMapGrand).setOnClickListener(view ->
                openMap("Chi Matcha Grand Indonesia, Jl. MH Thamrin No.1, Jakarta"));
        findViewById(R.id.buttonMapSenopati).setOnClickListener(view ->
                openMap("Chi Matcha Senopati, Jl. Senopati No.42, Jakarta"));
        findViewById(R.id.buttonMapPik).setOnClickListener(view ->
                openMap("Chi Matcha PIK Avenue, Jl. Pantai Indah Kapuk, Jakarta"));
    }

    private void openMap(String query) {
        Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(query));
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        try {
            startActivity(intent);
        } catch (Exception exception) {
            Toast.makeText(this, "Aplikasi peta tidak tersedia.", Toast.LENGTH_SHORT).show();
        }
    }
}
