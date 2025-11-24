package service;

import model.Product;
import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    public boolean placeOrder(int userId, int productId) {
        String sql = "INSERT INTO orders(user_id, product_id) VALUES (?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Product> getOrdersByUser(int userId) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.id, p.name, p.price, p.imagePath FROM orders o JOIN products p ON o.product_id = p.id WHERE o.user_id = " + userId;
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getString("imagePath")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
