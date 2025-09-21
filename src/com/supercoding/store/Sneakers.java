package com.supercoding.store;

public class Sneakers {
    private String brand;
    private String feature;
    private long price;
    private boolean havingStock;

    public Sneakers(String brand, String feature, long price, boolean havingStock) {
        this.brand = brand;
        this.feature = feature;
        this.price = price;
        this.havingStock = havingStock;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public boolean isHavingStock() {
        return havingStock;
    }

    public void setHavingStock(boolean havingStock) {
        this.havingStock = havingStock;
    }
}
