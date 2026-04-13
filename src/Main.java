import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main {

    private JFrame frame;
    private JTextArea textArea;

    public Main() {
        // Frame setup
        frame = new JFrame("Recursive File Lister");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout());

        // Title label
        JLabel title = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        // Text area with scroll pane
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton startBtn = new JButton("Start – Choose Directory");
        JButton quitBtn = new JButton("Quit");

        buttonPanel.add(startBtn);
        buttonPanel.add(quitBtn);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Start button action
        startBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            int result = chooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedDir = chooser.getSelectedFile();
                textArea.setText(""); // clear previous results
                textArea.append("Listing files in: " + selectedDir.getAbsolutePath() + "\n\n");
                listFiles(selectedDir, 0);
                textArea.append("\nDone.");
            }
        });

        // Quit button action
        quitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // Recursive method
    private void listFiles(File dir, int depth) {
        File[] files = dir.listFiles();
        if (files == null) return; // can't read this directory

        for (File file : files) {
            // indent based on depth so it looks like a tree
            String indent = "  ".repeat(depth);
            if (file.isDirectory()) {
                textArea.append(indent + "[DIR]  " + file.getName() + "\n");
                listFiles(file, depth + 1); // recurse into subdirectory
            } else {
                textArea.append(indent + "       " + file.getName() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}