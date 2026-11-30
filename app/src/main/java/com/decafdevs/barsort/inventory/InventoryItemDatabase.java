package com.decafdevs.barsort.inventory;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database (entities = {InventoryItem.class}, version=1)
public abstract class InventoryItemDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "InventoryItem.db";
    private static InventoryItemDatabase inventoryItemDatabase;

    public static InventoryItemDatabase getInstance(Context context) {
        if (inventoryItemDatabase == null) {
            inventoryItemDatabase = Room.databaseBuilder(context, InventoryItemDatabase.class,
                            DATABASE_NAME)
                    .allowMainThreadQueries().build();
        }

        return inventoryItemDatabase;
    }

    public abstract InventoryItemDao inventoryItemDao();
}
