package com.wavegame;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class BasicEnemy extends Enemy {
    
    public BasicEnemy(float x, float y) {
        super(x, y, 100f);
    }
    
    @Override
    public void update(float deltaTime, Vector2 playerPosition) {
        // Move towards player
        velocity.set(playerPosition).sub(position).nor().scl(speed);
        position.add(velocity.x * deltaTime, velocity.y * deltaTime);
        
        // Keep on screen
        if (position.x < 0) position.x = 0;
        if (position.x > WaveGame.WIDTH - SIZE) position.x = WaveGame.WIDTH - SIZE;
        if (position.y < 0) position.y = 0;
        if (position.y > WaveGame.HEIGHT - SIZE) position.y = WaveGame.HEIGHT - SIZE;
        
        updateBounds();
    }
    
    @Override
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(1, 0, 0, 1); // Red
        shapeRenderer.rect(position.x, position.y, SIZE, SIZE);
    }
}
