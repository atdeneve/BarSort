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
import com.decafdevs.barsort.util.ActivityUtil;

public class DistributorViewActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
        R.id.search_menu_item,
        R.id.add_menu_item,
        R.id.main_menu_item,
        R.id.location_view_menu_item
    };

    private ActivityDistributorViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_distributor_view);

        // Set the toolbar and tell Android to run the local onPrepareOptionsMenu
        setSupportActionBar(binding.distributorToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Enable back button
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
        // Note: View binding doesn't apply to the menu
        getMenuInflater().inflate(R.menu.menu_activity_main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        // Hide all menu items
        for (int i = 0; i < menu.size(); i++)
            if (menu.getItem(i) != null)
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
        } else if (item.getItemId() == R.id.add_menu_item)
            ActivityUtil.openActivity(this, AddInventoryItemActivity.class);
        else if (item.getItemId() == R.id.main_menu_item)
            ActivityUtil.openActivity(this, MainActivity.class);
        else if (item.getItemId() == R.id.location_view_menu_item)
            ActivityUtil.openActivity(this, LocationViewActivity.class);

        return super.onOptionsItemSelected(item);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {

    }
}