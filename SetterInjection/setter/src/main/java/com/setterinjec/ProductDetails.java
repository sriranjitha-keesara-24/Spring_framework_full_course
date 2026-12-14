package com.setterinjec;

public class ProductDetails {
    private String productName;
    private String productId;
    private int price;

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductId() {
        return productId;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "ProductDetails [productId=" + productId + ", productName=" + productName + ", price=" + price + "]";
    }
}
