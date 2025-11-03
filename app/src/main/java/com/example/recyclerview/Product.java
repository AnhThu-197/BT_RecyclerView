package com.example.recyclerview;

public class Product {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;
    private String price; // Giá tiền (thay vì dueDate)
    private String size; // Kích cỡ: XS-M, S-L, etc (thay vì priority)
    private int imageResId;

    public Product(int id, String title, String description, String price, String size, int imageResId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.size = size;
        this.imageResId = imageResId;
        this.isCompleted = false;
    }

    // Constructor cũ (để tương thích)
    public Product(int id, String title, String description, String price) {
        this(id, title, description, price, "S-M", 0);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    // Giữ lại getter/setter tên cũ để không phá code
    public String getDueDate() {
        return price;
    }

    public void setDueDate(String price) {
        this.price = price;
    }

    public String getPriority() {
        return size;
    }

    public void setPriority(String size) {
        this.size = size;
    }

    // Getter/setter mới với tên đúng
    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}