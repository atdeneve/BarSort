package com.decafdevs.barsort;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.decafdevs.barsort.databinding.ActivityEditInventoryItemBinding;
import com.decafdevs.barsort.inventory.InventoryItem;
import com.decafdevs.barsort.inventory.InventoryItemDatabase;
import com.decafdevs.barsort.util.ActivityUtil;
import com.decafdevs.barsort.util.ImageUtil;
import com.decafdevs.barsort.util.NumberUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.yalantis.ucrop.UCrop;

import java.io.File;

/**
 ========================================
    EDIT INVENTORY ITEM ACTIVITY CLASS
 ========================================
 - Serves as a combination of both the Add Item and Edit Item activities
 - Add Item mode will be used if we receive a default value back when requesting an intent extra
 - Most functionality between Add Item Mode and Edit Item Mode is the same
 - Utilizes the uCrop Image Cropping Library for Android
    - https://github.com/Yalantis/uCrop
 */

public class EditInventoryItemActivity extends AppCompatActivity {
    private final static int ADD_ITEM_MODE_ID = Integer.MIN_VALUE;
    private final static int REQUEST_IMAGE_CODE = 1;
    private final static int[] MENU_ITEM_IDS = {
        R.id.save_menu_item,
        R.id.clear_menu_item,
    };

    private ActivityEditInventoryItemBinding binding;

    private InventoryItemDatabase database;
    private int itemId;
    private InventoryItem inventoryItem;


    private File newImageFile;
    //private UCrop uCrop;

    /**
     ==================================
        ANDROID LIFE CYCLE FUNCTIONS
     ==================================
     */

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
        ActivityUtil.fixViewInsets(binding.editItemNestedScrollView);

        // Set the on-click listener for the upload image button
        binding.uploadImageButton.setOnClickListener(new View.OnClickListener() {
            @Override
                public void onClick(View view) {
                    // ?
            }
        });

