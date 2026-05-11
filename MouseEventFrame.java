import java.awt.*;
import java.awt.event.*;

public class MouseEventFrame extends Frame implements MouseListener {
    private Label statusLabel;

    public MouseEventFrame() {
        // Set frame properties
        setTitle("Mouse Event Frame");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setBackground(Color.LIGHT_GRAY);
        setLayout(new FlowLayout());

        // Create a label to display status
        statusLabel = new Label("Move your mouse here to see events");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(statusLabel);

        // Add this frame as a MouseListener
        addMouseListener(this);

        // Handle window close button
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // Set frame to visible
        setVisible(true);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // Display message when mouse enters
        statusLabel.setText("Mouse ENTERED the frame");
        System.out.println("Mouse Entered at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // Keep frame visible but display exit message
        statusLabel.setText("Mouse EXITED the frame");
        System.out.println("Mouse Exited at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        statusLabel.setText("Mouse CLICKED at (" + e.getX() + ", " + e.getY() + ")");
        System.out.println("Mouse Clicked - Button: " + e.getButton() + 
                         ", Click Count: " + e.getClickCount());
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // Not used but required by MouseListener interface
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // Not used but required by MouseListener interface
    }

    public static void main(String[] args) {
        MouseEventFrame frame = new MouseEventFrame();
        System.out.println("Frame is visible. Move your mouse and interact with it!");
    }
}
