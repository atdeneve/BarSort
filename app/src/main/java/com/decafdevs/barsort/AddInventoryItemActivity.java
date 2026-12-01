package com.decafdevs.barsort;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityAddInventoryItemBinding;
import com.decafdevs.barsort.util.ActivityUtil;

public class AddInventoryItemActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
        R.id.save_menu_item,
        R.id.clear_menu_item,
    };

    private ActivityAddInventoryItemBinding binding;

     /* ==============================
        ANDROID LIFE CYCLE FUNCTIONS
       ============================== */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddInventoryItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set up the toolbar
        setSupportActionBar(binding.addToolbar);
        ActivityUtil.enableToolbarBackButton(this);
        invalidateOptionsMenu();

        // Fix views being covered up by Android native UI elements
        ActivityUtil.fixNestedScrollViewInsets(binding.addNestedScrollView);
    }

    /* ================
        MENU FUNCTIONS
       ================ */

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_activity_main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        ActivityUtil.resetMenuItems(menu, menuItemIds);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        // Need to change the theme of popups
        // Possibly add a way to check for changes - if none detected, popups won't show
        if (menuItem.getItemId() == android.R.id.home) {
            // Add the same functionality if the native toolbar back is pressed?
            //ActivityUtil.showExitFormPopup("Exit add item", this, this);
            return true;
        } else if (menuItem.getItemId() == R.id.save_menu_item) {
            saveInventoryItem();
            this.finish();
            return true;
        } else if (menuItem.getItemId() == R.id.clear_menu_item) {
            //ActivityUtil.showClearFormPopup(this, this);
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    // Can use the equivalents in ActivityUtil when implemented

    private void saveInventoryItem() {

    }

    private void clearForm() {

    }
}