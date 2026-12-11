import javax.swing.*;
import java.awt.*;

public class PhoneTrackerGUI extends JFrame {

    JTextField[] days = new JTextField[7];
    JLabel result = new JLabel("Average: --", JLabel.CENTER);
    JLabel level = new JLabel("Level: --", JLabel.CENTER);

    public PhoneTrackerGUI() {

        setTitle("Phone Usage Tracker");
        setSize(600, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("PHONE USAGE TRACKER", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Daily Hours"));

        for (int i = 0; i < 7; i++) {
            panel.add(new JLabel("Day " + (i + 1)));
            days[i] = new JTextField();
            panel.add(days[i]);
        }

        JButton calculate = new JButton("Calculate");
        JButton reset = new JButton("Reset");

        JPanel buttons = new JPanel();
        buttons.add(calculate);
        buttons.add(reset);

        result.setFont(new Font("Arial", Font.BOLD, 16));
        level.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel report = new JPanel(new GridLayout(2, 1));
        report.add(result);
        report.add(level);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(panel, BorderLayout.NORTH);
        center.add(buttons, BorderLayout.CENTER);
        center.add(report, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        // Bar chart (only draws after Calculate is pressed)
        JPanel chart = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                for (int i = 0; i < 7; i++) {
                    try {
                        double h = Double.parseDouble(days[i].getText());
                        int bar = (int) (h * 6);          // 24 hours = 144 pixels
                        int x = 25 + i * 75;
                        int y = getHeight() - bar - 30;

                        g.setColor(Color.BLUE);
                        g.fillRect(x, y, 40, bar);

                        g.setColor(Color.BLACK);
                        g.drawString(h + "h", x, y - 3);
                        g.drawString("D" + (i + 1), x, getHeight() - 10);

                    } catch (Exception e) {
                        // Ignore empty fields
                    }
                }
            }
        };

        chart.setPreferredSize(new Dimension(600, 200));   // needed, or the chart is invisible
        chart.setBorder(BorderFactory.createTitledBorder("Weekly Chart"));
        add(chart, BorderLayout.SOUTH);

        calculate.addActionListener(e -> {

            double total = 0;

            try {
                for (int i = 0; i < 7; i++) {
                    double h = Double.parseDouble(days[i].getText());

                    if (h < 0 || h > 24) {
                        JOptionPane.showMessageDialog(this,
                            "Hours must be between 0 and 24!");
                        return;
                    }

                    total += h;
                }

                double avg = total / 7;

                result.setText(String.format("Average: %.2f hours", avg));

                if (avg < 2) {
                    level.setText("Level: LOW - Good job!");
                    level.setForeground(new Color(0, 150, 0));
                } else if (avg < 5) {
                    level.setText("Level: MEDIUM - Try to reduce screen time.");
                    level.setForeground(Color.ORANGE);
                } else {
                    level.setText("Level: HIGH - Take breaks, go offline.");
                    level.setForeground(Color.RED);
                }

                chart.repaint();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid numbers for all 7 days!");
            }
        });

        reset.addActionListener(e -> {
            for (JTextField field : days) {
                field.setText("");
            }

            result.setText("Average: --");
            level.setText("Level: --");
            level.setForeground(Color.BLACK);
            chart.repaint();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new PhoneTrackerGUI();
    }
}
