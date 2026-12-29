package CinemaTicketBookingSystem;
import javax.swing.*;

import java.awt.*;

public class ShowtimePanel extends JPanel {
    private JTextField txtID, txtDate, txtTime;
    private JComboBox<String> cmbShowtimes;
    private JTextArea txtDisplay;
    private JButton btnAdd, btnUpdate, btnSelect;

    public ShowtimePanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(224, 242, 254)); // Soft pastel blue (#e0f2fe)
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        if (Showtime.getShowtimeList().isEmpty()) {
            Showtime.addShowtime(new Showtime("ST01", "2026-12-29", "14:00"));
            Showtime.addShowtime(new Showtime("ST02", "2026-12-29", "18:30"));
            Showtime.addShowtime(new Showtime("ST03", "2026-12-30", "21:00"));
        }

        JLabel lblTitle = new JLabel("SHOWTIME MANAGEMENT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        txtDisplay = new JTextArea(8, 30);
        txtDisplay.setEditable(false);
        txtDisplay.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(txtDisplay);
        scrollPane.setBorder(BorderFactory.createTitledBorder("List of Showtimes"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        bottomPanel.setBackground(new Color(224, 242, 254));
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Manage / Select Showtime"));

        txtID = new JTextField();
        txtDate = new JTextField();
        txtTime = new JTextField();
        cmbShowtimes = new JComboBox<>();

        btnAdd = new JButton("Add Showtime");
        btnUpdate = new JButton("Update Showtime");
        btnSelect = new JButton("Select Showtime");

        bottomPanel.add(new JLabel("Showtime ID (e.g. ST04):"));
        bottomPanel.add(txtID);
        bottomPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        bottomPanel.add(txtDate);
        bottomPanel.add(new JLabel("Time (HH:MM):"));
        bottomPanel.add(txtTime);
        bottomPanel.add(new JLabel("Choose Showtime:"));
        bottomPanel.add(cmbShowtimes);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(new Color(224, 242, 254));
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnSelect);

        JPanel southWrapper = new JPanel(new BorderLayout(0, 10));
        southWrapper.setBackground(new Color(224, 242, 254));
        southWrapper.add(bottomPanel, BorderLayout.CENTER);
        southWrapper.add(btnPanel, BorderLayout.SOUTH);

        add(southWrapper, BorderLayout.SOUTH);

        refreshData();

        btnAdd.addActionListener(e -> {
            String id = txtID.getText().trim();
            String date = txtDate.getText().trim();
            String time = txtTime.getText().trim();

            if (id.isEmpty() || date.isEmpty() || time.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sila isi semua ruangan!");
                return;
            }

            if (Showtime.addShowtime(new Showtime(id, date, time))) {
                JOptionPane.showMessageDialog(this, "Showtime berjaya ditambah!");
                refreshData();
                txtID.setText("");
                txtDate.setText("");
                txtTime.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "ID sudah wujud!");
            }
        });

        btnUpdate.addActionListener(e -> {
            String id = txtID.getText().trim();
            String date = txtDate.getText().trim();
            String time = txtTime.getText().trim();

            if (id.isEmpty() || date.isEmpty() || time.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sila isi ID, tarikh dan masa baharu!");
                return;
            }

            if (Showtime.updateShowtime(id, date, time)) {
                JOptionPane.showMessageDialog(this, "Showtime berjaya dikemaskini!");
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "ID Showtime tidak dijumpai!");
            }
        });

        btnSelect.addActionListener(e -> {
            Showtime selected = getSelectedShowtime();
            if (selected != null) {
                JOptionPane.showMessageDialog(this, "Pilihan anda:\n" + selected.displayShowtime());
            } else {
                JOptionPane.showMessageDialog(this, "Tiada showtime dipilih!");
            }
        });
    }

    private void refreshData() {
        txtDisplay.setText("");
        cmbShowtimes.removeAllItems();

        for (Showtime s : Showtime.getShowtimeList()) {
            txtDisplay.append(s.displayShowtime() + "\n");
            cmbShowtimes.addItem(s.getShowtimeID() + " - " + s.getDate() + " (" + s.getTime() + ")");
        }
    }

    public Showtime getSelectedShowtime() {
        int index = cmbShowtimes.getSelectedIndex();
        if (index >= 0 && index < Showtime.getShowtimeList().size()) {
            return Showtime.getShowtimeList().get(index);
        }
        return null;
    }
}