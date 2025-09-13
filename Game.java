import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.event.KeyEvent;
import java.util.Random;


public class Game extends Canvas implements Runnable{

    private static final long serialVersionUID = -1442798787354930462L;
    public static final int WIDTH = 640, HEIGHT = WIDTH / 12 * 9; 
    private Thread thread ;
    private Handler handler;
    private Random r;
    private HUD hud;
    private Spawn spawn;
    private boolean running = false; 
    private boolean paused = false; 

    public Game(){
        handler = new Handler();
        KeyInput keyInput = new KeyInput(handler);
        this.addKeyListener(keyInput);

         new Window(WIDTH, HEIGHT, "Wave", this);
         hud = new HUD();
         spawn = new Spawn(handler, hud);
        r = new  Random();
        
        // Set up input references
        keyInput.setHUD(hud);
        keyInput.setGame(this);
        
        // Add mouse input for pause button
        MouseInput mouseInput = new MouseInput(this, hud);
        this.addMouseListener(mouseInput);
        
        handler.addObject(new Player(WIDTH/2-32, HEIGHT/2-32, ID.Player, handler));
        handler.addObject(new BasicEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.BasicEnemy, handler));
 
        //handler.addObject(new Player(WIDTH/2+64, HEIGHT/2-32, ID.Player2));
        //for(int i = 0; i < 20; i++)
        
    }
	public synchronized void start(){
        thread = new Thread(this);
        thread.start(); 
        running = true;
    }

    public synchronized void stop(){
       try{ 
           thread.join();

           running = false; 
            
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void run(){
        this.requestFocus();
        long lastTime = System.nanoTime();
        double amountOfTicks = 60   ;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;

            while(delta >= 1){
                tick();
                delta--;
            }

            if (running) 
                render();
            frames++;

            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                //System.out.println("FPS: " + frames);
                frames = 0;
            }

            
        }
         stop(); 
    }


    private void tick() {
        if (!hud.isGameOver() && !paused) {
            handler.tick();
            spawn.tick();
        }
        hud.tick(paused); // Pass pause state to HUD
    }
    
    public void togglePause() {
        paused = !paused;
    }
    
    public boolean isPaused() {
        return paused;
    }

    private void render() {
        BufferStrategy bs = this.getBufferStrategy();

        if (bs == null) {
            this.createBufferStrategy(3);
            return;
        }

        Graphics g = bs.getDrawGraphics();

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        
        handler.render(g);
        hud.render(g);
        
        // Enhanced pause overlay
        if (paused && !hud.isGameOver()) {
            // Semi-transparent overlay
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, WIDTH, HEIGHT);
            
            // Pause dialog box
            int boxWidth = 300;
            int boxHeight = 150;
            int boxX = (WIDTH - boxWidth) / 2;
            int boxY = (HEIGHT - boxHeight) / 2;
            
            // Dialog background
            g.setColor(new Color(40, 40, 60));
            g.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);
            
            // Dialog border
            g.setColor(new Color(100, 150, 255));
            g.drawRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);
            g.drawRoundRect(boxX + 2, boxY + 2, boxWidth - 4, boxHeight - 4, 18, 18);
            
            // Pause title
            g.setColor(Color.WHITE);
            g.drawString("GAME PAUSED", boxX + 100, boxY + 40);
            
            // Instructions
            g.setColor(new Color(200, 200, 200));
            g.drawString("Press P to Resume", boxX + 90, boxY + 70);
            g.drawString("Press ESC to Exit", boxX + 95, boxY + 90);
            
            // Decorative pause symbols
            g.setColor(new Color(100, 150, 255));
            g.fillRect(boxX + 40, boxY + 60, 8, 30);
            g.fillRect(boxX + 55, boxY + 60, 8, 30);
            
            g.fillRect(boxX + boxWidth - 70, boxY + 60, 8, 30);
            g.fillRect(boxX + boxWidth - 55, boxY + 60, 8, 30);
        }

        g.dispose();
        bs.show();
    }

    public static int clamp(int var, int min, int max){
        if(var >= max)
            return var = max;
        else if(var <= min)
            return var = min;
        else
            return var;
    }
    
    public void restart() {
        // Clear all objects
        handler.objects.clear();
        
        // Reset HUD
        hud.restart();
        
        // Add back the player and initial enemy
        handler.addObject(new Player(WIDTH/2-32, HEIGHT/2-32, ID.Player, handler));
        handler.addObject(new BasicEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.BasicEnemy, handler));
        
        // Reset spawn
        spawn = new Spawn(handler, hud);
    }
    public static void main(String[] args) {
        new Game();
    }
}