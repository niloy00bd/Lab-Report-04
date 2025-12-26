import javax.swing.*;
import java.awt.*; 
import java.awt.event.*;
import java.util.Random;

public class CircleDraw extends JFrame {
    private JButton drawButton;   
    private JButton clearButton;  
    private JPanel drawingPanel; 
    private int x = -1, y = -1;   
    private int radius = 50;      
    private boolean hasCircle = false;
    private Random random = new Random();

    public CircleDraw() {
        // Window setup
        setTitle("Simple Circle Drawer");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        drawButton = new JButton("Draw Circle");
        clearButton = new JButton("Clear");

        drawingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (hasCircle) {
                    g.setColor(Color.RED);
                    g.fillOval(x, y, radius, radius);
                }
            }
        };

        drawButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int w = drawingPanel.getWidth();
                int h = drawingPanel.getHeight();
                x = random.nextInt(w - radius);
                y = random.nextInt(h - radius);
                hasCircle = true;
                drawingPanel.repaint();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hasCircle = false;
                drawingPanel.repaint();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(drawButton);
        buttonPanel.add(clearButton);

        add(drawingPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CircleDraw().setVisible(true);
            }
        });
    }
}