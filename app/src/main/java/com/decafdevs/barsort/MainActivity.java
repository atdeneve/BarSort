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
    private final static int[] menuItemIds = {
            R.id.search_menu_item,
            R.id.add_menu_item,
            R.id.distributor_view_menu_item,
            R.id.location_view_menu_item
    };

    private ActivityMainBinding binding;
    private List<InventoryItem> inventoryItemList;
    private InventoryAdapter inventoryAdapter;
    private InventoryItemDatabase inventoryItemDatabase;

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

        // Set the toolbar and tell Android to run the local onPrepareOptionsMenu
        setSupportActionBar(binding.mainToolbar);
        invalidateOptionsMenu();

        // Initialize item-related variables
        inventoryItemList = new ArrayList<>();
        inventoryAdapter = new InventoryAdapter(this, inventoryItemList);
        inventoryItemDatabase = InventoryItemDatabase.getInstance(getApplicationContext());

        // Create a layout manager and use it to set up the recycler view
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        binding.mainContent.recyclerView.setLayoutManager(layoutManager);
        binding.mainContent.recyclerView.addItemDecoration
                (new DividerItemDecoration(this, LinearLayoutManager.VERTICAL));
        binding.mainContent.recyclerView.setAdapter(inventoryAdapter);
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
        else if (item.getItemId() == R.id.distributor_view_menu_item)
            ActivityUtil.openActivity(this, DistributorViewActivity.class);
        else if (item.getItemId() == R.id.location_view_menu_item)
            ActivityUtil.openActivity(this, LocationViewActivity.class);

        return super.onOptionsItemSelected(item);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {
        inventoryItemList.clear();

        List<InventoryItem> reloadedItems = inventoryItemDatabase.inventoryItemDao().getAllItems();
        inventoryItemList.addAll(reloadedItems);
        inventoryAdapter.notifyDataSetChanged();
    }

    /* ==================================
        HELPER FUNCTIONS (OPEN ACTIVITY)
       ================================== */

//    private void openViewInventoryItem() {
//        Intent inventoryItemViewActivityIntent = new Intent(this,
//                InventoryItemViewActivity.class);
//        // Add extra info: which inventory item are we opening?
//        inventoryItemViewActivityIntent.putExtra("itemId", itemId);
//        startActivity(inventoryItemViewActivityIntent);
//    }

}