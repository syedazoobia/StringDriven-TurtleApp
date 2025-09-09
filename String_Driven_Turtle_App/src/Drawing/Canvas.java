package Drawing;

import Geometry.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import java.awt.Graphics;

public class Canvas extends JPanel {

    private List<Line> cvs_lines = new ArrayList<>();

    public void addLine(Point p1, Point p2) {
        cvs_lines.add(new Line(p1, p2));
        System.out.println("Line from (" + p1.getx() + " , " + p1.gety() +
                           ") to (" + p2.getx() + " , " + p2.gety() + ")");
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Line line : cvs_lines) {
            g.drawLine(line.getStart().getx(), line.getStart().gety(),
                       line.getEnd().getx(), line.getEnd().gety());
        }
    }
}
