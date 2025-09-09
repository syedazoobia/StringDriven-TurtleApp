package Turtle;

import Drawing.Canvas;
import Geometry.Point;

public class Turtle {
    private Pen pen;
    private double angle;

    public Turtle(Point start, double angle, Canvas c) {
        this.pen = new Pen(c, start);
        this.angle = angle;
    }

    public void forward(int dist) {
        int newX = (int) (pen.getPosition().getx() + dist * Math.cos(Math.toRadians(angle)));
        int newY = (int) (pen.getPosition().gety() + dist * Math.sin(Math.toRadians(angle)));
        pen.lineTo(new Point(newX, newY));
    }

    public void turnRight(int deg) {
        angle += deg;
    }

    public void turnLeft(int deg) {
        angle -= deg;
    }
}
