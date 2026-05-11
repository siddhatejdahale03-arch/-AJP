import java.awt.*;
import java.awt.event.*;

public class MouseEventFrame extends Frame implements MouseListener {
    
    private Label statusLabel;
    private boolean isFrameVisible;
    
    public MouseEventFrame() {
        // Set frame properties
        setTitle("Mouse Event Frame");
        setSize(400, 300);
        setLayout(new FlowLayout());
        
        // Initially frame is not visible
        isFrameVisible = false;
        
        // Create status label
        statusLabel = new Label("Move mouse here to make frame visible");
        statusLabel.setBackground(Color.LIGHT_GRAY);
        statusLabel.setForeground(Color.BLACK);
        add(statusLabel);
        
        // Add mouse listener to frame
        addMouseListener(this);
        
        // Add window listener to handle close button
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        
        // Initially set frame invisible
        setVisible(false);
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {
        // Make frame visible when mouse enters
        if (!isFrameVisible) {
            setVisible(true);
            isFrameVisible = true;
            statusLabel.setText("Frame is now VISIBLE! (Mouse Entered)");
            System.out.println("Mouse Entered - Frame is now visible");
        }
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        // Hide frame when mouse exits
        if (isFrameVisible) {
            setVisible(false);
            isFrameVisible = false;
            System.out.println("Mouse Exited - Frame is now invisible");
        }
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        statusLabel.setText("Mouse Clicked! Coordinates: (" + e.getX() + ", " + e.getY() + ")");
        System.out.println("Mouse Clicked at: (" + e.getX() + ", " + e.getY() + ")");
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        // Not required but must be implemented
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        // Not required but must be implemented
    }
    
    public static void main(String[] args) {
        MouseEventFrame frame = new MouseEventFrame();
        // Initially position frame in center of screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - frame.getWidth()) / 2;
        int y = (screenSize.height - frame.getHeight()) / 2;
        frame.setLocation(x, y);
        
        // Make frame visible for testing
        frame.setVisible(true);
    }
}
