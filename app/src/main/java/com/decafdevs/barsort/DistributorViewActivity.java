package com.decafdevs.barsort;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.decafdevs.barsort.databinding.ActivityDistributorViewBinding;
import com.decafdevs.barsort.databinding.ActivityMainBinding;
import com.decafdevs.barsort.util.ActivityUtil;
import com.google.android.material.snackbar.Snackbar;

public class DistributorViewActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
        R.id.search_menu_item,
        R.id.add_menu_item,
        R.id.main_menu_item,
        R.id.location_view_menu_item
    };

    private ActivityDistributorViewBinding binding;

    /* ==============================
        ANDROID LIFE CYCLE FUNCTIONS
       ============================== */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityDistributorViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set the toolbar, enable back button, and call onPrepareOptionsMenu
        setSupportActionBar(binding.distributorToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
        invalidateOptionsMenu();

    }

    @Override
    protected void onResume() {
        loadData();
        super.onResume();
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
        // Hide all menu items
        for (int i = 0; i < menu.size(); i++)
            menu.getItem(i).setVisible(false);

        // Enable only the ones we want
        for (int menuItemId : menuItemIds)
            if (menu.findItem(menuItemId) != null)
                menu.findItem(menuItemId).setVisible(true);

        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.search_menu_item) {
            // To be determined
            return true;
        } else if (item.getItemId() == R.id.add_menu_item) {
            ActivityUtil.openActivity(this, AddInventoryItemActivity.class);
            return true;
        } else if (item.getItemId() == R.id.main_menu_item) {
            ActivityUtil.openActivity(this, MainActivity.class);
            return true;
        } else if (item.getItemId() == R.id.location_view_menu_item) {
            ActivityUtil.openActivity(this, LocationViewActivity.class);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {

    }
}