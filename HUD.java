import java.awt.Color;
import java.awt.Graphics;

public class HUD {
    public static int HEALTH = 100;
    private int greenValue = 0;
    private int score = 0;
    private int level = 1;
    private boolean gameOver = false;
    private int highScore = 0;

    public void tick(){
        tick(false);
    }
    
    public void tick(boolean isPaused){
        HEALTH = Game.clamp(HEALTH, 0, 100);
        greenValue = Game.clamp(greenValue, 0, 255);

        greenValue = HEALTH *2;
        if (!gameOver && !isPaused) {
            score++;
        }
        
        // Check for game over
        if (HEALTH <= 0) {
            gameOver = true;
            if (score > highScore) {
                highScore = score;
            }
        }
    }

    public void render(Graphics g){
        // Health bar with improved visuals
        g.setColor(Color.BLACK);
        g.fillRect(13, 13, 204, 36);
        g.setColor(Color.DARK_GRAY);
        g.fillRect(15, 15, 200, 32);
        g.setColor(new Color(75, greenValue, 0));
        g.fillRect(15, 15, HEALTH * 2, 32);
        g.setColor(Color.WHITE);
        g.drawRect(15, 15, 200, 32);
        
        // Health text
        g.setColor(Color.WHITE);
        g.drawString("Health: " + HEALTH + "%", 220, 35);

        // Game stats
        g.drawString("Score: "+ score , 10, 64);
        g.drawString("Level: "+ level , 10, 80);
        g.drawString("High Score: "+ highScore, 10, 96);
        g.drawString("Controls: WASD/Arrows | P: Pause | ESC: Exit", 10, Game.HEIGHT - 20);
        
        // Draw pause button in top-right corner
        this.drawPauseButton(g, Game.WIDTH - 60, 15);
        
        // Game over screen
        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, Game.WIDTH, Game.HEIGHT);
            
            g.setColor(Color.RED);
            g.drawString("GAME OVER", Game.WIDTH/2 - 150, Game.HEIGHT/2 - 50);
            
            g.setColor(Color.WHITE);
            g.drawString("Final Score: " + score, Game.WIDTH/2 - 80, Game.HEIGHT/2);
            g.drawString("High Score: " + highScore, Game.WIDTH/2 - 75, Game.HEIGHT/2 + 30);
            g.drawString("Press R to Restart", Game.WIDTH/2 - 90, Game.HEIGHT/2 + 80);
        }
    }
    
    public void score(int score){
        this.score = score;
    }
    public int getScore(){
        return score;
    }

    public void level(int level){
        this.level = level;
    }
    public int getLevel(){
        return level;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public void restart() {
        gameOver = false;
        HEALTH = 100;
        score = 0;
        level = 1;
    }
    
    private void drawPauseButton(Graphics g, int x, int y) {
        // Draw pause button background
        g.setColor(Color.DARK_GRAY);
        g.fillRoundRect(x, y, 40, 25, 5, 5);
        
        // Draw pause symbol (two vertical bars)
        g.setColor(Color.WHITE);
        g.fillRect(x + 10, y + 5, 4, 15);
        g.fillRect(x + 20, y + 5, 4, 15);
        
        // Draw border
        g.setColor(Color.LIGHT_GRAY);
        g.drawRoundRect(x, y, 40, 25, 5, 5);
        
        // Add "P" text below
        g.setColor(Color.WHITE);
        g.drawString("P", x + 18, y + 35);
    }
    
}
