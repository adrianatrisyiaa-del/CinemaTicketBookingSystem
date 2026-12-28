import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Cinema Ticket Booking System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        JLabel title = new JLabel(
            "CINEMA TICKET BOOKING SYSTEM",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton customerButton = new JButton("Customer");
        JButton adminButton = new JButton("Admin");

        panel.add(title);
        panel.add(customerButton);
        panel.add(adminButton);

        add(panel);
    }
}