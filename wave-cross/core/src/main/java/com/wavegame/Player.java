package com.wavegame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Player {
    private static final float SPEED = 300f;
    private static final float SIZE = 32f;
    
    private Vector2 position;
    private Vector2 velocity;
    private Rectangle bounds;
    
    public Player(float x, float y) {
        position = new Vector2(x, y);
        velocity = new Vector2();
        bounds = new Rectangle(x, y, SIZE, SIZE);
    }
    
    public void update(float deltaTime) {
        handleInput();
        
        // Update position
        position.add(velocity.x * deltaTime, velocity.y * deltaTime);
        
        // Keep player on screen
        if (position.x < 0) position.x = 0;
        if (position.x > WaveGame.WIDTH - SIZE) position.x = WaveGame.WIDTH - SIZE;
        if (position.y < 0) position.y = 0;
        if (position.y > WaveGame.HEIGHT - SIZE) position.y = WaveGame.HEIGHT - SIZE;
        
        // Update bounds
        bounds.setPosition(position.x, position.y);
    }
    
    private void handleInput() {
        velocity.set(0, 0);
        
        // WASD or Arrow key movement
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) {
            velocity.y = SPEED;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            velocity.y = -SPEED;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            velocity.x = -SPEED;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            velocity.x = SPEED;
        }
        
        // Normalize diagonal movement
        if (velocity.x != 0 && velocity.y != 0) {
            velocity.scl(0.707f); // 1/sqrt(2)
        }
    }
    
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(1, 1, 1, 1); // White
        shapeRenderer.rect(position.x, position.y, SIZE, SIZE);
    }
    
    public Vector2 getPosition() {
        return position;
    }
    
    public Rectangle getBounds() {
        return bounds;
    }
}