        // Ensure a popup is shown if the back button on the navigation toolbar is pressed
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showClearFormDialog();
            }
        });

        // Initialize the database
        database = InventoryItemDatabase.getInstance(getApplicationContext());

        // Get the item ID and determine if we will use add item mode
        // Receiving the default value back means no item ID was sent
        // Hence, we will use add item mode
        itemId = getIntent().getIntExtra(ActivityUtil.ITEM_ID_EXTRA_NAME, ADD_ITEM_MODE_ID);

        if (itemId == ADD_ITEM_MODE_ID) {
            // Change the menu title if needed
            binding.editItemToolbar.setTitle(R.string.add_item_menu_title);
            // Set the 'No' radio button by default
            binding.inCocktailNoRadioButton.setChecked(true);
            // Do not initialize inventoryItem or change itemId
        } else {
            inventoryItem = database.inventoryItemDao().getItemById(itemId);
            loadInventoryItem();
        }

        // Either way, create a new image (temporary until save or update)
        newImageFile = ImageUtil.createImageFile(this);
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
            showExitFormDialog();
            return true;
        }
        else if (menuItem.getItemId() == R.id.save_menu_item) {
            // If we're in add item mode, save. Otherwise, update.
            if (itemId == ADD_ITEM_MODE_ID)
                saveInventoryItem();
            else
                updateInventoryItem();
            return true;
        }
        else if (menuItem.getItemId() == R.id.clear_menu_item) {
            showClearFormDialog();
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /**
     ==============================
        GENERAL HELPER FUNCTIONS
     ==============================
     */

    private void loadInventoryItem() {
        binding.nameTextInput.setText(inventoryItem.getItemName());
        binding.categoryTextInput.setText(inventoryItem.getItemCategory());
        binding.distributorTextInput.setText(inventoryItem.getItemDistributor());
        binding.locationTextInput.setText(inventoryItem.getItemLocation());
        binding.caseUnitTextInput.setText(inventoryItem.getItemCaseUnit());
        binding.parUnitTextInput.setText(inventoryItem.getItemParUnit());
        binding.descriptionTextInput.setText(inventoryItem.getItemDescription());

        // Format numbers
        binding.caseSizeTextInput.setText(NumberUtil.formatNumberOutput(inventoryItem.getItemCaseSize()));
        binding.currentCountTextInput.setText(NumberUtil.formatNumberOutput(inventoryItem.getItemCurrentCount()));
        binding.parSundayTextInput.setText(NumberUtil.formatNumberOutput(inventoryItem.getItemParSunday()));
        binding.parWednesdayTextInput.setText(NumberUtil.formatNumberOutput(inventoryItem.getItemParWednesday()));

        // Change which radio button is checked if needed
        if (inventoryItem.getItemInCocktail())
            binding.inCocktailYesRadioButton.setChecked(true);
        else
            binding.inCocktailNoRadioButton.setChecked(true);

        // Load the image if one exists, otherwise load default icon
        ImageUtil.loadImage(inventoryItem.getItemImagePath(), binding.editItemImageView);
    }

    private void saveInventoryItem() {
        // Abort the save operation if the name field is blank
        String itemName = binding.nameTextInput.getText().toString().trim();
        if (itemName.isEmpty()) {
            showNameExceptionDialog();
            return;
        }

        // Other strings are fine
        String itemCategory = binding.categoryTextInput.getText().toString().trim();
        String itemDistributor = binding.distributorTextInput.getText().toString().trim();
        String itemLocation = binding.locationTextInput.getText().toString().trim();
        String itemCaseUnit = binding.caseUnitTextInput.getText().toString().trim();
        String itemParUnit = binding.parUnitTextInput.getText().toString().trim();
        String itemDescription = binding.descriptionTextInput.getText().toString().trim();

        // Numbers will need some extra handling
        Integer itemCaseSize = NumberUtil.getValidIntegerInput(binding.caseSizeTextInput);
        Double itemCurrentCount  = NumberUtil.getValidDoubleInput(binding.currentCountTextInput);
        Double itemParSunday = NumberUtil.getValidDoubleInput(binding.parSundayTextInput);
        Double itemParWednesday = NumberUtil.getValidDoubleInput(binding.parWednesdayTextInput);

        // Which of the two radio buttons is checked?
        boolean itemInCocktail = binding.inCocktailYesRadioButton.isChecked();

        // Find the item image path if an image has been uploaded
        String itemImagePath = (newImageFile != null) ? newImageFile.getPath() : null;

        // Can't combine save and update methods
        // We can't create a new InventoryItem until we can fill all columns
        inventoryItem = new InventoryItem(
                itemName,
                itemCategory,
                itemDistributor,
                itemLocation,
                itemCaseSize,
                itemCaseUnit,
                itemCurrentCount,
                itemParUnit,
                itemParSunday,
                itemParWednesday,
                itemDescription,
                itemInCocktail,
                itemImagePath
        );

        // Finally, add the new inventory item to the database
        database.inventoryItemDao().insertItem(inventoryItem);

        // Only close the activity if the save is successful
        this.finish();
    }

    public void updateInventoryItem() {
        // Abort the update operation if the name field is blank
        String itemName = binding.nameTextInput.getText().toString().trim();
        if (itemName.isEmpty()) {
            showNameExceptionDialog();
            return;
        }
        inventoryItem.setItemName(itemName);

        // Other strings are fine
        inventoryItem.setItemCategory(binding.categoryTextInput.getText().toString().trim());
        inventoryItem.setItemDistributor(binding.distributorTextInput.getText().toString().trim());
        inventoryItem.setItemLocation(binding.locationTextInput.getText().toString().trim());
        inventoryItem.setItemCaseUnit(binding.caseUnitTextInput.getText().toString().trim());
        inventoryItem.setItemParUnit(binding.parUnitTextInput.getText().toString().trim());
        inventoryItem.setItemDescription(binding.descriptionTextInput.getText().toString().trim());

        // Numbers will need some extra handling
        inventoryItem.setItemCaseSize(NumberUtil.getValidIntegerInput(binding.caseSizeTextInput));
        inventoryItem.setItemCurrentCount(NumberUtil.getValidDoubleInput(binding.currentCountTextInput));
        inventoryItem.setItemParSunday(NumberUtil.getValidDoubleInput(binding.parSundayTextInput));
        inventoryItem.setItemParWednesday(NumberUtil.getValidDoubleInput(binding.parWednesdayTextInput));

        // Update value based on radio buttons
        inventoryItem.setItemInCocktail(binding.inCocktailYesRadioButton.isChecked());

        // We wait to delete the old image up until this point
        ImageUtil.deleteImage(inventoryItem.getItemImagePath());
        // Set the new image path
        inventoryItem.setItemImagePath(newImageFile.getPath());

        // Finally, update the inventory item in the database
        database.inventoryItemDao().updateItem(inventoryItem);
        this.finish();
    }

    private void clearForm() {
        // Clear all text inputs
        binding.nameTextInput.setText("");
        binding.categoryTextInput.setText("");
        binding.distributorTextInput.setText("");
        binding.locationTextInput.setText("");
        binding.caseSizeTextInput.setText("");
        binding.caseUnitTextInput.setText("");
        binding.currentCountTextInput.setText("");
        binding.parUnitTextInput.setText("");
        binding.parSundayTextInput.setText("");
        binding.parWednesdayTextInput.setText("");
        binding.descriptionTextInput.setText("");

        // Set default radio button value
        binding.inCocktailNoRadioButton.setChecked(true);

        // Load the default image
        binding.editItemImageView.setImageResource(R.drawable.ic_item_image_default);
    }

    /**
     ======================
        DIALOG FUNCTIONS
     ======================
     */

    // Shows a popup confirming exiting the form
    private void showExitFormDialog() {
        new MaterialAlertDialogBuilder(this, R.style.ThemeOverlay_BarSort_Dialog_Alert)
                .setTitle(R.string.exit_form_dialog_title)
                .setMessage(R.string.exit_form_dialog_message)
                .setPositiveButton(R.string.dialog_button_positive, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        // If a new image has been uploaded, delete it
                        if (newImageFile != null)
                            ImageUtil.deleteImage(newImageFile.getPath());
                        finish();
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

    // Shows a popup confirming clearing the form
    private void showClearFormDialog() {
        new MaterialAlertDialogBuilder(this, R.style.ThemeOverlay_BarSort_Dialog_Alert)
                .setTitle(R.string.clear_form_dialog_title)
                .setMessage(R.string.clear_form_dialog_message)
                .setPositiveButton(R.string.dialog_button_positive, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        // If a new image has been uploaded, delete it
                        if (newImageFile != null)
                            ImageUtil.deleteImage(newImageFile.getPath());
                        clearForm();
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

    // Warns the user if the name field has been left blank
    private void showNameExceptionDialog() {
        new MaterialAlertDialogBuilder(this, R.style.ThemeOverlay_BarSort_Dialog_Alert)
                .setTitle(R.string.name_exception_dialog_title)
                .setMessage(R.string.name_exception_dialog_message)
                .setNeutralButton(R.string.dialog_button_neutral, null)
                .show();
    }

    /**
     =====================
        UCROP FUNCTIONS
     =====================
     */

    // Configure uCrop
    private void startUCrop(Uri sourceUri) {
        File destinationFile = ImageUtil.createImageFile(this);
        Uri destinationUri = Uri.fromFile(destinationFile);

        UCrop.Options options = new UCrop.Options();
        options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
        options.setCompressionQuality(90);
        options.setFreeStyleCropEnabled(false);

        UCrop.of(sourceUri, destinationUri)
                .withAspectRatio(1, 1)
                .withMaxResultSize(512, 512)
                .withOptions(options)
                .start(this);
    }

    // After image is uploaded, load it into the ImageView
}