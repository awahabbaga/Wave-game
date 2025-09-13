import java.awt.Color;
import java.awt.*;
import java.util.Random; 


public class Player extends GameObject{
    Random r = new Random();
    Handler handler;
    public Player(int x,int y, ID id, Handler handler){
        super(x,y,id);
        this.handler = handler;

       // velX = r.nextInt(5) + 1;
        //velY = r.nextInt(5);
    }

    

    public void tick(){
        x += velX;
        y += velY;

        x = Game.clamp(x, 0, Game.WIDTH - 37);
        y = Game.clamp(y, 0, Game.HEIGHT - 60);

        // Enhanced trail effect - multiple colored trails for the spaceship
        handler.addObject(new Trail(x + 16, y + 16, ID.Trail, new Color(135, 180, 255), 8, 8, 0.15f, handler)); // Blue core trail
        handler.addObject(new Trail(x + 13, y + 13, ID.Trail, new Color(255, 255, 100), 6, 6, 0.1f, handler));  // Yellow energy trail
        
        collision();
    }

    private void collision(){
        for (int i = 0; i < handler.objects.size(); i++) {
            GameObject tmpObject = handler.objects.get(i);

            if (tmpObject.getId() == ID.BasicEnemy || tmpObject.getId() == ID.FastEnemy || tmpObject.getId() == ID.SmartEnemy) {
                
                if (getBounds().intersects(tmpObject.getBounds())) {
                    //Collision code
                    HUD.HEALTH -= 2;
                }
            }
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, 32, 32);
    }

    public void render(Graphics g) {
        // Draw a cool spaceship-like player
        
        // Main body (gradient effect with multiple rectangles)
        g.setColor(new Color(70, 130, 255)); // Bright blue
        g.fillRoundRect(x + 4, y + 4, 24, 24, 8, 8);
        
        // Inner glow
        g.setColor(new Color(135, 180, 255)); // Lighter blue
        g.fillRoundRect(x + 6, y + 6, 20, 20, 6, 6);
        
        // Core
        g.setColor(new Color(200, 220, 255)); // Very light blue
        g.fillRoundRect(x + 10, y + 10, 12, 12, 4, 4);
        
        // Engine thrusters (4 corners)
        g.setColor(new Color(255, 100, 100)); // Red thrusters
        g.fillOval(x + 2, y + 2, 6, 6);     // Top-left
        g.fillOval(x + 24, y + 2, 6, 6);    // Top-right
        g.fillOval(x + 2, y + 24, 6, 6);    // Bottom-left
        g.fillOval(x + 24, y + 24, 6, 6);   // Bottom-right
        
        // Center energy core
        g.setColor(new Color(255, 255, 100)); // Bright yellow
        g.fillOval(x + 13, y + 13, 6, 6);
        
        // Outer border
        g.setColor(new Color(50, 50, 150)); // Dark blue border
        g.drawRoundRect(x + 4, y + 4, 24, 24, 8, 8);
        g.drawRoundRect(x + 6, y + 6, 20, 20, 6, 6);
    }
}
