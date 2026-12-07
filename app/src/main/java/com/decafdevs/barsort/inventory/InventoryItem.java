package com.decafdevs.barsort.inventory;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class InventoryItem {
    // For other ints and doubles (other than the PK), use wrapper classes instead
    // This allows NULL values to be passed into SQLite/the Room database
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
    @ColumnInfo(name="caseSize")
    private Integer itemCaseSize;
    @ColumnInfo(name="caseSizeUnit")
    private String itemCaseUnit;
    @ColumnInfo(name="currentCount")
    private Double itemCurrentCount;
    @ColumnInfo(name="parUnit")
    private String itemParUnit;
    @ColumnInfo(name="parSunday")
    private Double itemParSunday;
    @ColumnInfo(name="parWednesday")
    private Double itemParWednesday;
    @ColumnInfo(name="inCocktail")
    private boolean itemInCocktail;
    @ColumnInfo(name="description")
    private String itemDescription;
    @ColumnInfo(name="imagePath")
    private String itemImagePath;

    public InventoryItem(
            String itemName,
            String itemCategory,
            String itemDistributor,
            String itemLocation,
            Integer itemCaseSize,
            String itemCaseUnit,
            Double itemCurrentCount,
            String itemParUnit,
            Double itemParSunday,
            Double itemParWednesday,
            String itemDescription,
            boolean itemInCocktail,
            String itemImagePath
    ){
        this.itemId = 0;    // Auto generated, first will actually be 1
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemDistributor = itemDistributor;
        this.itemLocation = itemLocation;
        this.itemCaseSize = itemCaseSize;
        this.itemCaseUnit = itemCaseUnit;
        this.itemCurrentCount = itemCurrentCount;
        this.itemParUnit = itemParUnit;
        this.itemParSunday = itemParSunday;
        this.itemParWednesday = itemParWednesday;
        this.itemDescription = itemDescription;
        this.itemInCocktail = itemInCocktail;
        this.itemImagePath = itemImagePath;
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

    public Integer getItemCaseSize() { return itemCaseSize; }
    public void setItemCaseSize(Integer itemCaseSize) { this.itemCaseSize = itemCaseSize; }

    public String getItemCaseUnit() { return itemCaseUnit; }
    public void setItemCaseUnit(String itemCaseUnit) { this.itemCaseUnit = itemCaseUnit; }

    public Double getItemCurrentCount() { return itemCurrentCount; }
    public void setItemCurrentCount(Double itemCurrentCount) { this.itemCurrentCount = itemCurrentCount; }

    public String getItemParUnit() { return itemParUnit; }
    public void setItemParUnit(String itemParUnit) { this.itemParUnit = itemParUnit; }

    public Double getItemParSunday() { return itemParSunday; }
    public void setItemParSunday(Double itemParSunday) { this.itemParSunday = itemParSunday; }

    public Double getItemParWednesday() { return itemParWednesday; }
    public void setItemParWednesday(Double itemParWednesday) { this.itemParWednesday = itemParWednesday; }

    public String getItemDescription() { return itemDescription; }
    public void setItemDescription(String itemDescription) { this.itemDescription = itemDescription; }

    public boolean getItemInCocktail() { return itemInCocktail; }
    public void setItemInCocktail(boolean itemInCocktail) { this.itemInCocktail = itemInCocktail; }

    public String getItemImagePath() { return itemImagePath; }
    public void setItemImagePath(String itemImagePath) { this.itemImagePath = itemImagePath; }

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
                ", itemCaseSize =' " + itemCaseSize + "\n'" +
                ", itemCaseUnit =' " + itemCaseUnit + "\n'" +
                ", itemCurrentCount =' " + itemCurrentCount + "\n'" +
                ", itemParUnit =' " + itemParUnit + "\n'" +
                ", itemParSunday =' " + itemParSunday + "\n'" +
                ", itemParWednesday =' " + itemParWednesday + "\n'" +
                ", itemInCocktail =' " + itemInCocktail + "\n'" +
                ", itemDescription =' " + itemDescription + "\n'" +
                ", itemImage =' " + itemImagePath + "\n'}";
    }
}
