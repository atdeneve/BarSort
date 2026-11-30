package com.decafdevs.barsort;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.decafdevs.barsort.databinding.ActivityAddInventoryItemBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class AddInventoryItemActivity extends AppCompatActivity {
    private final static int[] menuItemIds = {
        R.id.save_menu_item,
        R.id.clear_menu_item,
    };

    private ActivityAddInventoryItemBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddInventoryItemBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set the toolbar, enable back button, and call onPrepareOptionsMenu
        setSupportActionBar(binding.addItemToolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Enable back button
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
        invalidateOptionsMenu();

        // Utilizes nested scroll view to shift everything "up" when keyboard is opened
        ViewCompat.setOnApplyWindowInsetsListener(binding.addItemNestedScrollView,
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());

                    // Keep top padding the same, adjust the bottom
                    v.setPadding(systemBars.left, v.getPaddingTop(), systemBars.right, ime.bottom);
                    return insets;
                });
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
            // Add the same functionality if the native toolbar back is pressed?

            // If we can get the function in ActivityUtil working:
            // showDiscardChangesPopup(this, "Exit add item?");

            // Show a popup that will handle the options
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Exit add item?")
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
            return true;
        }

        else if (menuItem.getItemId() == R.id.save_menu_item) {
            saveInventoryItem();
            this.finish();
            return true;
        }

        else if (menuItem.getItemId() == R.id.clear_menu_item) {
            // If we can get the function in ActivityUtil working:
            // showDiscardChangesPopup(this, "Clear item form?");

            // Show a popup that will handle the options
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Clear item form?")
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
            return true;
        }

        return super.onOptionsItemSelected(menuItem);
    }

    /* ==================
        HELPER FUNCTIONS
       ================== */

    // Can use the equivalents in ActivityUtil when implemented

    private void saveInventoryItem() {

    }

    private void clearInventoryItem() {

    }
}