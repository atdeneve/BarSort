package com.decafdevs.barsort.util;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;

import com.decafdevs.barsort.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* ==========================
    ACTIVITY UTILITIES CLASS
   ==========================
   - Converts code repeated across Activities into generalized functions
   - Reduces redundancy and improves readability */

public class ActivityUtil {

    /* =========================
        OPEN ACTIVITY FUNCTIONS
       ========================= */

    // Simply opens an activity
    public static void openActivity(Context context, Class<?> cls) {
        Intent intent = new Intent(context, cls);
        context.startActivity(intent);
    }

    // Opens an activity when extra information is needed
    public static void openActivity(Context context, Class<?> cls,
                                    String name, int extra) {
        Intent intent = new Intent(context, cls);
        intent.putExtra(name, extra);
        context.startActivity(intent);
    }

    /* ================
        MENU FUNCTIONS
       ================ */

    // Enables the "back" button on the toolbar and sets a custom icon to match the theme
    public static void enableToolbarBackButton(AppCompatActivity activity) {
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        activity.getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
    }

    // This method called in each locally overriden onPrepareOptionsMenu
    public static void resetMenuItems(Menu menu, int[] menuItemIds) {
        // Disable all menu items
        for (int i = 0; i < menu.size(); i++)
            menu.getItem(i).setVisible(false);

        // Enable only the ones we want
        for (int menuItemId : menuItemIds)
            if (menu.findItem(menuItemId) != null)
                menu.findItem(menuItemId).setVisible(true);
    }

    /* ==========================
        USER INTERFACE FUNCTIONS
       ========================== */

    // Fixes UI elements at the bottom of the screen being covered by the navigation bar & keyboard
    public static void fixNestedScrollViewInsets(NestedScrollView scrollView) {
        ViewCompat.setOnApplyWindowInsetsListener(scrollView,
                (view, windowInsets) -> {
                    Insets insets = windowInsets.getInsets(
                            // Determine & use the bigger of the two
                            WindowInsetsCompat.Type.systemBars() |  // For the navigation bar
                            WindowInsetsCompat.Type.ime());         // For the keyboard

                    // Keep top padding the same and adjust the bottom
                    view.setPadding(insets.left, view.getPaddingTop(), insets.right, insets.bottom);
                    return windowInsets;
                });
    }
}
