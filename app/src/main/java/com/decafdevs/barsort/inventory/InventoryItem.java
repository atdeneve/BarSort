package com.decafdevs.barsort.inventory;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.json.JSONException;
import org.json.JSONObject;

@Entity
public class InventoryItem {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name="id")
    private int itemID;

    @NonNull
    @ColumnInfo(name="name")
    private String itemName;
    @ColumnInfo(name="category")
    private String itemCategory;
    @ColumnInfo(name="distributor")
    private String itemDistributor;
    @ColumnInfo(name="location")
    private String itemLocation;
    @ColumnInfo(name="unit")
    private String itemUnit;
    @ColumnInfo(name="caseSize")
    private int itemCaseSize;
    @ColumnInfo(name="parSunday")
    private double itemParSunday;
    @ColumnInfo(name="parWednesday")
    private double itemParWednesday;
    @ColumnInfo(name="parUnit")
    private String itemParUnit;
    @ColumnInfo(name="inCocktail")
    private boolean itemInCocktail;
    @ColumnInfo(name="currentCount")
    private double itemCurrentCount;
    @ColumnInfo(name="image")
    private String itemImage;
    @ColumnInfo(name="description")
    private String itemDescription;

    // I removed the mustOrder property because I got errors for not having a this.x = x setter method.
    // We can just use the mustOrder() method. I don't think it's necessary to have in the database.
//    @ColumnInfo(name="mustOrder")
//    private boolean mustOrder;


    // itemId doesn't need to be in constructor unless we're manually creating it
    public InventoryItem(
            int itemID,
            String itemName,
            String itemCategory,
            String itemDistributor,
            String itemLocation,
            String itemUnit,
            int itemCaseSize,
            double itemParSunday,
            double itemParWednesday,
            String itemParUnit,
            double itemCurrentCount,
            boolean itemInCocktail,
            String itemImage,
            String itemDescription
    ) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemDistributor = itemDistributor;
        this.itemLocation = itemLocation;
        this.itemUnit = itemUnit;
        this.itemCaseSize = itemCaseSize;
        this.itemParSunday = itemParSunday;
        this.itemParWednesday = itemParWednesday;
        this.itemParUnit = itemParUnit;
        this.itemCurrentCount = itemCurrentCount;
        this.itemInCocktail = itemInCocktail;
        this.itemImage = itemImage;
        this.itemDescription = itemDescription;
    }

    public int getItemID() { return itemID; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getItemCategory() { return itemCategory; }
    public void setItemCategory(String itemCategory) { this.itemCategory = itemCategory; }

    public String getItemDistributor() { return itemDistributor; }
    public void setItemDistributor(String itemDistributor) {this.itemDistributor = itemDistributor; }

    public String getItemLocation() { return itemLocation; }
    public void setItemLocation(String itemLocation) { this.itemLocation = itemLocation; }

    public String getItemUnit() { return itemUnit; }
    public void setItemUnit(String itemUnit) { this.itemUnit = itemUnit; }

    public int getItemCaseSize() { return itemCaseSize; }
    public void setItemCaseSize(int itemCaseSize) { this.itemCaseSize = itemCaseSize; }

    public double getItemParSunday() { return itemParSunday; }
    public void setItemParSunday(double itemParSunday) { this.itemParSunday = itemParSunday; }

    public double getItemParWednesday() { return itemParWednesday; }
    public void setItemParWednesday(double itemParWednesday) { this.itemParWednesday = itemParWednesday; }

    public String getItemParUnit() { return itemParUnit; }
    public void setItemParUnit(String itemParUnit) { this.itemParUnit = itemParUnit; }

    public double getItemCurrentCount() { return itemCurrentCount; }
    public void setItemCurrentCount(double itemCurrentCount) { this.itemCurrentCount = itemCurrentCount; }

    public boolean isItemInCocktail() { return itemInCocktail; }
    public void setItemInCocktail(boolean itemInCocktail) { this.itemInCocktail = itemInCocktail; }

    public String getItemImage() { return itemImage; }
    public void setItemImage(String itemImage) { this.itemImage = itemImage; }

    public String getItemDescription() { return itemDescription; }
    public void setItemDescription(String itemDescription) { this.itemDescription = itemDescription; }

    public boolean mustReorder(boolean isWednesday) {
        return itemCurrentCount < getPar(isWednesday);
    }

    public double getPar(boolean isWednesday) {
        return isWednesday ? itemParWednesday : itemParSunday;
    }

    @NonNull
    @Override
    public String toString() {
        return "Inventory Item{\n" +
                "itemID=' " + itemID + "\n' " +
                ", itemName=' " + itemName + "\n'" +
                ", itemCategory=' " + itemCategory + "\n'" +
                ", itemDistributor=' " + itemDistributor + "\n'" +
                ", itemLocation=' " + itemLocation + "\n'" +
                ", itemUnit =' " + itemUnit + "\n'" +
                ", itemCaseSize =' " + itemCaseSize + "\n'" +
                ", itemParSunday =' " + itemParSunday + "\n'" +
                ", itemParWednesday =' " + itemParWednesday + "\n'" +
                ", itemParUnit =' " + itemParUnit + "\n'" +
                ", itemCurrentCount =' " + itemCurrentCount + "\n'" +
                ", itemInCocktail =' " + itemInCocktail + "\n'" +
                ", itemImage =' " + itemImage + "\n'" +
                ", itemDescription =' " + itemDescription + "\n'}";
    }

    public InventoryItem(JSONObject obj) throws JSONException {
        itemID = obj.getInt("id");
        itemName = obj.getString("name");
        itemCategory = obj.getString("category");
        itemDistributor = obj.getString("distributor");
        itemLocation = obj.isNull("location") ? "" : obj.getString("location");
        itemUnit = obj.isNull("unit") ? "" : obj.getString("unit");
        itemCaseSize = obj.optInt("case_size", 0);
        itemParSunday = obj.optDouble("par_sunday", 0);
        itemParWednesday = obj.optDouble("par_wednesday", 0);
        itemParUnit = obj.isNull("par_unit") ? "" : obj.getString("par_unit");
        itemCurrentCount = obj.getDouble("current_count");
        itemInCocktail = obj.getInt("in_cocktail") == 1;
        itemImage = obj.isNull("image") ? "" : obj.getString("image");
        itemDescription = obj.isNull("description") ? "" : obj.getString("description");
    }
}
