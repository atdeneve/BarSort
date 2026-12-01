package com.decafdevs.barsort;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityLocationViewBinding;
import com.decafdevs.barsort.util.ActivityUtil;

import java.util.ArrayList;

public class LocationViewActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
        R.id.search_menu_item,
        R.id.add_menu_item,
        R.id.main_menu_item,
        R.id.distributor_view_menu_item
    };

    private ActivityLocationViewBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityLocationViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set the toolbar, enable back button, and call onPrepareOptionsMenu
        setSupportActionBar(binding.locationToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
        invalidateOptionsMenu();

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
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        else if (menuItem.getItemId() == R.id.search_menu_item) {
            // To be determined
            return true;
        } else if (menuItem.getItemId() == R.id.add_menu_item) {
            ActivityUtil.openActivity(this, AddInventoryItemActivity.class);
            return true;
        }
        else if (menuItem.getItemId() == R.id.main_menu_item) {
            ActivityUtil.openActivity(this, MainActivity.class);
            return true;
        }
        else if (menuItem.getItemId() == R.id.distributor_view_menu_item) {
            ActivityUtil.openActivity(this, DistributorViewActivity.class);
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {

    }
}