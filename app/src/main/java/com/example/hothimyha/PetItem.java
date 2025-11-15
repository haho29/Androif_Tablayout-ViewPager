package com.example.hothimyha;

// Data class (POJO) để lưu trữ thông tin của mỗi item trong RecyclerView
public class PetItem {
    private final String name;
    private final String description;
    private final int cardColorResId;

    public PetItem(String name, String description, int cardColorResId) {
        this.name = name;
        this.description = description;
        this.cardColorResId = cardColorResId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCardColorResId() {
        return cardColorResId;
    }
}