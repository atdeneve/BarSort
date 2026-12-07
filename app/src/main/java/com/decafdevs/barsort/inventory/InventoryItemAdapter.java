package com.decafdevs.barsort.inventory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.decafdevs.barsort.R;
import com.decafdevs.barsort.ViewInventoryItemActivity;
import com.decafdevs.barsort.util.ActivityUtil;
import com.decafdevs.barsort.util.NumberUtil;
import com.decafdevs.barsort.util.ImageUtil;

import java.util.ArrayList;
import java.util.List;

public class InventoryItemAdapter extends RecyclerView.Adapter<InventoryItemAdapter.ListItemHolder> {
    private AppCompatActivity activity;
    private List<InventoryItem> inventoryItemList;
    private List<InventoryItem> inventoryItemListBackup;
    private boolean useWednesdayPar;

    public InventoryItemAdapter(AppCompatActivity activity, List<InventoryItem> inventoryItemList, boolean useWednesdayPar) {
        this.activity = activity;
        this.inventoryItemList = inventoryItemList;
        this.inventoryItemListBackup = new ArrayList<InventoryItem>(inventoryItemList);
        this.useWednesdayPar = useWednesdayPar;
    }

    @NonNull
    @Override
    public ListItemHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View listItem = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_layout, parent, false);

        return new ListItemHolder(listItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ListItemHolder holder, int position) {
        InventoryItem inventoryItem = inventoryItemList.get(position);

        ImageUtil.loadImage(inventoryItem.getItemImagePath(), holder.itemImageView);
        holder.nameTextView.setText(inventoryItem.getItemName());
        holder.categoryTextView.setText(inventoryItem.getItemCategory());

        // Clear any highlighting that was previously done
        holder.currentCountTextView.setBackgroundColor(ContextCompat.getColor(activity, R.color.no_highlight));

        // If there is no given current item count, leave the associated field blank
        Double itemCurrentCount = inventoryItem.getItemCurrentCount();
        if (itemCurrentCount == null)
            holder.currentCountTextView.setText("");
        else {
            holder.currentCountTextView.setText(String.format("%s %s",
                    NumberUtil.formatNumberOutput(itemCurrentCount), inventoryItem.getItemParUnit())
            );

            // Check to see which par we're comparing to
            // Highlight the current count if it's below par
            if (useWednesdayPar) {
                Double itemParWednesday = inventoryItem.getItemParWednesday();
                if (itemParWednesday != null && itemCurrentCount < itemParWednesday)
                    holder.currentCountTextView.setBackgroundColor(
                            ContextCompat.getColor(activity, R.color.below_par_highlight));
            } else {
                Double itemParSunday = inventoryItem.getItemParSunday();
                if (itemParSunday != null && itemCurrentCount < itemParSunday)
                    holder.currentCountTextView.setBackgroundColor(
                            ContextCompat.getColor(activity, R.color.below_par_highlight));
            }
        }
    }

    @Override
    public int getItemCount() {
        return inventoryItemList.size();
    }

    public void setUseWednesdayPar(boolean useWednesdayPar) {
        this.useWednesdayPar = useWednesdayPar;
        // Redraw the RecyclerView using the updated values
        notifyDataSetChanged();
    }

    public void updateInventoryItemList(List<InventoryItem> newList) {
        this.inventoryItemList = new ArrayList<InventoryItem>(newList);
        this.inventoryItemListBackup = new ArrayList<InventoryItem>(newList);
        notifyDataSetChanged();
    }

    // Used to implement the search
    public void filterInventoryItems(String query) {
        inventoryItemList.clear();

        if (query == null || query.trim().isEmpty())
            inventoryItemList.addAll(inventoryItemListBackup);
        else {
            // Convert query and potential matches to lower case
            query = query.toLowerCase().trim();

            for (InventoryItem inventoryItem : inventoryItemListBackup) {
                // The search function can filter by name, category, distributor, & location
                String itemName = inventoryItem.getItemName();
                boolean nameMatch = itemName != null &&
                        itemName.toLowerCase().contains(query);

                String itemCategory = inventoryItem.getItemCategory();
                boolean categoryMatch = itemCategory != null &&
                        itemCategory.toLowerCase().contains(query);

                String itemDistributor = inventoryItem.getItemDistributor();
                boolean distributorMatch = itemDistributor != null &&
                        itemDistributor.toLowerCase().contains(query);

                String itemLocation = inventoryItem.getItemLocation();
                boolean locationMatch = itemLocation != null &&
                        itemLocation.toLowerCase().contains(query);

                if (nameMatch || categoryMatch || distributorMatch || locationMatch)
                    inventoryItemList.add(inventoryItem);
            }
        }

        notifyDataSetChanged();
    }

    public class ListItemHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        final private LinearLayout layout;

        final private ImageView itemImageView;
        final private TextView nameTextView;
        final private TextView categoryTextView;
        final private TextView currentCountTextView;

        public ListItemHolder(View view) {
            super(view);

            layout = view.findViewById(R.id.list_item_linear_layout);
            layout.setClickable(true);
            layout.setOnClickListener(this);

            itemImageView = view.findViewById(R.id.list_item_image_view);
            nameTextView = view.findViewById(R.id.list_name_text_view);
            categoryTextView = view.findViewById(R.id.list_category_text_view);
            currentCountTextView = view.findViewById(R.id.list_current_count_text_view);
        }

        @Override
        public void onClick(View view) {
            Context context = view.getContext();
            int itemId = inventoryItemList.get(getBindingAdapterPosition()).getItemId();

            ActivityUtil.openActivity(context, ViewInventoryItemActivity.class,
                    ActivityUtil.ITEM_ID_EXTRA_NAME, itemId);
        }
    }
}
