package com.decafdevs.barsort;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityViewInventoryItemBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;
import com.decafdevs.barsort.util.ActivityUtil;
import com.decafdevs.barsort.util.ImageUtil;
import com.decafdevs.barsort.util.NumberUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ViewInventoryItemActivity extends AppCompatActivity {
    private final static int[] MENU_ITEM_IDS = {
            R.id.edit_menu_item,
            R.id.delete_menu_item,
    };

    private ActivityViewInventoryItemBinding binding;

    private InventoryItemDatabase database;
    private int itemId;
    private InventoryItem inventoryItem;

    /**
     ==================================
        ANDROID LIFE CYCLE FUNCTIONS
     ==================================
     */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityViewInventoryItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set up the toolbar & fix the UI
        setSupportActionBar(binding.viewItemToolbar);
        ActivityUtil.enableToolbarBackButton(this);
        invalidateOptionsMenu();
        ActivityUtil.fixViewInsets(binding.viewItemNestedScrollView);

        // Finish the activity if the back button on the navigation toolbar is pressed
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });

        // Receive the itemId and load the corresponding item
        database = InventoryItemDatabase.getInstance(getApplicationContext());
        itemId = getIntent().getIntExtra(ActivityUtil.ITEM_ID_EXTRA_NAME, 1);
        inventoryItem = database.inventoryItemDao().getItemById(itemId);

        loadData();
    }

    /**
     ====================
        MENU FUNCTIONS
     ====================
     */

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
            finish();   // No need for popup dialogue here
            return true;
        }
        else if (menuItem.getItemId() == R.id.edit_menu_item) {
            ActivityUtil.openActivity(this, EditInventoryItemActivity.class,
                    ActivityUtil.ITEM_ID_EXTRA_NAME, itemId);
            return true;
        }
        else if (menuItem.getItemId() == R.id.delete_menu_item) {
            showDeleteItemDialog();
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
        // Load the image, if one exists
        ImageUtil.loadImage(inventoryItem.getItemImagePath(), binding.viewItemImageView);

        // Set the non-null text view
        binding.nameTextView.setText(inventoryItem.getItemName());

        // Set or hide all text views that might have no corresponding value
        setOrHideTextView(binding.categoryTextViewLayout, binding.categoryTextView,
                inventoryItem.getItemCategory());
        setOrHideTextView(binding.distributorTextViewLayout, binding.distributorTextView,
                inventoryItem.getItemDistributor());
        setOrHideTextView(binding.locationTextViewLayout, binding.locationTextView,
                inventoryItem.getItemLocation());
        setOrHideTextView(binding.descriptionTextViewLayout, binding.descriptionTextView,
                inventoryItem.getItemDescription());

        // These are special cases
        setOrHideTextView(binding.caseSizeTextViewLayout, binding.caseSizeTextView,
                getCombinedString(inventoryItem.getItemCaseSize(),
                        inventoryItem.getItemCaseUnit()));
        setOrHideTextView(binding.currentCountTextViewLayout, binding.currentCountTextView,
                getCombinedString(inventoryItem.getItemCurrentCount(),
                        inventoryItem.getItemParUnit()));
        setOrHideTextView(binding.parSundayTextViewLayout, binding.parSundayTextView,
                getCombinedString(inventoryItem.getItemParSunday(),
                        inventoryItem.getItemParUnit()));
        setOrHideTextView(binding.parWednesdayTextViewLayout, binding.parWednesdayTextView,
                getCombinedString(inventoryItem.getItemParWednesday(),
                        inventoryItem.getItemParUnit()));

        // Set the text for the boolean member variable
        boolean itemInCocktail = inventoryItem.getItemInCocktail();
        if (itemInCocktail)
            binding.inCocktailTextView.setText(R.string.in_cocktail_true);
        else
            binding.inCocktailTextView.setText(R.string.in_cocktail_false);
    }

    private void deleteInventoryItem() {
        // First, we need to delete the associated image
        ImageUtil.deleteImage(inventoryItem.getItemImagePath());

        database.inventoryItemDao().deleteItem(inventoryItem);
        finish();
    }

    // If any of the text views are set to a blank string, hide the view instead
    private void setOrHideTextView(TextInputLayout textViewLayout, TextInputEditText textView,
                                   String value) {
        if (value == null || value.isEmpty())
            textViewLayout.setVisibility(View.GONE);
        else {
            // All layouts are set visible by default, but just to make sure...
            textViewLayout.setVisibility(View.VISIBLE);
            textView.setText(value);
        }
    }

    private String getCombinedString(Number value, String unit) {
        String formattedValue = NumberUtil.formatNumberOutput(value);
        if (formattedValue.isEmpty())
            // Associated field will be hidden
            return "";
        // Combined string only has the value, not the unit
        else if (unit == null || unit.isEmpty())
            return formattedValue;

        // Combined string has both the value and the unit
        return String.format("%s %s", formattedValue, unit);
    }

    private void showDeleteItemDialog() {
        new MaterialAlertDialogBuilder(this, R.style.ThemeOverlay_BarSort_Dialog_Alert)
                .setTitle(R.string.delete_item_dialog_title)
                .setMessage(R.string.delete_item_dialog_message)
                .setPositiveButton(R.string.dialog_button_positive, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        deleteInventoryItem();
                    }
                })
                .setNegativeButton(R.string.dialog_button_negative, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                })
                .show();
    }
}