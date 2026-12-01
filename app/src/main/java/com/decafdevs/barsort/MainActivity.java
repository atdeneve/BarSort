package com.decafdevs.barsort;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.decafdevs.barsort.databinding.ActivityMainBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;
import com.decafdevs.barsort.inventory.InventoryAdapter;
import com.decafdevs.barsort.util.ActivityUtil;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int[] MENU_ITEM_IDS = {
            R.id.search_menu_item,
            R.id.add_menu_item,
            R.id.location_view_menu_item,
            R.id.distributor_view_menu_item
    };

    private ActivityMainBinding binding;

    private List<InventoryItem> items;
    private InventoryAdapter adapter;
    private InventoryItemDatabase database;

    /* ==============================
        ANDROID LIFE CYCLE FUNCTIONS
       ============================== */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Use view binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set up the toolbar and tell Android to call the local onPrepareOptionsMenu
        setSupportActionBar(binding.mainToolbar);
        invalidateOptionsMenu();

        // Initialize item-related variables
        items = new ArrayList<>();
        adapter = new InventoryAdapter(this, items);
        database = InventoryItemDatabase.getInstance(getApplicationContext());

        // Create a layout manager and use it to set up the recycler view
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        binding.mainContent.recyclerView.setLayoutManager(layoutManager);
        binding.mainContent.recyclerView.addItemDecoration
                (new DividerItemDecoration(this, LinearLayoutManager.VERTICAL));
        binding.mainContent.recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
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
        ActivityUtil.resetMenuItems(menu, MENU_ITEM_IDS);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.search_menu_item) {
            // To be determined
            return true;
        } else if (menuItem.getItemId() == R.id.add_menu_item) {
            ActivityUtil.openActivity(this, EditInventoryItemActivity.class);
            return true;
        } else if (menuItem.getItemId() == R.id.distributor_view_menu_item) {
            ActivityUtil.openActivity(this, DistributorViewActivity.class);
            return true;
        } else if (menuItem.getItemId() == R.id.location_view_menu_item) {
            ActivityUtil.openActivity(this, LocationViewActivity.class);
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {
        items.clear();

        List<InventoryItem> reloadedItems = database.inventoryItemDao().getAllItems();
        items.addAll(reloadedItems);
        adapter.notifyDataSetChanged();
    }
}