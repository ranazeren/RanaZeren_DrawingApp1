package drawingapp;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

// The DrawingFrame class represents the main window of the drawing application.
//It is responsible for creating the graphical user interface, including uttons, color selection, shape selection, and the drawing panel.

public class DrawingFrame extends JFrame {
    private final DrawingPanel drawingPanel = new DrawingPanel();
    private final JLabel statusLabel = new JLabel("Ready");

    public DrawingFrame() {
        super("Simple Drawing App");
        setLayout(new BorderLayout());
        add(buildControlPanel(),BorderLayout.NORTH);
        add(drawingPanel,BorderLayout.CENTER);
        add(statusLabel,BorderLayout.SOUTH);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5,9,5,9));
        drawingPanel.setStatusCallback(statusLabel :: setText);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel buildControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        String[] shapes = {"Line", "Rectangle", "Oval"};
        JComboBox<String> shapeBox = new JComboBox<>(shapes);
        shapeBox.addActionListener(e -> {
            int idx = shapeBox.getSelectedIndex();
            if (idx == 0) {
                drawingPanel.setCurrentType(DrawingPanel.ShapeType.LINE);
            }
            else if (idx == 1) {
                drawingPanel.setCurrentType(DrawingPanel.ShapeType.RECTANGLE);
            }
            else{
                drawingPanel.setCurrentType(DrawingPanel.ShapeType.OVAL);
            }
        });

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Drawing File");
            fileChooser.setSelectedFile(new File("drawing.png"));

            int returnVal = fileChooser.showSaveDialog(this);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();

                if(!file.getName().toLowerCase().endsWith(".png")) {
                    file = new File(file.getAbsolutePath() + ".png");
                }
                try {
                    drawingPanel.saveAsImage(file);
                    JOptionPane.showMessageDialog(this, "Saved successfully:\n" + file.getAbsolutePath(), "Save PNG", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save image:\n" + ex.getMessage(), "Save PNG Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton colorButton = new JButton("Color");
        colorButton.addActionListener(e -> {
            // Opens the color chooser using the previously selected color as default.
            Color chosen = JColorChooser.showDialog(this,"Choose Color",drawingPanel.getCurrentColor());
            drawingPanel.setCurrentColor(chosen);
        });

        //A toggle button is used to switch between outline and filled rendering modes, allowing the user to clearly control the current drawing state.
        JToggleButton filledButton = new JToggleButton("Filled");
        filledButton.addActionListener(e -> drawingPanel.setCurrentFilled(filledButton.isSelected()));

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> drawingPanel.clearAll());

        JButton undoButton = new JButton("Undo");
        undoButton.addActionListener(e -> drawingPanel.undoLast());

        panel.add(new JLabel("Shape:"));
        panel.add(shapeBox);
        panel.add(colorButton);
        panel.add(filledButton);
        panel.add(clearButton);
        panel.add(undoButton);
        panel.add(saveButton);
        return panel;


    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DrawingFrame::new);
    }
}
