package com.food.service;

import com.food.db.ConnectionProvider;
import com.food.model.FoodOrder;
import java.sql.*;

public class FoodOrderService {

    public boolean addOrder(FoodOrder order) {
        boolean isInserted = false;
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConnectionProvider.getConnection();
            String query = "INSERT INTO FoodOrder (order_Id, customer_Name, food_Item, quantity, price_Per_Item, phoneNo) VALUES (?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(query);
            ps.setInt(1, order.getOrderId());
            ps.setString(2, order.getCustomerName());
            ps.setString(3, order.getFoodItem());
            ps.setInt(4, order.getQuantity());
            ps.setDouble(5, order.getPricePerItem());
            ps.setString(6, order.getPhoneNo());

            int rows = ps.executeUpdate();
            if (rows > 0) isInserted = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        }
        return isInserted;
    }

    public boolean isFirstCustomer(String phoneNo) {
        boolean isFirst = false;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConnectionProvider.getConnection();
            String query = "SELECT COUNT(*) FROM FoodOrder WHERE phoneNo = ?";
            ps = con.prepareStatement(query);
            ps.setString(1, phoneNo);
            rs = ps.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                isFirst = (count == 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        }
        return isFirst;
    }

    public double calculateBill(FoodOrder order) {
        double total = order.getQuantity() * order.getPricePerItem();
        boolean firstTime = isFirstCustomer(order.getPhoneNo());
        if (firstTime) {
            total = total / 2; // 50% discount
        }
        return total;
    }

    public void printBill(FoodOrder order) {
        double total = calculateBill(order);
        boolean firstTime = isFirstCustomer(order.getPhoneNo());
        System.out.println("\n---------------------------------");
        System.out.println(order.getCustomerName() + " has to pay Rs. " + total);
        if (firstTime) {
            System.out.println("[50% discount applied for first-time user]");
        } else {
            System.out.println("[Regular customer - full charge applied]");
        }
        System.out.println("---------------------------------\n");
    }
}
