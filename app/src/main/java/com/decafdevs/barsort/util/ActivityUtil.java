package com.decafdevs.barsort.util;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.widget.CompoundButton;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.decafdevs.barsort.R;
import com.decafdevs.barsort.databinding.ParDaySwitchBinding;
import com.decafdevs.barsort.inventory.InventoryItemAdapter;

/**
 ==============================
    ACTIVITY UTILITIES CLASS
 ==============================
 - Converts code repeated across Activities into generalized functions
 - Reduces redundancy and improves readability
 - Some functions only used in one activity are moved here to remove bloat
 */

public class ActivityUtil {
    public final static String ITEM_ID_EXTRA_NAME = "itemId";

    /**
     =============================
        OPEN ACTIVITY FUNCTIONS
     =============================
     */

    // Simply opens an activity
    public static void openActivity(Context context, Class<?> cls) {
        Intent intent = new Intent(context, cls);
        context.startActivity(intent);
    }

    // Opens an activity when extra information is needed
    public static void openActivity(Context context, Class<?> cls, String name, int extra) {
        Intent intent = new Intent(context, cls);
        intent.putExtra(name, extra);
        context.startActivity(intent);
    }

    /**
     ====================
        MENU FUNCTIONS
     ====================
    */

    // Enables the "back" button on the toolbar and sets a custom icon to match the theme
    public static void enableToolbarBackButton(AppCompatActivity activity) {
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        activity.getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
    }

    // This method called in each locally overridden onPrepareOptionsMenu
    public static void resetMenuItems(Menu menu, int[] menuItemIds) {
        // Disable all menu items
        for (int i = 0; i < menu.size(); i++)
            menu.getItem(i).setVisible(false);

        // Enable only the ones we want
        for (int menuItemId : menuItemIds)
            if (menu.findItem(menuItemId) != null)
                menu.findItem(menuItemId).setVisible(true);
    }

    /**
     ==============================
        USER INTERFACE FUNCTIONS
     ==============================
     */

    public static void setUpParDaySwitch(ParDaySwitchBinding switchBinding,
                                         InventoryItemAdapter adapter) {
        switchBinding.parDaySwitch.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // When the switch is checked, the adapter will use par Wednesday mode
                // Par Sunday mode will be used otherwise
                adapter.setUseWednesdayPar(isChecked);
            }
        });
    }

    // Fixes UI elements at the bottom of the screen being covered by the navigation bar & keyboard
    // Intended for use with NestedScrollView and RecyclerView objects
    public static void fixViewInsets(View view) {
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsets) {
                Insets insets = windowInsets.getInsets(
                        // Determine & use the bigger of the two
                        WindowInsetsCompat.Type.systemBars() |  // For the navigation bar
                                WindowInsetsCompat.Type.ime());         // For the keyboard

                // Keep top padding the same and adjust the bottom
                view.setPadding(insets.left, view.getPaddingTop(), insets.right, insets.bottom);
                return windowInsets;
            }
        });
    }
}
