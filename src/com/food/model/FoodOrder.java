package com.food.model;

public class FoodOrder {
    private int orderId;
    private String customerName;
    private String foodItem;
    private int quantity;
    private double pricePerItem;
    private String phoneNo;

    public FoodOrder(int orderId, String customerName, String foodItem, int quantity, double pricePerItem, String phoneNo) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
        this.phoneNo = phoneNo;
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getFoodItem() { return foodItem; }
    public int getQuantity() { return quantity; }
    public double getPricePerItem() { return pricePerItem; }
    public String getPhoneNo() { return phoneNo; }

    @Override
    public String toString() {
        return "FoodOrder [orderId=" + orderId + ", customerName=" + customerName + ", foodItem=" + foodItem +
                ", quantity=" + quantity + ", pricePerItem=" + pricePerItem + ", phoneNo=" + phoneNo + "]";
    }
}
