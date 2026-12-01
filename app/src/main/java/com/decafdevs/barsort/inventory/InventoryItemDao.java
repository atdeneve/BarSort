package com.decafdevs.barsort.inventory;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface InventoryItemDao {
    // A single item is selected by ID
    @Query("select * from InventoryItem where id=:itemId")
    public InventoryItem getItemByID(int itemId);

    @Query("select * from InventoryItem order by name")
    public List<InventoryItem> getAllItems();

    // The following are used when searching for items, thus we want to pull up all matches
    @Query("select * from InventoryItem where name=:itemName order by name")
    public List<InventoryItem> getItemsByName(String itemName);

    @Query("select * from InventoryItem where category=:itemCategory order by name")
    public List<InventoryItem> getItemsByCategory(String itemCategory);

    @Query("select * from InventoryItem where location=:itemLocation order by name")
    public List<InventoryItem> getItemsByLocation(String itemLocation);

    @Query("select * from InventoryItem where distributor=:itemDistributor order by name")
    public List<InventoryItem> getItemsByDistributor(String itemDistributor);

    @Insert
    public long insertItem(InventoryItem item);

    @Delete
    public void deleteItem(InventoryItem item);

    @Update
    public void updateItem(InventoryItem item);
}
