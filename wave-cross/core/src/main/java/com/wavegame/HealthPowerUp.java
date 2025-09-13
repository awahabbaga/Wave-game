package com.wavegame;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class HealthPowerUp {
    private float x, y;
    private static final float SIZE = 12f;
    private Rectangle bounds;
    private float timer = 0;
    
    public HealthPowerUp(float x, float y) {
        this.x = x;
        this.y = y;
        this.bounds = new Rectangle(x, y, SIZE, SIZE);
    }
    
    public void update(float deltaTime) {
        timer += deltaTime;
    }
    
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(0, 1, 0, 1); // Green
        shapeRenderer.rect(x, y, SIZE, SIZE);
    }
    
    public boolean shouldRemove() {
        return timer > 10; // Remove after 10 seconds
    }
    
    public Rectangle getBounds() {
        return bounds;
    }
}
