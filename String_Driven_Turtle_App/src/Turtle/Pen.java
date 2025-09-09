package Turtle;

import Drawing.Canvas;
import Geometry.Point;

public class Pen {
    private Point position;
    private Canvas cvs;

    public Pen(Canvas cvs) {
        this.cvs = cvs;
        this.position = new Point(0, 0);
    }

    public Pen(Canvas cvs, Point start) {
        this.cvs = cvs;
        this.position = new Point(start);
    }

    public void moveTo(Point z) {
        this.position = new Point(z);
        System.out.println("PEN MOVE TO: " + z);
    }

    public void lineTo(Point z) {
        System.out.println("Drawing line from " + position + " to " + z);
        Point startcopy = new Point(position.getx(), position.gety());
        Point endcopy = new Point(z.getx(), z.gety());
        cvs.addLine(startcopy, endcopy);
        position.set(z.getx(), z.gety());
    }

    public void setPosition(Point p) {
        this.position = new Point(p);
    }
    
    public Point getPosition() {
        return this.position;
    }
    
    @Override
    public String toString(){
       return "Pen is at (" + position.getx() + "," + position.gety() + ")";
    }
}
