package drawingapp;

import java.awt.*;
//MyRectangle represents a rectangle drawn by the user.
//The rectangle is created using two diagonal corner points, which allows flexible mouse dragging in any direction.

public class MyRectangle extends MyShape {

    public MyRectangle(int x1, int y1, int x2, int y2, Color color,boolean filled) {
        super(x1, y1, x2, y2, color,filled);
    }
    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        int x = Math.min(getX1(), getX2());
        int y = Math.min(getY1(), getY2());
        int w = Math.abs(getX1() - getX2());
        int h = Math.abs(getY1() - getY2());
        if(isFilled()) {
            g.fillRect(x, y, w, h);
        }
        else {
            g.drawRect(x, y, w, h);
        }
    }
}
