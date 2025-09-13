import java.awt.Color;
import java.awt.Graphics;
import java.awt.*;

public class HealthPowerUp extends GameObject {

    private Handler handler;
    
    public HealthPowerUp(int x, int y, ID id, Handler handler){
        super(x, y, id);
        this.handler = handler;
        velX = 0;
        velY = 1; // Slow downward movement
    }

    @Override
    public void tick() {
        y += velY;
        
        // Remove if goes off screen
        if (y > Game.HEIGHT) {
            handler.removeObject(this);
        }
        
        // Check collision with player
        for (int i = 0; i < handler.objects.size(); i++) {
            GameObject tmpObject = handler.objects.get(i);
            if (tmpObject.getId() == ID.Player) {
                if (getBounds().intersects(tmpObject.getBounds())) {
                    // Restore health
                    HUD.HEALTH += 25;
                    if (HUD.HEALTH > 100) HUD.HEALTH = 100;
                    
                    // Remove this power-up
                    handler.removeObject(this);
                    break;
                }
            }
        }
    }

    @Override
    public void render(Graphics g) {
        // Draw a green cross for health
        g.setColor(Color.GREEN);
        g.fillRect(x + 6, y, 4, 16);
        g.fillRect(x, y + 6, 16, 4);
        
        g.setColor(Color.WHITE);
        g.drawRect(x + 6, y, 4, 16);
        g.drawRect(x, y + 6, 16, 4);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, 16, 16);
    }
}
