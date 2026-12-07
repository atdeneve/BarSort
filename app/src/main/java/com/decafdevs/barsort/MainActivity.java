package com.decafdevs.barsort;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.decafdevs.barsort.databinding.ActivityMainBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;
import com.decafdevs.barsort.inventory.InventoryItemAdapter;
import com.decafdevs.barsort.util.ActivityUtil;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int[] MENU_ITEM_IDS = {
            R.id.search_menu_item,
            R.id.add_menu_item,
            // Re-enable the following when the respective activities are implemented
            //R.id.location_view_menu_item,
            //R.id.distributor_view_menu_item
    };

    private ActivityMainBinding binding;
    private List<InventoryItem> inventoryItemList;
    private InventoryItemAdapter adapter;
    private InventoryItemDatabase database;

    /**
     ==================================
        ANDROID LIFE CYCLE FUNCTIONS
     ==================================
     */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Use view binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set up the toolbar, tell Android to call the local onPrepareOptionsMenu, & fix the UI
        setSupportActionBar(binding.mainToolbar);
        invalidateOptionsMenu();
        ActivityUtil.fixViewInsets(binding.mainContent.recyclerView);

        // Initialize item-related variables
        inventoryItemList = new ArrayList<>();
        adapter = new InventoryItemAdapter(this, inventoryItemList,
                binding.mainToolbarSwitch.parDaySwitch.isChecked());
        database = InventoryItemDatabase.getInstance(getApplicationContext());

        // Create a layout manager and use it to set up the recycler view
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        binding.mainContent.recyclerView.setLayoutManager(layoutManager);
        binding.mainContent.recyclerView.addItemDecoration
                (new DividerItemDecoration(this, LinearLayoutManager.VERTICAL));
        binding.mainContent.recyclerView.setAdapter(adapter);

        // Set up the par day switch on the toolbar
        ActivityUtil.setUpParDaySwitch(binding.mainToolbarSwitch, adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.updateInventoryItemList(database.inventoryItemDao().getAllItems());
        loadData();
    }

    /**
     ====================
        MENU FUNCTIONS
     ====================
     */

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Note: View binding doesn't apply to the menu
        getMenuInflater().inflate(R.menu.menu_activity_main, menu);

        // Set up the search menu function
        MenuItem searchItem = menu.findItem(R.id.search_menu_item);
        SearchView searchView = (SearchView)searchItem.getActionView();

        if (searchView != null) {
            searchView.setQueryHint(getString(R.string.search_hint));
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    adapter.filterInventoryItems(query);
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    adapter.filterInventoryItems(newText);
                    return true;
                }
            });
        }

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
        }
        else if (menuItem.getItemId() == R.id.add_menu_item) {
            ActivityUtil.openActivity(this, EditInventoryItemActivity.class);
            return true;
        }
        else if (menuItem.getItemId() == R.id.distributor_view_menu_item) {
            ActivityUtil.openActivity(this, DistributorViewActivity.class);
            return true;
        }
        else if (menuItem.getItemId() == R.id.location_view_menu_item) {
            ActivityUtil.openActivity(this, LocationViewActivity.class);
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /**
     ======================
        HELPER FUNCTIONS
     ======================
     */

    private void loadData() {
        inventoryItemList.clear();

        List<InventoryItem> newList = database.inventoryItemDao().getAllItems();
        inventoryItemList.addAll(newList);
        adapter.updateInventoryItemList(newList);
        adapter.notifyDataSetChanged();
    }
}