package drawingapp;

import java.awt.*;
// MyLine represents a straight line drawn between two points.
// This class extends MyShape and implements the draw method specifically for line drawing.

public class MyLine extends MyShape {

    public MyLine(int x1, int y1, int x2, int y2, Color color,boolean filled) {

        super(x1, y1, x2, y2,color,filled);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.drawLine(getX1(), getY1(), getX2(), getY2());
    }
}
