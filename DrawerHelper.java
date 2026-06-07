package com.example.chimatcha;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;

public final class DrawerHelper {
    public static final int SCREEN_HOME = 0;
    public static final int SCREEN_MENU = 1;
    public static final int SCREEN_BRANCH = 2;

    private DrawerHelper() {
    }

    public static void setup(Activity activity, int selectedScreen) {
        View overlay = activity.findViewById(R.id.drawerOverlay);
        View panel = activity.findViewById(R.id.drawerPanel);
        View menuButton = activity.findViewById(R.id.buttonMenu);
        View closeButton = activity.findViewById(R.id.drawerClose);

        if (overlay == null || panel == null) {
            return;
        }

        overlay.setOnClickListener(view -> overlay.setVisibility(View.GONE));
        panel.setOnClickListener(view -> {
        });

        if (menuButton != null) {
            menuButton.setOnClickListener(view -> overlay.setVisibility(View.VISIBLE));
        }
        if (closeButton != null) {
            closeButton.setOnClickListener(view -> overlay.setVisibility(View.GONE));
        }

        bindNavigation(activity, selectedScreen, R.id.drawerHomeRow, SCREEN_HOME, HomeActivity.class);
        bindNavigation(activity, selectedScreen, R.id.drawerMenuRow, SCREEN_MENU, MenuActivity.class);
        bindNavigation(activity, selectedScreen, R.id.drawerBranchRow, SCREEN_BRANCH, BranchActivity.class);

        View logout = activity.findViewById(R.id.drawerLogoutRow);
        if (logout != null) {
            logout.setOnClickListener(view -> {
                Intent intent = new Intent(activity, RegisterActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                activity.startActivity(intent);
            });
        }

        styleSelected(activity, selectedScreen);
    }

    private static void bindNavigation(Activity activity, int selectedScreen, int rowId, int screen, Class<?> target) {
        View row = activity.findViewById(rowId);
        if (row == null) {
            return;
        }

        row.setOnClickListener(view -> {
            View overlay = activity.findViewById(R.id.drawerOverlay);
            if (selectedScreen == screen) {
                if (overlay != null) {
                    overlay.setVisibility(View.GONE);
                }
                return;
            }

            Intent intent = new Intent(activity, target);
            activity.startActivity(intent);
            activity.overridePendingTransition(0, 0);
        });
    }

    private static void styleSelected(Activity activity, int selectedScreen) {
        if (selectedScreen == SCREEN_HOME) {
            select(activity, R.id.drawerHomeRow, R.id.drawerHomeText);
        } else if (selectedScreen == SCREEN_MENU) {
            select(activity, R.id.drawerMenuRow, R.id.drawerMenuText);
        } else if (selectedScreen == SCREEN_BRANCH) {
            select(activity, R.id.drawerBranchRow, R.id.drawerBranchText);
        }
    }

    private static void select(Activity activity, int rowId, int textId) {
        View row = activity.findViewById(rowId);
        TextView text = activity.findViewById(textId);
        if (row != null) {
            row.setBackgroundResource(R.drawable.bg_drawer_selected);
        }
        if (text != null) {
            text.setTextColor(activity.getColor(R.color.matcha_dark));
            text.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        }
    }
}
