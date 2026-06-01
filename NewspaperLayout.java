import javax.swing.*;
import java.awt.*;

public class NewspaperLayout {

    public static void main(String[] args) {

        
        JFrame frame = new JFrame("Daily Times Newspaper");
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        JLabel title = new JLabel("DAILY TIMES", JLabel.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 36));
        title.setOpaque(true);
        title.setBackground(Color.BLACK);
        title.setForeground(Color.WHITE);
        title.setPreferredSize(new Dimension(900, 80));

        frame.add(title, BorderLayout.NORTH);
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 2, 10, 10));

        JTextArea news1 = new JTextArea(
                "Main News:\n\nGovernment announces new education policy.");
        JTextArea news2 = new JTextArea(
                "Technology:\n\nAI and Java becoming popular among students.");
        JTextArea news3 = new JTextArea(
                "Sports:\n\nNepal wins thrilling cricket match.");
        JTextArea news4 = new JTextArea(
                "Entertainment:\n\nNew movie breaks box office records.");

        JTextArea[] newsArray = {news1, news2, news3, news4};

        for (JTextArea news : newsArray) {
            news.setFont(new Font("Arial", Font.PLAIN, 16));
            news.setLineWrap(true);
            news.setWrapStyleWord(true);
            news.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            centerPanel.add(new JScrollPane(news));
        }

        frame.add(centerPanel, BorderLayout.CENTER);
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new GridLayout(3, 1, 5, 5));

        JButton weather = new JButton("Weather");
        JButton ads = new JButton("Advertisements");
        JButton breaking = new JButton("Breaking News");

        sidePanel.add(weather);
        sidePanel.add(ads);
        sidePanel.add(breaking);

        frame.add(sidePanel, BorderLayout.EAST);

        JLabel footer = new JLabel(
                "Published by Daily Times Pvt. Ltd.", JLabel.CENTER);

        footer.setFont(new Font("Arial", Font.ITALIC, 16));
        footer.setOpaque(true);
        footer.setBackground(Color.LIGHT_GRAY);
        footer.setPreferredSize(new Dimension(900, 40));

        frame.add(footer, BorderLayout.SOUTH);

        
        frame.setVisible(true);
    }
}