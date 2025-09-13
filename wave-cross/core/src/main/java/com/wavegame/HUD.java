package com.wavegame;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD {
    private int health = 100;
    private int score = 0;
    private int level = 1;
    
    public void update(float deltaTime, boolean isPaused) {
        if (!isPaused) {
            score++;
        }
    }
    
    public void render(SpriteBatch batch) {
        // This will be implemented with proper font rendering later
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }
    
    public void heal(int amount) {
        health += amount;
        if (health > 100) health = 100;
    }
    
    public void restart() {
        health = 100;
        score = 0;
        level = 1;
    }
    
    public int getHealth() {
        return health;
    }
    
    public int getScore() {
        return score;
    }
}
