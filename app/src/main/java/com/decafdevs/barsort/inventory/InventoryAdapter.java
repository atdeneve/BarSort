package com.decafdevs.barsort.inventory;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.decafdevs.barsort.R;
import com.decafdevs.barsort.databinding.ListLayoutBinding;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ViewHolder> {
    // The database doesn't like items declared as ArrayList for some reason
    // Declare as List -> initialize as ArrayList
    private final List<InventoryItem> items;
    private List<InventoryItem> filteredItems = new ArrayList<>();
    private boolean isWednesday = false;
    private boolean byLocation = false;
    private String currentQuery = "";

    public InventoryAdapter(ArrayList<InventoryItem> items) {
        this.items = items;
    }

    public void setWednesday(boolean isWednesday) {
        this.isWednesday = isWednesday;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public InventoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ListLayoutBinding binding = ListLayoutBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull InventoryAdapter.ViewHolder holder, int position) {
        InventoryItem item = filteredItems.get(position);
        holder.binding.nameListTextView.setText(item.getItemName());
        if (item.mustReorder(isWednesday)) {
            holder.binding.getRoot().setBackgroundColor(
                    ContextCompat.getColor(holder.itemView.getContext(), R.color.below_par));
        } else {
            holder.binding.getRoot().setBackgroundColor(Color.TRANSPARENT);
        }
        if (item.getItemLocation().isEmpty()) {
            holder.binding.detailsListTextView.setText(item.getItemDistributor());
        } else {
            if(byLocation) {
                holder.binding.detailsListTextView.setText(item.getItemLocation() + " - " + item.getItemDistributor());
            } else {
                holder.binding.detailsListTextView.setText(item.getItemDistributor() + " - " + item.getItemLocation());
            }

        }
        holder.binding.countListTextView.setText(item.getItemCurrentCount() + " / " + item.getPar(isWednesday) + " " + item.getItemParUnit());

    }

    public void filter(String query) {
        currentQuery = query; // save the query so we can reorder specific searches
        filteredItems.clear();
        String search = query.toLowerCase().trim();

        for (InventoryItem item : items) {
            String name = item.getItemName() != null ? item.getItemName().toLowerCase() : "";
            String distributor = item.getItemDistributor() != null ? item.getItemDistributor().toLowerCase() : "";
            String location = item.getItemLocation() != null ? item.getItemLocation().toLowerCase() : "";

            if (name.contains(search) || distributor.contains(search) || location.contains(search)) {
                filteredItems.add(item);
            }
        }

        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return filteredItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ListLayoutBinding binding;

        public ViewHolder(ListLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    public void setByLocation(boolean byLocation) {
        this.byLocation = byLocation;
        if (byLocation) { // if we are sorting by location
            items.sort(Comparator.comparing((InventoryItem item) ->
                            item.getItemLocation().isEmpty())
                    .thenComparing(InventoryItem::getItemLocation)
                    .thenComparing(InventoryItem::getItemName));
            // placing items without location at bottom of list as to not confuse users
            // first sorts by is there a location?, then location name, then item name
        } else { // if not comparing by location
            items.sort(Comparator.comparing(InventoryItem::getItemDistributor)
                    .thenComparing(InventoryItem::getItemName));
        }
        filter(currentQuery); // rebuilds filteredItems in the new order while retaining the search
        // filtered items previously was built from old order, we must rerun filter on newly sorted items
    }
}
