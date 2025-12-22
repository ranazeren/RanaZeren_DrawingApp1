package drawingapp;

import java.awt.*;
// MyOval represents an oval shape drawn inside a bounding rectangle.
//Similar to MyRectangle, it supports dragging in all directions.


public class MyOval extends MyShape {

    public MyOval(int x1, int y1, int x2, int y2, Color color,boolean filled) {

        super(x1, y1, x2, y2,color,filled);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        int x = Math.min(getX1(), getX2());
        int y = Math.min(getY1(), getY2());
        int w = Math.abs(getX1() - getX2());
        int h = Math.abs(getY1() - getY2());
        if(isFilled()) {
            g.fillOval(x, y, w, h);
        }
        else {
            g.drawOval(x, y, w, h);
        }
    }
}
