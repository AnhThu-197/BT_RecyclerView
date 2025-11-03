package com.example.recyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Product> productList;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // RecyclerView
        recyclerView = findViewById(R.id.idRVStudents);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());

        // Dữ liệu mẫu - Sản phẩm quần áo với ảnh mới
        productList = new ArrayList<>();
        productList.add(new Product(1, "Set Áo Vest Nữ Hồng", "Sang trọng, thanh lịch cho công sở", "₫299K", "S-L", R.drawable.bst01));
        productList.add(new Product(2, "Váy Dự Tiệc Hồng Pastel", "Thiết kế nhẹ nhàng, dễ thương", "₫399K", "XS-M", R.drawable.bst02));
        productList.add(new Product(3, "Áo Len Cardigan Hồng", "Ấm áp, phong cách Hàn Quốc", "₫249K", "S-XL", R.drawable.bst03));
        productList.add(new Product(4, "Set Áo Vest Tím Pastel", "Form đẹp, tôn dáng hoàn hảo", "₫349K", "S-L", R.drawable.bst04));
        productList.add(new Product(5, "Áo Sơ Mi Hồng Nhạt", "Cotton 100%, thoáng mát", "₫189K", "XS-XL", R.drawable.bst06));
        productList.add(new Product(6, "Đầm Maxi Hoa Nhí", "Phong cách vintage, nữ tính", "₫429K", "S-M", R.drawable.bst08));
        productList.add(new Product(7, "Set Vest Fascination", "Thiết kế độc đáo, sang chảnh", "₫459K", "S-L", R.drawable.fascination03));
        productList.add(new Product(8, "Áo Thun Basic Trắng", "Thiết yếu cho mọi tủ đồ", "₫99K", "XS-XL", R.drawable.shopping));
        productList.add(new Product(9, "Váy Xòe Hồng Phấn", "Dễ thương, phù hợp dạo phố", "₫279K", "XS-M", R.drawable.bst02));
        productList.add(new Product(10, "Áo Khoác Cardigan Kem", "Phối đồ đa năng, trendy", "₫329K", "S-XL", R.drawable.bst03));
        productList.add(new Product(11, "Set Công Sở Tím Nhạt", "Chuyên nghiệp, lịch sự", "₫379K", "S-L", R.drawable.bst04));
        productList.add(new Product(12, "Áo Blazer Hồng Đất", "Hot trend 2025, must have", "₫419K", "S-XL", R.drawable.bst01));

        // Adapter
        adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);
    }
}