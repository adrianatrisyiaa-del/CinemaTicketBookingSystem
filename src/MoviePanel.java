
// Import Swing components
import javax.swing.*;

// Import AWT layout classes
import java.awt.*;

// Import event handling classes
import java.awt.event.*;

// MoviePanel class inherits JFrame and implements ActionListener
public class MoviePanel extends JFrame implements ActionListener {

    // Text fields for movie details
    private JTextField textMovieID;
    private JTextField textTitle;
    private JTextField textGenre;
    private JTextField textDuration;

    // Text area to display movie information
    private JTextArea textDisplay;

    // Buttons for movie operations
    private JButton addButton;
    private JButton removeButton;
    private JButton displayButton;

    // Movie object
    private Movie movie;

    // Constructor
    public MoviePanel() {

        // Set window title
        setTitle("Movie Management");

        // Set window size
        setSize(600, 400);

        // Close program when user clicks X
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use BorderLayout to arrange GUI components
        setLayout(new BorderLayout(10, 10));

        // Create panel for movie input fields
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        // Labels and Text Fields untuk Movie ID
        inputPanel.add(new JLabel("Movie ID:"));
        textMovieID = new JTextField(15);
        inputPanel.add(textMovieID);

        // Labels and Text Fields untuk Title
        inputPanel.add(new JLabel("Title:"));
        textTitle = new JTextField(15);
        inputPanel.add(textTitle);

        // Labels and Text Fields untuk Genre
        inputPanel.add(new JLabel("Genre:"));
        textGenre = new JTextField(15);
        inputPanel.add(textGenre);

        // Labels and Text Fields untuk Duration
        inputPanel.add(new JLabel("Duration:"));
        textDuration = new JTextField(15);
        inputPanel.add(textDuration);

        // Add input panel to the top of frame
        add(inputPanel, BorderLayout.NORTH);

        // Create buttons
        addButton = new JButton("Add Movie");
        removeButton = new JButton("Remove Movie");
        displayButton = new JButton("Display Movie");

        // Create panel for buttons
        JPanel buttonPanel = new JPanel();

        // Add buttons into button panel
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(displayButton);

        // Add button panel to the center of frame
        add(buttonPanel, BorderLayout.CENTER);

        // Create Text Area untuk display movie details
        textDisplay = new JTextArea(10, 20);

        // Prevent user from editing displayed movie information
        textDisplay.setEditable(false);

        // Add scroll pane containing text area
        add(new JScrollPane(textDisplay), BorderLayout.SOUTH);

        // Register ActionListener for each button
        addButton.addActionListener(this);
        removeButton.addActionListener(this);
        displayButton.addActionListener(this);

        // Display GUI window
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Handle button click events
    @Override
    public void actionPerformed(ActionEvent e) {

        // ADD MOVIE BUTTON
        if (e.getSource() == addButton) {

            // Ambil information yang user masukkan
            String movieID = textMovieID.getText().trim();
            String title = textTitle.getText().trim();
            String genre = textGenre.getText().trim();
            String durationText = textDuration.getText().trim();

            // Semak jika ada input field yang kosong
            if (movieID.isEmpty() || title.isEmpty() ||
                    genre.isEmpty() || durationText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields!");
                return;
            }

            // Check jika Movie ID sudah wujud
            for (Movie m : Movie.getMovieList()) {

                // equalsIgnoreCase ignores uppercase and lowercase
                if (m.getMovieID().trim().equalsIgnoreCase(movieID)) {

                    JOptionPane.showMessageDialog(this,
                            "Movie ID already exists!");
                    return;
                }
            }

            // Declare duration variable
            int duration;

            try {

                // Convert String into integer
                duration = Integer.parseInt(durationText);

                // Check if duration is greater than 0
                if (duration <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Duration must be greater than 0!");
                    return;
                }

            } catch (NumberFormatException ex) {

                // Display error if duration is not a valid number
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid duration in minutes!");
                return;
            }

            // Create new Movie object
            movie = new Movie(movieID, title, genre, duration);

            // Add movie into ArrayList
            movie.addMovie();

            // Display success message
            JOptionPane.showMessageDialog(this,
                    "Movie successfully added!");

            // Kosongkan input fields selepas tambah movie
            textMovieID.setText("");
            textTitle.setText("");
            textGenre.setText("");
            textDuration.setText("");
        }

        // REMOVE MOVIE BUTTON
        else if (e.getSource() == removeButton) {

            // Ambil Movie ID yang user masukkan
            String movieID = textMovieID.getText().trim();

            // Check jika Movie ID kosong
            if (movieID.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter Movie ID to remove!");
                return;
            }

            // Search Movie ID dalam ArrayList
            for (Movie m : Movie.getMovieList()) {

                // Bandingkan Movie ID yang dimasukkan dengan yang disimpan
                if (m.getMovieID().trim().equalsIgnoreCase(movieID)) {

                    // Remove selected movie
                    m.removeMovie();

                    // Clear displayed movie information
                    textDisplay.setText("");

                    // Clear Movie ID field
                    textMovieID.setText("");

                    // Display success message
                    JOptionPane.showMessageDialog(this,
                            "Movie successfully removed!");

                    // Stop searching after movie is removed
                    return;
                }
            }

            // Display error if Movie ID is not found
            JOptionPane.showMessageDialog(this,
                    "Movie ID not found!");
        }

        // DISPLAY MOVIE BUTTON
        else if (e.getSource() == displayButton) {

            // Check jika ArrayList kosong
            if (Movie.getMovieList().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "No movie available!");

                textDisplay.setText("");
                return;
            }

            // Create empty String untuk simpan movie information
            String result = "";

            // Loop through every Movie object in ArrayList
            for (Movie m : Movie.getMovieList()) {

                // Add each movie information into result
                result += m.displayMovie() + "\n\n";
            }

            // Display all movie information in JTextArea
            textDisplay.setText(result);
        }
    }

    // Main method for testing MoviePanel GUI
    public static void main(String[] args) {

        // Create and display MoviePanel object
        new MoviePanel();
    }
}
