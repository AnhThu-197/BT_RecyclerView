package com.example.recyclerview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final ArrayList<Product> productList;
    private final Context context;

    public ProductAdapter(Context context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewTask;
        TextView textViewTaskTitle, textViewTaskDescription, textViewDueDate;
        View viewPriorityIndicator;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewTask = itemView.findViewById(R.id.imageViewTask);
            textViewTaskTitle = itemView.findViewById(R.id.textViewTaskTitle);
            textViewTaskDescription = itemView.findViewById(R.id.textViewTaskDescription);
            textViewDueDate = itemView.findViewById(R.id.textViewDueDate);
            viewPriorityIndicator = itemView.findViewById(R.id.viewPriorityIndicator);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cards_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = productList.get(position);

        if (product.getImageResId() != 0) {
            holder.imageViewTask.setImageResource(product.getImageResId());
        }

        holder.textViewTaskTitle.setText(product.getTitle());
        holder.textViewTaskDescription.setText(product.getDescription());

        holder.textViewDueDate.setText(" • " + product.getPriority());

        TextView ratingView = holder.itemView.findViewById(R.id.textViewRating);
        if (ratingView != null) {
            double rating = 4.5 + (Math.random() * 0.5);
            ratingView.setText(String.format("⭐ %.1f", rating));
        }

        holder.viewPriorityIndicator.setVisibility(View.GONE);

        holder.textViewTaskTitle.setPaintFlags(
                holder.textViewTaskTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
        );
        holder.textViewTaskTitle.setAlpha(1f);
        holder.textViewTaskDescription.setAlpha(1f);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailActivity.class);
            intent.putExtra("title", product.getTitle());
            intent.putExtra("description", product.getDescription());
            intent.putExtra("dueDate", product.getDueDate());
            intent.putExtra("priority", product.getPriority());
            intent.putExtra("completed", product.isCompleted());
            intent.putExtra("imageResId", product.getImageResId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
