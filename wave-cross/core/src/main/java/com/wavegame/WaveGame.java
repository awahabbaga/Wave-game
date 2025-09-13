package com.wavegame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class WaveGame extends ApplicationAdapter {
    public static final int WIDTH = 640;
    public static final int HEIGHT = 480;
    
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private OrthographicCamera camera;
    
    private GameState gameState;
    private Player player;
    private Array<Enemy> enemies;
    private Array<Trail> trails;
    private Array<HealthPowerUp> powerUps;
    private HUD hud;
    private Spawner spawner;
    
    private boolean paused = false;
    private long lastSpawnTime = 0;
    
    @Override
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, WIDTH, HEIGHT);
        
        gameState = GameState.PLAYING;
        player = new Player(WIDTH/2, HEIGHT/2);
        enemies = new Array<Enemy>();
        trails = new Array<Trail>();
        powerUps = new Array<HealthPowerUp>();
        hud = new HUD();
        spawner = new Spawner();
        
        // Add initial enemy
        enemies.add(new BasicEnemy((float)Math.random() * WIDTH, (float)Math.random() * HEIGHT));
    }
    
    @Override
    public void render() {
        handleInput();
        
        if (!paused && gameState == GameState.PLAYING) {
            update(Gdx.graphics.getDeltaTime());
        }
        
        draw();
    }
    
    private void handleInput() {
        // Pause toggle
        if (Gdx.input.isKeyJustPressed(Input.Keys.P)) {
            paused = !paused;
        }
        
        // Restart on game over
        if (gameState == GameState.GAME_OVER && Gdx.input.isKeyJustPressed(Input.Keys.R)) {
            restart();
        }
        
        // Exit game
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }
    
    private void update(float deltaTime) {
        // Update player
        player.update(deltaTime);
        
        // Update enemies
        for (Enemy enemy : enemies) {
            enemy.update(deltaTime, player.getPosition());
        }
        
        // Update trails
        for (int i = trails.size - 1; i >= 0; i--) {
            Trail trail = trails.get(i);
            trail.update(deltaTime);
            if (trail.shouldRemove()) {
                trails.removeIndex(i);
            }
        }
        
        // Update power-ups
        for (int i = powerUps.size - 1; i >= 0; i--) {
            HealthPowerUp powerUp = powerUps.get(i);
            powerUp.update(deltaTime);
            if (powerUp.shouldRemove()) {
                powerUps.removeIndex(i);
            }
        }
        
        // Collision detection
        checkCollisions();
        
        // Spawn enemies and power-ups
        spawner.update(deltaTime, enemies, powerUps);
        
        // Update HUD
        hud.update(deltaTime, paused);
        
        // Add player trail
        trails.add(new Trail(player.getPosition().x, player.getPosition().y));
        
        // Check game over
        if (hud.getHealth() <= 0) {
            gameState = GameState.GAME_OVER;
        }
    }
    
    private void checkCollisions() {
        // Player vs Enemies
        for (Enemy enemy : enemies) {
            if (player.getBounds().overlaps(enemy.getBounds())) {
                hud.takeDamage(2);
            }
        }
        
        // Player vs Power-ups
        for (int i = powerUps.size - 1; i >= 0; i--) {
            HealthPowerUp powerUp = powerUps.get(i);
            if (player.getBounds().overlaps(powerUp.getBounds())) {
                hud.heal(20);
                powerUps.removeIndex(i);
            }
        }
    }
    
    private void draw() {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);
        
        // Draw trails
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (Trail trail : trails) {
            trail.render(shapeRenderer);
        }
        shapeRenderer.end();
        
        // Draw game objects
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        
        // Draw player
        player.render(shapeRenderer);
        
        // Draw enemies
        for (Enemy enemy : enemies) {
            enemy.render(shapeRenderer);
        }
        
        // Draw power-ups
        for (HealthPowerUp powerUp : powerUps) {
            powerUp.render(shapeRenderer);
        }
        
        shapeRenderer.end();
        
        // Draw HUD
        batch.begin();
        hud.render(batch);
        batch.end();
        
        // Draw pause overlay
        if (paused && gameState == GameState.PLAYING) {
            drawPauseOverlay();
        }
        
        // Draw game over overlay
        if (gameState == GameState.GAME_OVER) {
            drawGameOverOverlay();
        }
    }
    
    private void drawPauseOverlay() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.5f);
        shapeRenderer.rect(0, 0, WIDTH, HEIGHT);
        shapeRenderer.end();
    }
    
    private void drawGameOverOverlay() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.7f);
        shapeRenderer.rect(0, 0, WIDTH, HEIGHT);
        shapeRenderer.end();
    }
    
    private void restart() {
        gameState = GameState.PLAYING;
        paused = false;
        
        player = new Player(WIDTH/2, HEIGHT/2);
        enemies.clear();
        trails.clear();
        powerUps.clear();
        
        enemies.add(new BasicEnemy((float)Math.random() * WIDTH, (float)Math.random() * HEIGHT));
        
        hud.restart();
        spawner = new Spawner();
    }
    
    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
    }
}
