package ui;

import model.Product;
import model.User;
import service.OrderService;

import javax.swing.*;
import java.util.List;

public class CartFrame extends JFrame {
    private OrderService orderService = new OrderService();

    public CartFrame(User user) {
        setTitle("My Orders - Jewellery Booking");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        List<Product> products = orderService.getOrdersByUser(user.getId());
        DefaultListModel<String> listModel = new DefaultListModel<>();
        double total = 0;
        for (Product p : products) {
            listModel.addElement(p.getName() + " : ₹" + p.getPrice());
            total += p.getPrice();
        }

        JList<String> cartList = new JList<>(listModel);
        JLabel totalLabel = new JLabel("Total: ₹" + total);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JScrollPane(cartList));
        panel.add(totalLabel);
        add(panel);

        setLocationRelativeTo(null);
    }
}
