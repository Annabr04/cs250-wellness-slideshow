import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

/**
 * Wellness Destinations Slide Show for SNHU Travel.
 * Updated per Product Owner request (Module Five) to focus on detox/wellness vacations.
 * Displays popular wellness destinations one at a time with large image, name, and description.
 * Navigation uses Next and Previous buttons.
 * Customizations: soft green wellness theme and developer name label.
 * Images should be placed in the resources folder on the classpath.
 */
public class WellnessSlideShow {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WellnessFrame frame = new WellnessFrame();
            frame.setVisible(true);
        });
    }
}

class WellnessFrame extends JFrame {

    // Wellness-focused destinations ranked by popularity for detox/wellness travel
    private final String[] titles = {
        "1. Bali, Indonesia",
        "2. Costa Rica",
        "3. Sedona, Arizona, USA",
        "4. Thailand (Chiang Mai / Koh Samui)",
        "5. Iceland"
    };

    private final String[] descriptions = {
        "Leading destination for yoga retreats, meditation, and detox spas. Top-selling wellness package available.",
        "Eco-lodges, rainforest wellness, and nature-based detox programs. Top-selling wellness package available.",
        "Spiritual vortex energy, hiking, and mind-body healing centers. Top-selling wellness package available.",
        "Traditional Thai massage, herbal detox, and island wellness resorts. Top-selling wellness package available.",
        "Geothermal spas, nature immersion, and pure-air recovery stays. Top-selling wellness package available."
    };

    // Image file names (place corresponding .jpg files in resources folder)
    private final String[] imagePaths = {
        "/resources/bali.jpg",
        "/resources/costarica.jpg",
        "/resources/sedona.jpg",
        "/resources/thailand.jpg",
        "/resources/iceland.jpg"
    };

    private int currentIndex = 0;

    private final JLabel imageLabel = new JLabel();
    private final JLabel titleLabel = new JLabel();
    private final JLabel descriptionLabel = new JLabel();

    public WellnessFrame() {
        super("SNHU Travel - Detox & Wellness Destinations");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        // Soft green wellness color scheme
        getContentPane().setBackground(new Color(230, 245, 235));

        // Image display (large picture on top)
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(800, 400));
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(120, 160, 130), 2));

        // Title and description below image
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(new Color(30, 80, 50));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        descriptionLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        descriptionLabel.setForeground(new Color(40, 60, 45));
        descriptionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        descriptionLabel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        // Navigation buttons
        JButton prevButton = new JButton("Previous");
        JButton nextButton = new JButton("Next");
        prevButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        prevButton.setBackground(new Color(180, 210, 185));
        nextButton.setBackground(new Color(180, 210, 185));

        prevButton.addActionListener(e -> showPrevious());
        nextButton.addActionListener(e -> showNext());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setBackground(new Color(230, 245, 235));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 100, 10, 100));
        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);

        // Developer name label
        JLabel nameLabel = new JLabel("Developed by Megan Brackat", SwingConstants.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        nameLabel.setForeground(new Color(40, 90, 55));
        nameLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        // Layout
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(230, 245, 235));
        centerPanel.add(imageLabel, BorderLayout.CENTER);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setBackground(new Color(230, 245, 235));
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(descriptionLabel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        add(textPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
        add(nameLabel, BorderLayout.PAGE_END);

        // Show first slide
        updateSlide();
    }

    /**
     * Updates the displayed image, title, and description for the current index.
     * Images are loaded from the classpath resources folder and scaled.
     */
    private void updateSlide() {
        titleLabel.setText(titles[currentIndex]);
        descriptionLabel.setText("<html><center>" + descriptions[currentIndex] + "</center></html>");

        ImageIcon icon = loadAndScaleImage(imagePaths[currentIndex], 700, 380);
        imageLabel.setIcon(icon);
    }

    /**
     * Loads an image from the classpath and scales it for display.
     * Returns a placeholder if the image cannot be found.
     */
    private ImageIcon loadAndScaleImage(String path, int width, int height) {
        try {
            URL imgUrl = getClass().getResource(path);
            if (imgUrl != null) {
                ImageIcon original = new ImageIcon(imgUrl);
                Image scaled = original.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        } catch (Exception e) {
            System.err.println("Could not load image: " + path);
        }
        // Simple fallback if image is missing
        return new ImageIcon();
    }

    /** Advances to the next destination (wraps around). */
    private void showNext() {
        currentIndex = (currentIndex + 1) % titles.length;
        updateSlide();
    }

    /** Goes to the previous destination (wraps around). */
    private void showPrevious() {
        currentIndex = (currentIndex - 1 + titles.length) % titles.length;
        updateSlide();
    }
}
