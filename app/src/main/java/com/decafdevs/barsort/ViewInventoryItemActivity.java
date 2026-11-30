package com.decafdevs.barsort;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityViewInventoryItemBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;

public class ViewInventoryItemActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
            R.id.edit_menu_item,
            R.id.delete_menu_item,
    };

    private ActivityViewInventoryItemBinding binding;
    private int itemId;
    private InventoryItem inventoryItem;
    private InventoryItemDatabase inventoryItemDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityViewInventoryItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set the toolbar, enable back button, and call onPrepareOptionsMenu
        setSupportActionBar(binding.viewItemToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Enable back button
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
        invalidateOptionsMenu();

        // Receive the itemId and load the corresponding item
        itemId = getIntent().getExtras().getInt("itemId", 1);
        inventoryItem = inventoryItemDatabase.inventoryItemDao().getItemByID(itemId);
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
    public boolean onPrepareOptionsMenu (Menu menu) {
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
        // Need to change the theme of popups
        // Possibly add a way to check for changes - if none detected, popups won't show
        if (menuItem.getItemId() == android.R.id.home) {
            finish();   // No need for popup dialogue here
            return true;
        }

        else if (menuItem.getItemId() == R.id.edit_menu_item) {
            // open edit item activity
            return true;
        }

        else if (menuItem.getItemId() == R.id.delete_menu_item) {
            // show a popup to confirm deletion
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadData() {

    }

    private void showDeleteItemPopup(Context context) {

    }

    private void deleteInventoryItem() {

    }
}