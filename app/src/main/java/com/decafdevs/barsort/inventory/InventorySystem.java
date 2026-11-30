package com.decafdevs.barsort.inventory;

import java.util.ArrayList;
import java.util.Scanner;

public class InventorySystem {
    public static void main(String[] args) {
        ArrayList<InventoryItem> inventory = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\nInventory System");
            System.out.println("1. Inventory Item Details");
            System.out.println("2. Location-Based Inventory");
            System.out.println("3. Distributor-Based Inventory");
            System.out.println("4. Exit");
        }
    }
}
