import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

class PointPlotter extends JPanel {

    private List<Point> points;

    public PointPlotter(List<Point> points) {
        this.points = points;
        setPreferredSize(new Dimension(200, 200));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);

        for (Point p : points) {
            g.fillOval(p.x - 2, p.y - 2, 4, 4); // Draw small red dots
        }
    }

    public static void main(String[] args) {
        // Generate 100 random points
        Random rand = new Random();
        List<Point> randomPoints = new ArrayList<>();
        int width = 500, height = 500;

        for (int i = 0; i < 3000; i++) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            randomPoints.add(new Point(x, y));
        }

        JFrame frame = new JFrame("100 Random Points");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new PointPlotter(randomPoints));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
