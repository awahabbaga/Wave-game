package com.wavegame;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class Enemy {
    protected static final float SIZE = 16f;
    
    protected Vector2 position;
    protected Vector2 velocity;
    protected Rectangle bounds;
    protected float speed;
    
    public Enemy(float x, float y, float speed) {
        this.position = new Vector2(x, y);
        this.velocity = new Vector2();
        this.bounds = new Rectangle(x, y, SIZE, SIZE);
        this.speed = speed;
    }
    
    public abstract void update(float deltaTime, Vector2 playerPosition);
    public abstract void render(ShapeRenderer shapeRenderer);
    
    protected void updateBounds() {
        bounds.setPosition(position.x, position.y);
    }
    
    public Rectangle getBounds() {
        return bounds;
    }
    
    public Vector2 getPosition() {
        return position;
    }
}
