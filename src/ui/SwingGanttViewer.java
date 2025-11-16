package ui;

import model.ExecutionSlice;

import javax.swing.*;
import java.awt.Color;
import java.awt.Graphics;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;


public class SwingGanttViewer extends JFrame {

    private List<ExecutionSlice> slices;

    public SwingGanttViewer(List<ExecutionSlice> slices) {
        this.slices = slices;

        setTitle("Gantt Chart Viewer");
        setSize(900, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        add(new GanttPanel());
        setVisible(true);
    }

    class GanttPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (slices == null || slices.isEmpty()) {
                g.drawString("No slices to display!", 20, 20);
                return;
            }

            // Build color map for PIDs
            Map<String, Color> colors = new HashMap<>();
            Random rand = new Random();
            for (ExecutionSlice s : slices) {
                colors.putIfAbsent(s.getPid(),
                        new Color(rand.nextInt(200), rand.nextInt(200), rand.nextInt(200)));
            }

            int xStart = 50;   // left margin
            int yStart = 80;   // vertical center of Gantt bars
            int height = 40;   // bar thickness
            int scale = 20;    // pixels per time unit

            // Draw time axis
            g.setColor(Color.BLACK);
            g.drawString("Gantt Chart Timeline:", 20, 30);

            // Draw every slice
            for (ExecutionSlice s : slices) {
                int x = xStart + s.getStart() * scale;
                int width = (s.getEnd() - s.getStart()) * scale;

                g.setColor(colors.get(s.getPid()));
                g.fillRect(x, yStart, width, height);

                g.setColor(Color.BLACK);
                g.drawRect(x, yStart, width, height);
                g.drawString(s.getPid(), x + width / 2 - 10, yStart + 25);
            }

            // Draw time markers below the bar
            g.setColor(Color.BLACK);
            int maxEnd = slices.stream().mapToInt(ExecutionSlice::getEnd).max().orElse(0);

            for (int t = 0; t <= maxEnd; t++) {
                int x = xStart + t * scale;
                g.drawLine(x, yStart + height, x, yStart + height + 10);
                g.drawString(String.valueOf(t), x - 3, yStart + height + 25);
            }
        }
    }
}
