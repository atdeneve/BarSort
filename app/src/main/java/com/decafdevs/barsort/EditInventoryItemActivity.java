package com.decafdevs.barsort;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityEditInventoryItemBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;
import com.decafdevs.barsort.util.ActivityUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.text.DecimalFormat;

public class EditInventoryItemActivity extends AppCompatActivity {
    private final static int ADD_ITEM_MODE_ID = -1;
    private final static int[] MENU_ITEM_IDS = {
        R.id.save_menu_item,
        R.id.clear_menu_item,
    };

    private ActivityEditInventoryItemBinding binding;

    private int itemId;
    private boolean useAddItemMode;
    private InventoryItem inventoryItem;
    private InventoryItemDatabase database;

    /* ==============================
        ANDROID LIFE CYCLE FUNCTIONS
       ============================== */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityEditInventoryItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set up the toolbar & fix the UI
        setSupportActionBar(binding.editItemToolbar);
        ActivityUtil.enableToolbarBackButton(this);
        invalidateOptionsMenu();
        ActivityUtil.fixNestedScrollViewInsets(binding.editItemNestedScrollView);

        // Ensure a popup is shown if the back button on the navigation toolbar is pressed
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showClearFormPopup();
            }
        });

        // Get the item ID and determine if we need to use add item mode
        itemId = getIntent().getIntExtra("itemId", ADD_ITEM_MODE_ID);
        useAddItemMode = (itemId == ADD_ITEM_MODE_ID);
        // Receiving the default value means no item ID was sent. Hence, we use add item mode.

        database = InventoryItemDatabase.getInstance(getApplicationContext());

        if (useAddItemMode) {
            // Change the menu title if needed
            binding.editItemToolbar.setTitle(R.string.add_item_menu_title);
            // Initialize the item to def
        } else {
            inventoryItem = database.inventoryItemDao().getItemByID(itemId);
            loadInventoryItem();
        }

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
        ActivityUtil.resetMenuItems(menu, MENU_ITEM_IDS);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == android.R.id.home) {
            showExitFormPopup();
            return true;
        } else if (menuItem.getItemId() == R.id.save_menu_item) {
            saveInventoryItem();
            this.finish();
            return true;
        } else if (menuItem.getItemId() == R.id.clear_menu_item) {
            showClearFormPopup();
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* =======================
        HELPER FUNCTIONS (UI)
       ======================= */

    // Shows a popup confirming exiting the form
    private void showExitFormPopup() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Exit item form")
                .setMessage("Are you sure you want to discard your changes?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        finish();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                })
                .show();
    }

    // Shows a popup confirming clearing the form
    private void showClearFormPopup() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Clear item form")
                .setMessage("Are you sure you want to clear the item form?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        finish();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                })
                .show();
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    private void loadInventoryItem() {
        // Need to figure out how to store and load an image

        binding.nameTextInput.setText(inventoryItem.getItemName());
        binding.categoryTextInput.setText(inventoryItem.getItemCategory());
        binding.distributorTextInput.setText(inventoryItem.getItemDistributor());
        binding.locationTextInput.setText(inventoryItem.getItemLocation());
        binding.unitTextInput.setText(inventoryItem.getItemUnit());

        // Only formats with decimal places if needed
        DecimalFormat decFormat = new DecimalFormat("#.##");
        binding.caseSizeTextInput.setText(decFormat.format(inventoryItem.getItemCaseSize()));
        binding.currentCountTextInput.setText(decFormat.format(inventoryItem.getItemCurrentCount()));
        binding.parSundayTextInput.setText(decFormat.format(inventoryItem.getItemParSunday()));
        binding.parWednesdayTextInput.setText(decFormat.format(inventoryItem.getItemParWednesday()));

        binding.parUnitTextInput.setText(inventoryItem.getItemParUnit());
        binding.descriptionTextInput.setText(inventoryItem.getItemDescription());
    }

    private void saveInventoryItem() {

    }

    private void clearForm() {

    }
}