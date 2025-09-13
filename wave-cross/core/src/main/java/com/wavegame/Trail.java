package com.wavegame;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Trail {
    private float x, y;
    private float alpha = 1.0f;
    private static final float FADE_SPEED = 2.0f;
    
    public Trail(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    public void update(float deltaTime) {
        alpha -= FADE_SPEED * deltaTime;
    }
    
    public void render(ShapeRenderer shapeRenderer) {
        if (alpha > 0) {
            shapeRenderer.setColor(1, 1, 1, alpha * 0.5f);
            shapeRenderer.rect(x, y, 4, 4);
        }
    }
    
    public boolean shouldRemove() {
        return alpha <= 0;
    }
}
