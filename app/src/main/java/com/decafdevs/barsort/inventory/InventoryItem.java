package com.decafdevs.barsort.inventory;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class InventoryItem {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name="id")
    private int itemId;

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
    @ColumnInfo(name="currentCount")
    private double itemCurrentCount;
    @ColumnInfo(name="parSunday")
    private double itemParSunday;
    @ColumnInfo(name="parWednesday")
    private double itemParWednesday;
    @ColumnInfo(name="parUnit")
    private String itemParUnit;
    @ColumnInfo(name="inCocktail")
    private boolean itemInCocktail;
    @ColumnInfo(name="description")
    private String itemDescription;
    @ColumnInfo(name="image")
    private String itemImage;

    public InventoryItem(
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
            String itemDescription,
            String itemImage
    ){
        this.itemId = 0;    // Auto generated, first will actually be 1
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemDistributor = itemDistributor;
        this.itemLocation = itemLocation;
        this.itemUnit = itemUnit;
        this.itemCaseSize = itemCaseSize;
        this.itemCurrentCount = itemCurrentCount;
        this.itemParSunday = itemParSunday;
        this.itemParWednesday = itemParWednesday;
        this.itemParUnit = itemParUnit;
        this.itemInCocktail = itemInCocktail;
        this.itemDescription = itemDescription;
        this.itemImage = itemImage;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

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

    public double getItemCurrentCount() { return itemCurrentCount; }
    public void setItemCurrentCount(double itemCurrentCount) { this.itemCurrentCount = itemCurrentCount; }

    public double getItemParSunday() { return itemParSunday; }
    public void setItemParSunday(double itemParSunday) { this.itemParSunday = itemParSunday; }

    public double getItemParWednesday() { return itemParWednesday; }
    public void setItemParWednesday(double itemParWednesday) { this.itemParWednesday = itemParWednesday; }

    public String getItemParUnit() { return itemParUnit; }
    public void setItemParUnit(String itemParUnit) { this.itemParUnit = itemParUnit; }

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
                "itemId=' " + itemId + "\n' " +
                ", itemName=' " + itemName + "\n'" +
                ", itemCategory=' " + itemCategory + "\n'" +
                ", itemDistributor=' " + itemDistributor + "\n'" +
                ", itemLocation=' " + itemLocation + "\n'" +
                ", itemUnit =' " + itemUnit + "\n'" +
                ", itemCaseSize =' " + itemCaseSize + "\n'" +
                ", itemCurrentCount =' " + itemCurrentCount + "\n'" +
                ", itemParSunday =' " + itemParSunday + "\n'" +
                ", itemParWednesday =' " + itemParWednesday + "\n'" +
                ", itemParUnit =' " + itemParUnit + "\n'" +
                ", itemInCocktail =' " + itemInCocktail + "\n'" +
                ", itemDescription =' " + itemDescription + "\n'" +
                ", itemImage =' " + itemImage + "\n'}";
    }
}
