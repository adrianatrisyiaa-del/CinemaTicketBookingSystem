import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoviePanel extends JFrame implements ActionListener {
    private JTextField textMovieID;
    private JTextField textTitle;
    private JTextField textGenre;
    private JTextField textDuration;

    private JTextArea textDisplay;

    private JButton addButton;
    private JButton removeButton;
    private JButton displayButton;

    private Movie movie;

    public MoviePanel() {
        setTitle("Movie Management");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        // Labels and Text Fields
        inputPanel.add(new JLabel("Movie ID:"));
        textMovieID = new JTextField(15);
        inputPanel.add(textMovieID);

        inputPanel.add(new JLabel("Title:"));
        textTitle = new JTextField(15);
        inputPanel.add(textTitle);

        inputPanel.add(new JLabel("Genre:"));
        textGenre = new JTextField(15);
        inputPanel.add(textGenre);

        inputPanel.add(new JLabel("Duration:"));
        textDuration = new JTextField(15);
        inputPanel.add(textDuration);

        add(inputPanel, BorderLayout.NORTH);

        // Buttons
        addButton = new JButton("Add Movie");
        removeButton = new JButton("Remove Movie");
        displayButton = new JButton("Display Movie");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(displayButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Text Area
        textDisplay = new JTextArea(10, 20);
        add(new JScrollPane(textDisplay), BorderLayout.SOUTH);

        // Action Listener
        addButton.addActionListener(this);
        removeButton.addActionListener(this);
        displayButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String movieID = textMovieID.getText();
            String title = textTitle.getText();
            String genre = textGenre.getText();
            int duration = Integer.parseInt(textDuration.getText());

            movie = new Movie(movieID, title, genre, duration);

            movie.addMovie();

            JOptionPane.showMessageDialog(this, "Movie Successfully Added!");
        }

        else if (e.getSource() == removeButton) {
            if (movie != null) {
                movie.removeMovie();
                textDisplay.setText("");
                JOptionPane.showMessageDialog(this, "Movie Successfully Removed!");
            }
        }

        else if (e.getSource() == displayButton) {
            if (movie != null) {
                textDisplay.setText(movie.displayMovie());
            }

        } else {
            JOptionPane.showMessageDialog(this, "No Movie Available");
        }

    }

    public static void main(String[] args) {
        new MoviePanel();
    }
}