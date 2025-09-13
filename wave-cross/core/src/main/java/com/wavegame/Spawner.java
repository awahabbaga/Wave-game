package com.wavegame;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class Spawner {
    private long lastEnemySpawn = 0;
    private long lastPowerUpSpawn = 0;
    private static final long ENEMY_SPAWN_INTERVAL = 2000000000L; // 2 seconds in nanoseconds
    private static final long POWERUP_SPAWN_INTERVAL = 10000000000L; // 10 seconds in nanoseconds
    
    public void update(float deltaTime, Array<Enemy> enemies, Array<HealthPowerUp> powerUps) {
        long currentTime = TimeUtils.nanoTime();
        
        // Spawn enemies
        if (currentTime - lastEnemySpawn > ENEMY_SPAWN_INTERVAL) {
            float x = (float) Math.random() * WaveGame.WIDTH;
            float y = (float) Math.random() * WaveGame.HEIGHT;
            enemies.add(new BasicEnemy(x, y));
            lastEnemySpawn = currentTime;
        }
        
        // Spawn power-ups
        if (currentTime - lastPowerUpSpawn > POWERUP_SPAWN_INTERVAL) {
            float x = (float) Math.random() * WaveGame.WIDTH;
            float y = (float) Math.random() * WaveGame.HEIGHT;
            powerUps.add(new HealthPowerUp(x, y));
            lastPowerUpSpawn = currentTime;
        }
    }
}
