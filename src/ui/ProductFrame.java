package ui;

import model.Product;
import model.User;
import service.OrderService;
import service.ProductService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProductFrame extends JFrame {
    private ProductService productService = new ProductService();
    private OrderService orderService = new OrderService();

    public ProductFrame(User user) {
        setTitle("Products - Jewellery Booking");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<Product> products = productService.getAllProducts();

        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 10));
        for (Product p : products) {
            JPanel card = new JPanel();
            card.setLayout(new BorderLayout());
            // Load image
            ImageIcon icon = null;
            try {
                icon = new ImageIcon(p.getImagePath());
                Image img = icon.getImage().getScaledInstance(140, 120, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            } catch (Exception ex) {
                // ignore, show no image
            }
            JLabel imgLabel = new JLabel(icon);
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
            JLabel nameLabel = new JLabel(p.getName(), SwingConstants.CENTER);
            JLabel priceLabel = new JLabel("₹" + p.getPrice(), SwingConstants.CENTER);
            JButton buyBtn = new JButton("Buy");
            buyBtn.addActionListener(e -> {
                boolean ok = orderService.placeOrder(user.getId(), p.getId());
                if (ok) {
                    JOptionPane.showMessageDialog(this, "✅ Order placed: " + p.getName());
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to place order");
                }
            });

            card.add(imgLabel, BorderLayout.NORTH);
            card.add(nameLabel, BorderLayout.CENTER);
            card.add(priceLabel, BorderLayout.SOUTH);
            card.add(buyBtn, BorderLayout.EAST);
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            grid.add(card);
        }

        JScrollPane scroll = new JScrollPane(grid);
        JButton viewCart = new JButton("View My Orders");
        JButton logout = new JButton("Logout");
        viewCart.addActionListener(e -> new CartFrame(user).setVisible(true));
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        JPanel bottom = new JPanel();
        bottom.add(viewCart);
        bottom.add(logout);

        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }
}
