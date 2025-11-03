package com.example.recyclerview;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        MaterialToolbar toolbar = findViewById(R.id.detailToolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ImageView imageView = findViewById(R.id.detailImage);
        TextView title = findViewById(R.id.detailTitle);
        TextView desc = findViewById(R.id.detailDescription);
        TextView price = findViewById(R.id.detailPrice);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int imageResId = extras.getInt("imageResId", R.drawable.shopping);
            imageView.setImageResource(imageResId);
            title.setText(extras.getString("title", ""));
            desc.setText(extras.getString("description", ""));
            price.setText(extras.getString("dueDate", "99.000đ"));
        }
    }
}