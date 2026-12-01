package com.decafdevs.barsort.inventory;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.decafdevs.barsort.R;
import com.decafdevs.barsort.ViewInventoryItemActivity;

import java.text.DecimalFormat;
import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ListItemHolder> {

    private AppCompatActivity activity;
    private List<InventoryItem> items;

    public InventoryAdapter(AppCompatActivity activity, List<InventoryItem> items) {
        this.activity = activity;
        this.items = items;
    }

    @NonNull
    @Override
    public ListItemHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View listItem = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_layout, parent, false);

        return new ListItemHolder(listItem);
    }

    @Override
    public void onBindViewHolder (@NonNull ListItemHolder holder, int position)
    {
        InventoryItem item = items.get(position);
        holder.nameTextView.setText(item.getItemName());
        holder.categoryTextView.setText(item.getItemCategory());

        DecimalFormat formatter = new DecimalFormat("#.##");
        holder.currentCountTextView.setText(formatter.format(item.getItemCurrentCount()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ListItemHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private LinearLayout layout;
        private TextView nameTextView;
        private TextView categoryTextView;
        private TextView currentCountTextView;

        public ListItemHolder(View view) {
            super(view);

            layout = view.findViewById(R.id.list_item_linear_layout);
            layout.setClickable(true);
            layout.setOnClickListener(this);

            nameTextView = view.findViewById(R.id.name_list_text_view);
            categoryTextView = view.findViewById(R.id.category_list_text_view);
            currentCountTextView = view.findViewById(R.id.current_count_list_text_view);
        }

        @Override
        public void onClick(View view) {
            int position = getBindingAdapterPosition();
            Context context = view.getContext();
            Intent viewInventoryItemIntent = new Intent(context, ViewInventoryItemActivity.class);
            int itemId = items.get(position).getItemId();

            viewInventoryItemIntent.putExtra("itemId", itemId);
            context.startActivity(viewInventoryItemIntent);
        }
    }
}
