package drawingapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.function.Consumer;


//DrawingPanel class takes care of all drawing commands
// ıt responds to mouse events and permits the  user to draw different types of shapes
//for example , lines , rectangles and ovals(mouse press-drag-release)
//All shapes drawn so far are recorded on an Arraylist so that they dont dissappear
// even after being repainted.

public class DrawingPanel extends JPanel implements MouseListener, MouseMotionListener {
    public enum ShapeType {LINE, RECTANGLE, OVAL}
    //This list holds all shapes that has been draw entirely by the user.
    private final ArrayList<MyShape> shapes = new ArrayList<>();
    private ShapeType currentType = ShapeType.LINE;
    private Color currentColor = Color.BLACK;
    private int startX, startY;
    private MyShape previewShape;

    private boolean currentFilled = false;
    private Consumer<String> statusCallback;


    public DrawingPanel() {
        setBackground(Color.WHITE);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    // Allows the panel to report status updates (mouse coordinates and active tool) to the UI.
    public void setStatusCallback(Consumer<String> statusCallback) {
        this.statusCallback = statusCallback;
        updateStatusText(-1,-1);// initialize
    }

    public void setCurrentFilled(boolean filled) {
        this.currentFilled = filled;
        updateStatusText(-1,-1);
    }

    public void setCurrentType(ShapeType type) {

        this.currentType = type;
        updateStatusText(-1,-1);
    }

    // This allows the color chooser to reopen with the last chosen color.
    public Color getCurrentColor(){
        return currentColor;
    }

    public void setCurrentColor(Color color) {
        if(color !=null)
        this.currentColor = color;
    }

    public void clearAll(){
        shapes.clear();
        previewShape = null;
        repaint();
    }

    public void undoLast(){
        if(!shapes.isEmpty()){
            shapes.remove(shapes.size()-1);
            repaint();
        }
    }

    private void updateStatusText(int x, int y){
        if(statusCallback == null) return ;

        String tool = currentType.name();
        String fillText = currentFilled ? "Filled" : "Outline";
        String coordText = (x >= 0 && y >= 0) ? ("(" + x + ", " + y + ")") : "( - , - )";
        statusCallback.accept("Mouse: " + coordText + "  Tool: " + tool + " Mode: " + fillText);
    }

    //Saves the current drawing area as a PNG image file.
    public void saveAsImage(File file) throws IOException {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();

        paint(g2);
        g2.dispose();
        ImageIO.write(image, "png", file);

    }

    private MyShape createShape(int x1, int y1, int x2, int y2){
        MyShape shape = null;
        switch(currentType){
            case LINE:
                shape = new MyLine(x1,y1,x2,y2,currentColor,currentFilled);
                break;
            case RECTANGLE:
                shape = new MyRectangle(x1,y1,x2,y2,currentColor,currentFilled);
                break;
            case OVAL:
                shape = new MyOval(x1,y1,x2,y2,currentColor,currentFilled);
                break;
        }
        return shape;
    }

    //shapes already drawn on the list are type.
    //Then, if the user is dragging the mouse right now the preview shape is draw on top.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for(MyShape shape : shapes){
            shape.draw(g);
        }
        if(previewShape != null){
            previewShape.draw(g);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        startX = e.getX();
        startY = e.getY();
        previewShape = createShape(startX, startY, startX, startY);
        repaint();
        updateStatusText(e.getX(), e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if(previewShape != null){
            previewShape.setX2(e.getX());
            previewShape.setY2(e.getY());
            repaint();
            updateStatusText(e.getX(), e.getY());
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if(previewShape != null){
            previewShape.setX2(e.getX());
            previewShape.setY2(e.getY());
            shapes.add(previewShape);
            previewShape = null;
            repaint();
            updateStatusText(e.getX(), e.getY());
        }
    }
    // We do not use these methods in this implementation.
   // However, they must be overridden because the interface requires them.
    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {
        updateStatusText(-1,-1);

    }
    @Override
    public void mouseClicked(MouseEvent e) {

    }
    @Override
    public void mouseMoved(MouseEvent e) {
        updateStatusText(e.getX(), e.getY());

    }


}
