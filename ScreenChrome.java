package com.example.chimatcha;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;

public final class ScreenChrome {
    private ScreenChrome() {
    }

    public static void apply(Activity activity) {
        Window window = activity.getWindow();
        window.setStatusBarColor(activity.getColor(R.color.chalk));
        window.setNavigationBarColor(activity.getColor(R.color.chalk));

        int flags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        }
        window.getDecorView().setSystemUiVisibility(flags);
    }
}
