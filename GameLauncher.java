/**
 * Multiplatform Launcher for Wave Game
 * Detects operating system and applies appropriate settings for optimal performance
 */
public class GameLauncher {
    
    public static void main(String[] args) {
        // Detect operating system
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println("Detected OS: " + os);
        
        // Apply OS-specific settings
        if (os.contains("mac") || os.contains("darwin")) {
            setupMacOS();
        } else if (os.contains("win")) {
            setupWindows();
        } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
            setupLinux();
        } else {
            setupGeneric();
        }
        
        // Launch the game
        System.out.println("Starting Wave Game...");
        new Game();
    }
    
    private static void setupMacOS() {
        System.out.println("Configuring for macOS...");
        
        // macOS specific system properties
        System.setProperty("apple.laf.useScreenMenuBar", "true");
        System.setProperty("apple.awt.application.name", "Wave Game");
        System.setProperty("com.apple.mrj.application.apple.menu.about.name", "Wave Game");
        
        // Ensure proper AWT behavior on macOS
        System.setProperty("java.awt.headless", "false");
        
        // Metal rendering for better performance (if available)
        System.setProperty("sun.java2d.metal", "true");
        
        // Enable hardware acceleration
        System.setProperty("sun.java2d.opengl", "true");
    }
    
    private static void setupWindows() {
        System.out.println("Configuring for Windows...");
        
        // Windows specific optimizations
        System.setProperty("sun.java2d.d3d", "true");
        System.setProperty("sun.java2d.ddforcevram", "true");
        
        // Enable hardware acceleration
        System.setProperty("sun.java2d.opengl", "true");
        
        // Better font rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
    }
    
    private static void setupLinux() {
        System.out.println("Configuring for Linux...");
        
        // Linux specific optimizations
        System.setProperty("sun.java2d.opengl", "true");
        System.setProperty("sun.java2d.pmoffscreen", "false");
        
        // Better font rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        
        // X11 optimizations
        System.setProperty("sun.java2d.xrender", "true");
    }
    
    private static void setupGeneric() {
        System.out.println("Configuring for generic platform...");
        
        // Generic optimizations that should work on most platforms
        System.setProperty("sun.java2d.opengl", "true");
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
    }
}
