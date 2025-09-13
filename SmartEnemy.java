import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class SmartEnemy extends GameObject {

    private Handler handler;
    
    public SmartEnemy(int x, int y, ID id, Handler handler){
        super(x, y, id);
        this.handler = handler;

        velX = 2;
        velY = 2;
    }

    @Override
    public void tick() {
        // Smart enemy follows the player
        GameObject player = null;
        for (int i = 0; i < handler.objects.size(); i++) {
            GameObject tempObject = handler.objects.get(i);
            if (tempObject.getId() == ID.Player) {
                player = tempObject;
                break;
            }
        }
        
        if (player != null) {
            // Move towards player
            float diffX = x - player.getX();
            float diffY = y - player.getY();
            float distance = (float) Math.sqrt(diffX * diffX + diffY * diffY);
            
            if (distance > 0) {
                velX = (int) (-1.5f * diffX / distance);
                velY = (int) (-1.5f * diffY / distance);
            }
        }
        
        x += velX;
        y += velY;
        
        // Keep within bounds
        if(y <= 0 || y >= Game.HEIGHT - 32) velY *= -1;
        if(x <= 0 || x >= Game.WIDTH - 16) velX *= -1;

        // Terrifying blood-red trail with multiple layers for menacing effect
        handler.addObject(new Trail(x, y, ID.Trail, new Color(139, 0, 0), 16, 16, 0.08f, handler)); // Dark red main trail
        handler.addObject(new Trail(x + 2, y + 2, ID.Trail, new Color(255, 50, 50), 12, 12, 0.06f, handler)); // Bright red inner trail
        handler.addObject(new Trail(x + 4, y + 4, ID.Trail, new Color(255, 100, 100), 8, 8, 0.04f, handler)); // Lighter red core
    }

    @Override
    public void render(Graphics g) {
        // Terrifying skull-like design
        
        // Main body - dark crimson with shadow
        g.setColor(new Color(139, 0, 0)); // Dark red
        g.fillOval(x, y, 16, 16);
        
        // Shadow/depth effect
        g.setColor(new Color(80, 0, 0)); // Even darker red
        g.fillArc(x + 2, y + 2, 12, 12, 225, 180);
        
        // Skull face - pale/bone color
        g.setColor(new Color(220, 220, 200)); // Bone white
        g.fillOval(x + 2, y + 2, 12, 12);
        
        // Eye sockets - black and menacing
        g.setColor(Color.BLACK);
        g.fillOval(x + 4, y + 4, 3, 4); // Left eye socket
        g.fillOval(x + 9, y + 4, 3, 4); // Right eye socket
        
        // Glowing red eyes inside sockets
        g.setColor(new Color(255, 50, 50)); // Bright red
        g.fillOval(x + 5, y + 5, 1, 2); // Left eye
        g.fillOval(x + 10, y + 5, 1, 2); // Right eye
        
        // Nasal cavity - triangular and dark
        g.setColor(Color.BLACK);
        int[] noseX = {x + 8, x + 7, x + 9};
        int[] noseY = {y + 8, y + 11, y + 11};
        g.fillPolygon(noseX, noseY, 3);
        
        // Menacing mouth/teeth
        g.setColor(Color.BLACK);
        g.fillRect(x + 6, y + 12, 4, 2); // Mouth
        
        // Individual teeth - small white rectangles
        g.setColor(Color.WHITE);
        g.fillRect(x + 6, y + 12, 1, 2); // Tooth 1
        g.fillRect(x + 7, y + 12, 1, 1); // Tooth 2 (shorter)
        g.fillRect(x + 8, y + 12, 1, 2); // Tooth 3
        g.fillRect(x + 9, y + 12, 1, 1); // Tooth 4 (shorter)
        
        // Cracks in the skull for extra terror
        g.setColor(new Color(100, 100, 80)); // Dark crack color
        g.drawLine(x + 3, y + 6, x + 5, y + 8); // Left crack
        g.drawLine(x + 13, y + 5, x + 11, y + 9); // Right crack
        g.drawLine(x + 8, y + 3, x + 8, y + 6); // Center crack
        
        // Outer glow effect for supernatural appearance
        g.setColor(new Color(139, 0, 0, 100)); // Semi-transparent red
        g.fillOval(x - 1, y - 1, 18, 18);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, 16, 16);
    }
}
