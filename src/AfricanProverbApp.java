import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AfricanProverbApp extends JFrame {

    private JTextArea galleryArea;
    private JTextArea genreArea;
    private JTextArea insightArea;

    // 15 African proverb-based stories
    private final String[][] stories = {
            {"Wisdom", "A child who is not embraced by the village will burn it down to feel its warmth."},
            {"Leadership", "He who thinks he is leading but has no one following is only taking a walk."},
            {"Patience", "Little by little, the bird builds its nests."},
            {"Unity", "If you want to go fast, go alone. If you want to go far, go together."},
            {"Courage", "The lion does not turn around when a small dog barks."},
            {"Respect", "Respect for a person is earned, not inherited."},
            {"Perseverance", "No matter how long the night, the day is sure to come."},
            {"Humility", "The higher the monkey climbs, the more he shows his tail."},
            {"Responsibility", "When a tree falls, the monkeys scatter."},
            {"Knowledge", "Wisdom is like a baobab tree; no one individual can embrace it."},
            {"Change", "Rain does not fall on one roof alone."},
            {"Truth", "However long the night, the dawn will break."},
            {"Discipline", "Smooth seas do not make skillful sailors."},
            {"Community", "One hand cannot tie a bundle."},
            {"Vision", "Eyes that have seen the ocean do not fear the rain."}
    };

    public AfricanProverbApp() {
        setTitle("African Proverbs Stories");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Make layout responsive
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 14));

        tabs.addTab("Stories", galleryTab());
        tabs.addTab("Create", createTab());
        tabs.addTab("Genres", genreTab());
        tabs.addTab("Insights", insightTab());
        tabs.addTab("About", aboutTab());

        add(tabs, BorderLayout.CENTER);
        setVisible(true);
    }

    // COMMON STYLE
    private void stylePanel(JPanel panel, Color bg) {
        panel.setBackground(bg);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
    }

    private JButton btn(String text) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return b;
    }

    // 🌍 TAB 1: STORIES GALLERY
    private JPanel galleryTab() {
        JPanel panel = new JPanel(new BorderLayout());
        stylePanel(panel, new Color(34, 40, 49));

        galleryArea = new JTextArea();
        galleryArea.setEditable(false);
        galleryArea.setLineWrap(true);
        galleryArea.setWrapStyleWord(true);
        galleryArea.setFont(new Font("Serif", Font.PLAIN, 15));

        JButton load = btn("Load Proverbs");

        load.addActionListener(e -> {
            galleryArea.setText("");
            for (String[] s : stories) {
                galleryArea.append("[" + s[0] + "]\n" + s[1] + "\n\n");
            }
        });

        panel.add(new JScrollPane(galleryArea), BorderLayout.CENTER);
        panel.add(load, BorderLayout.SOUTH);

        return panel;
    }

    // ✍️ TAB 2: CREATE STORY
    private JPanel createTab() {
        JPanel panel = new JPanel(new BorderLayout());
        stylePanel(panel, new Color(57, 62, 70));

        JPanel form = new JPanel(new GridLayout(4, 1, 10, 10));
        form.setOpaque(false);

        JTextField genre = new JTextField();
        JTextArea story = new JTextArea();

        JLabel feedback = new JLabel(" ");
        feedback.setForeground(Color.WHITE);

        JButton submit = btn("Add Story");

        submit.addActionListener(e -> {
            if (genre.getText().isEmpty() || story.getText().isEmpty()) {
                feedback.setText("⚠ Please fill all fields");
            } else {
                feedback.setText("✔ Story added (session only)");
            }
        });

        form.add(new JLabel("Genre:"));
        form.add(genre);
        form.add(new JLabel("Proverb Story:"));
        form.add(new JScrollPane(story));

        panel.add(form, BorderLayout.CENTER);
        panel.add(submit, BorderLayout.SOUTH);
        panel.add(feedback, BorderLayout.NORTH);

        return panel;
    }

    // 📚 TAB 3: GENRES
    private JPanel genreTab() {
        JPanel panel = new JPanel(new BorderLayout());
        stylePanel(panel, new Color(0, 77, 64));

        String[] genres = {
                "Wisdom", "Leadership", "Patience", "Unity", "Courage",
                "Respect", "Perseverance", "Humility", "Knowledge"
        };

        JList<String> list = new JList<>(genres);
        genreArea = new JTextArea();
        genreArea.setEditable(false);

        list.addListSelectionListener(e -> {
            String selected = list.getSelectedValue();
            genreArea.setText("");

            for (String[] s : stories) {
                if (s[0].equals(selected)) {
                    genreArea.setText(s[1]);
                }
            }
        });

        panel.add(new JScrollPane(list), BorderLayout.WEST);
        panel.add(new JScrollPane(genreArea), BorderLayout.CENTER);

        return panel;
    }

    // 💡 TAB 4: INSIGHTS
    private JPanel insightTab() {
        JPanel panel = new JPanel(new BorderLayout());
        stylePanel(panel, new Color(62, 39, 35));

        JComboBox<String> combo = new JComboBox<>();

        for (String[] s : stories) {
            combo.addItem(s[0]);
        }

        insightArea = new JTextArea();
        insightArea.setEditable(false);

        combo.addActionListener(e -> {
            int index = combo.getSelectedIndex();
            insightArea.setText(
                    stories[index][1] +
                            "\n\nMeaning:\nThis proverb teaches reflection and deeper life awareness."
            );
        });

        panel.add(combo, BorderLayout.NORTH);
        panel.add(new JScrollPane(insightArea), BorderLayout.CENTER);

        return panel;
    }

    // ℹ️ TAB 5: ABOUT
    private JPanel aboutTab() {
        JPanel panel = new JPanel(new BorderLayout());
        stylePanel(panel, new Color(27, 38, 44));

        JTextArea about = new JTextArea(
                "African Proverbs Stories App\n\n" +
                        "This application explores wisdom through African storytelling.\n\n" +
                        "Features:\n" +
                        "- Multi-genre proverb stories\n" +
                        "- Interactive browsing\n" +
                        "- User story creation\n" +
                        "- Insight interpretation"
        );

        about.setEditable(false);
        about.setLineWrap(true);
        about.setWrapStyleWord(true);

        panel.add(about);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AfricanProverbApp::new);
    }
}