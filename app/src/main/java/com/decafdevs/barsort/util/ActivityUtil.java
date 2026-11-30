package com.decafdevs.barsort.util;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

// Functions used across multiple activities - reduces redundant code
// Try to avoid circular dependency (aka importing activity classes here)
public class ActivityUtil {
    public static void openActivity(Context context, Class<?> cls) {
        Intent newIntent = new Intent(context, cls);
        context.startActivity(newIntent);
    }

    // Use when extra information is needed before opening activity
    public static void openActivity(Context context, Class<?> cls, int itemId) {
        Intent newIntent = new Intent(context, cls);
        newIntent.putExtra("itemId", itemId);
        context.startActivity(newIntent);
    }

}
