import java.util.Random;

public class Spawn {
    private Handler handler;
    private Random r = new Random();
    private HUD hud;
    private int scoreKeep = 0;

    public Spawn(Handler handler, HUD hud){
         this.handler = handler;
         this.hud = hud;
        
    }

    public void tick() {
        scoreKeep++;

        if(scoreKeep >= 500){
            scoreKeep = 0;
             hud.level(hud.getLevel() + 1);

            // Progressive difficulty with different enemy types
            if(hud.getLevel() <= 2) {
                handler.addObject(new BasicEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.BasicEnemy, handler));
            } else if(hud.getLevel() <= 5) {
                handler.addObject(new FastEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.FastEnemy, handler));
            } else if(hud.getLevel() <= 8) {
                // Mix of enemies
                int enemyType = r.nextInt(3);
                if (enemyType == 0) {
                    handler.addObject(new BasicEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.BasicEnemy, handler));
                } else if (enemyType == 1) {
                    handler.addObject(new FastEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.FastEnemy, handler));
                } else {
                    handler.addObject(new SmartEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.SmartEnemy, handler));
                }
            } else {
                // High levels: mostly smart enemies
                int enemyType = r.nextInt(2);
                if (enemyType == 0) {
                    handler.addObject(new SmartEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.SmartEnemy, handler));
                } else {
                    handler.addObject(new FastEnemy(r.nextInt(Game.WIDTH), r.nextInt(Game.HEIGHT), ID.FastEnemy, handler));
                }
            }
        }
        
        // Spawn power-ups occasionally
        if (scoreKeep % 200 == 0 && r.nextInt(10) < 3) { // 30% chance every 200 ticks
            handler.addObject(new HealthPowerUp(r.nextInt(Game.WIDTH - 20), -20, ID.HealthPowerUp, handler));
        }
 
    }
}
