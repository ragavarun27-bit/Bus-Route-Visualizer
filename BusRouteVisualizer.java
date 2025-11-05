package ragav;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class BusRouteVisualizer extends JFrame {
    private java.util.List<BusStop> stops;

    public BusRouteVisualizer() {
        setTitle("Bus Route Visualizer");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create bus stops (name, x, y, time)
        stops = new ArrayList<>();
        stops.add(new BusStop("Central Station", 50, 150, "08:00 AM"));
        stops.add(new BusStop("Main Street", 150, 120, "08:10 AM"));
        stops.add(new BusStop("City Mall", 250, 100, "08:20 AM"));
        stops.add(new BusStop("Tech Park", 350, 140, "08:35 AM"));
        stops.add(new BusStop("Airport", 480, 180, "09:00 AM"));
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // Draw title
        g.setColor(Color.BLUE);
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.drawString("BUS ROUTE VISUALIZER", 200, 70);

        // Draw lines connecting stops
        g.setColor(Color.GRAY);
        for (int i = 0; i < stops.size() - 1; i++) {
            BusStop a = stops.get(i);
            BusStop b = stops.get(i + 1);
            g.drawLine(a.getX(), a.getY(), b.getX(), b.getY());
        }

        // Draw bus stops with labels and times
        for (BusStop stop : stops) {
            g.setColor(Color.RED);
            g.fillOval(stop.getX() - 5, stop.getY() - 5, 10, 10);

            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString(stop.getName(), stop.getX() - 25, stop.getY() - 10);
            g.drawString(stop.getArrivalTime(), stop.getX() - 20, stop.getY() + 25);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BusRouteVisualizer().setVisible(true);
        });
    }
}