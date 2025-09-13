 

import java.awt.*;
import javax.swing.*;

public class Window extends Canvas {
    private static final long serialVersionUID = -240840600533728354L; 

    public Window (int width, int height, String title, Game game ){
        // Set platform-specific look and feel
        setupLookAndFeel();
        
        JFrame frame = new JFrame(title);

        frame.setPreferredSize(new Dimension(width,height));
        frame.setMaximumSize(new Dimension(width,height));
        frame.setMinimumSize(new Dimension(width,height));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        
        // Platform-specific frame settings
        setupFrameProperties(frame);
        
        frame.add(game);
        frame.setVisible(true);
        game.start();
    }
    
    private void setupLookAndFeel() {
        try {
            // Use system look and feel for better platform integration
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Could not set system look and feel: " + e.getMessage());
        }
    }
    
    private void setupFrameProperties(JFrame frame) {
        String os = System.getProperty("os.name").toLowerCase();
        
        if (os.contains("mac")) {
            // macOS specific settings
            frame.setTitle("Wave Game");
            System.setProperty("apple.awt.application.name", "Wave Game");
        } else if (os.contains("win")) {
            // Windows specific settings
            frame.setTitle("Wave Game - Windows");
        } else {
            // Linux/Unix specific settings
            frame.setTitle("Wave Game - " + System.getProperty("os.name"));
        }
    }
}
