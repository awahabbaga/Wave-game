import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseInput extends MouseAdapter {
    private Game game;
    private HUD hud;
    
    public MouseInput(Game game, HUD hud) {
        this.game = game;
        this.hud = hud;
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        
        // Check if clicked on pause button (top-right corner)
        int pauseButtonX = Game.WIDTH - 60;
        int pauseButtonY = 15;
        int pauseButtonWidth = 40;
        int pauseButtonHeight = 25;
        
        if (mouseX >= pauseButtonX && mouseX <= pauseButtonX + pauseButtonWidth &&
            mouseY >= pauseButtonY && mouseY <= pauseButtonY + pauseButtonHeight) {
            
            // Only allow pause/unpause when game is not over
            if (!hud.isGameOver()) {
                game.togglePause();
            }
        }
    }
}
