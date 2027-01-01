import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketPanel extends JPanel implements ActionListener {
    private JRadioButton rbAdult, rbStudent, rbChild;
    private ButtonGroup ticketGroup;
    private JLabel lblTitle, lblPriceDisplay, lblInfoDisplay;
    private Ticket selectedTicket; // Polymorphic reference

    public TicketPanel() {
        setLayout(new GridLayout(5, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lblTitle = new JLabel("Select Ticket Type:");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));

        // Cipta Radio Buttons
        rbAdult = new JRadioButton("Adult (RM 18.00)");
        rbStudent = new JRadioButton("Student (RM 12.00)");
        rbChild = new JRadioButton("Child (RM 10.00)");

        // Kumpulkan dalam ButtonGroup supaya hanya 1 boleh dipilih
        ticketGroup = new ButtonGroup();
        ticketGroup.add(rbAdult);
        ticketGroup.add(rbStudent);
        ticketGroup.add(rbChild);

        // Panel untuk susun radio button secara melintang
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.add(rbAdult);
        radioPanel.add(rbStudent);
        radioPanel.add(rbChild);

        // Label paparan harga & info tiket
        lblPriceDisplay = new JLabel("Ticket Price: RM 0.00");
        lblPriceDisplay.setFont(new Font("Arial", Font.BOLD, 14));
        lblInfoDisplay = new JLabel("Please select a ticket category.");

        // Tambah ActionListener pada setiap radio button
        rbAdult.addActionListener(this);
        rbStudent.addActionListener(this);
        rbChild.addActionListener(this);

        // Masukkan komponen ke dalam TicketPanel
        add(lblTitle);
        add(radioPanel);
        add(lblPriceDisplay);
        add(lblInfoDisplay);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Polymorphism berlaku di sini: objek Ticket berubah mengikut pilihan radio button
        if (rbAdult.isSelected()) {
            selectedTicket = new AdultTicket();
        } else if (rbStudent.isSelected()) {
            selectedTicket = new StudentTicket();
        } else if (rbChild.isSelected()) {
            selectedTicket = new ChildTicket();
        }

        // Kemas kini paparan GUI
        if (selectedTicket != null) {
            lblPriceDisplay.setText("Ticket Price: RM " + String.format("%.2f", selectedTicket.calculatePrice()));
            lblInfoDisplay.setText(selectedTicket.displayTicketInfo());
        }
    }

    // Method getter supaya Member lain (contohnya Booking) boleh ambil objek Ticket yang dipilih
    public Ticket getSelectedTicket() {
        return selectedTicket;
    }

    // Main method sementara untuk anda test run TicketPanel ini secara berasingan
    public static void main(String[] args) {
        JFrame frame = new JFrame("Test Ticket Management - Member 4");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 250);
        frame.add(new TicketPanel());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}