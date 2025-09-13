// Wave Game - Web Version
// JavaScript port of the original Java Wave game

class Game {
    constructor() {
        this.canvas = document.getElementById('gameCanvas');
        this.ctx = this.canvas.getContext('2d');
        this.width = 640;
        this.height = 480;
        
        console.log('Canvas:', this.canvas);
        console.log('Context:', this.ctx);
        
        // Game state
        this.gameState = 'playing'; // playing, paused, gameOver
        this.score = 0;
        this.level = 1;
        this.health = 100;
        this.highScore = parseInt(localStorage.getItem('waveGameHighScore')) || 0;
        
        // Game objects
        this.player = new Player(this.width / 2, this.height / 2);
        this.enemies = [new BasicEnemy(Math.random() * this.width, Math.random() * this.height)];
        this.trails = [];
        this.powerUps = [];
        
        console.log('Player:', this.player);
        console.log('Enemies:', this.enemies);
        
        // Timing
        this.lastTime = 0;
        this.lastEnemySpawn = 0;
        this.lastPowerUpSpawn = 0;
        this.scoreTimer = 0;
        
        // Input
        this.keys = {};
        this.setupInput();
        this.setupTouchControls();
        this.setupMobileDetection();
        
        // Start game loop
        this.gameLoop();
        
        // Update HUD
        this.updateHUD();
        
        console.log('Game initialized successfully');
    }
    
    setupInput() {
        document.addEventListener('keydown', (e) => {
            this.keys[e.code] = true;
            
            // Handle special keys
            if (e.code === 'KeyP') {
                this.togglePause();
            } else if (e.code === 'KeyR' && this.gameState === 'gameOver') {
                this.restart();
            } else if (e.code === 'Escape') {
                if (this.gameState === 'playing') {
                    this.togglePause();
                }
            }
        });
        
        document.addEventListener('keyup', (e) => {
            this.keys[e.code] = false;
        });
    }
    
    setupMobileDetection() {
        // Detect if on mobile device
        const isMobile = /Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(navigator.userAgent) || 
                         window.innerWidth <= 768;
        
        if (isMobile) {
            document.querySelector('.mobile-controls').style.display = 'flex';
            document.querySelector('.desktop-controls').style.display = 'none';
            document.querySelector('.mobile-controls-text').style.display = 'inline';
        }
    }
    
    setupTouchControls() {
        // Virtual joystick
        this.joystick = {
            element: document.getElementById('joystick'),
            thumb: document.getElementById('joystickThumb'),
            active: false,
            centerX: 0,
            centerY: 0,
            currentX: 0,
            currentY: 0,
            maxDistance: 40
        };
        
        // Touch movement values
        this.touchMovement = { x: 0, y: 0 };
        
        // Initialize joystick
        this.initJoystick();
        
        // Touch buttons
        document.getElementById('pauseBtn').addEventListener('touchstart', (e) => {
            e.preventDefault();
            this.togglePause();
        });
        
        document.getElementById('restartBtn').addEventListener('touchstart', (e) => {
            e.preventDefault();
            if (this.gameState === 'gameOver') {
                this.restart();
            }
        });
        
        // Alternative: Swipe controls on canvas
        this.setupSwipeControls();
    }
    
    initJoystick() {
        const joystick = this.joystick;
        
        // Get joystick center position
        const updateCenter = () => {
            const rect = joystick.element.getBoundingClientRect();
            joystick.centerX = rect.left + rect.width / 2;
            joystick.centerY = rect.top + rect.height / 2;
        };
        
        updateCenter();
        window.addEventListener('resize', updateCenter);
        
        // Touch events
        joystick.element.addEventListener('touchstart', (e) => {
            e.preventDefault();
            joystick.active = true;
            updateCenter();
            this.updateJoystick(e.touches[0]);
        });
        
        document.addEventListener('touchmove', (e) => {
            if (joystick.active) {
                e.preventDefault();
                this.updateJoystick(e.touches[0]);
            }
        });
        
        document.addEventListener('touchend', (e) => {
            if (joystick.active) {
                joystick.active = false;
                this.resetJoystick();
            }
        });
    }
    
    updateJoystick(touch) {
        const joystick = this.joystick;
        
        // Calculate distance from center
        const deltaX = touch.clientX - joystick.centerX;
        const deltaY = touch.clientY - joystick.centerY;
        const distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        
        // Limit to max distance
        let x = deltaX;
        let y = deltaY;
        
        if (distance > joystick.maxDistance) {
            x = (deltaX / distance) * joystick.maxDistance;
            y = (deltaY / distance) * joystick.maxDistance;
        }
        
        // Update thumb position
        joystick.thumb.style.transform = `translate(calc(-50% + ${x}px), calc(-50% + ${y}px))`;
        
        // Update movement values (normalized -1 to 1)
        this.touchMovement.x = x / joystick.maxDistance;
        this.touchMovement.y = -y / joystick.maxDistance; // Invert Y for game coordinates
    }
    
    resetJoystick() {
        this.joystick.thumb.style.transform = 'translate(-50%, -50%)';
        this.touchMovement.x = 0;
        this.touchMovement.y = 0;
    }
    
    setupSwipeControls() {
        // Alternative touch controls: tap to move in that direction
        const touchOverlay = document.getElementById('touchOverlay');
        let touchStartTime = 0;
        
        touchOverlay.addEventListener('touchstart', (e) => {
            touchStartTime = Date.now();
        });
        
        touchOverlay.addEventListener('touchend', (e) => {
            const touchDuration = Date.now() - touchStartTime;
            
            // Quick tap for pause (less than 200ms)
            if (touchDuration < 200) {
                const rect = this.canvas.getBoundingClientRect();
                const touch = e.changedTouches[0];
                const x = touch.clientX - rect.left;
                const y = touch.clientY - rect.top;
                
                // If tap is in upper area, pause
                if (y < rect.height * 0.2) {
                    this.togglePause();
                }
            }
        });
    }
    
    gameLoop() {
        const currentTime = performance.now();
        const deltaTime = (currentTime - this.lastTime) / 1000;
        this.lastTime = currentTime;
        
        if (this.gameState === 'playing') {
            this.update(deltaTime, currentTime);
        }
        
        this.render();
        requestAnimationFrame(() => this.gameLoop());
    }
    
    update(deltaTime, currentTime) {
        // Update player
        this.player.update(deltaTime, this.keys, this.touchMovement);
        
        // Keep player on screen
        this.player.x = Math.max(0, Math.min(this.width - this.player.size, this.player.x));
        this.player.y = Math.max(0, Math.min(this.height - this.player.size, this.player.y));
        
        // Update enemies
        this.enemies.forEach(enemy => {
            enemy.update(deltaTime, this.player);
        });
        
        // Update trails
        this.trails = this.trails.filter(trail => {
            trail.update(deltaTime);
            return trail.alpha > 0;
        });
        
        // Update power-ups
        this.powerUps = this.powerUps.filter(powerUp => {
            powerUp.update(deltaTime);
            return powerUp.timer < 10; // Remove after 10 seconds
        });
        
        // Add player trail
        this.trails.push(new Trail(this.player.x + this.player.size/2, this.player.y + this.player.size/2));
        
        // Collision detection
        this.checkCollisions();
        
        // Spawn enemies and power-ups
        this.handleSpawning(currentTime);
        
        // Update score
        this.scoreTimer += deltaTime;
        if (this.scoreTimer >= 0.016) { // ~60 FPS equivalent
            this.score++;
            this.scoreTimer = 0;
        }
        
        // Update level
        this.level = Math.floor(this.score / 1000) + 1;
        
        // Check game over
        if (this.health <= 0) {
            this.gameOver();
        }
        
        this.updateHUD();
    }
    
    checkCollisions() {
        // Player vs Enemies
        this.enemies.forEach(enemy => {
            if (this.isColliding(this.player, enemy)) {
                this.health -= 2;
                if (this.health < 0) this.health = 0;
            }
        });
        
        // Player vs Power-ups
        this.powerUps = this.powerUps.filter(powerUp => {
            if (this.isColliding(this.player, powerUp)) {
                this.health += 20;
                if (this.health > 100) this.health = 100;
                return false; // Remove power-up
            }
            return true;
        });
    }
    
    isColliding(obj1, obj2) {
        return obj1.x < obj2.x + obj2.size &&
               obj1.x + obj1.size > obj2.x &&
               obj1.y < obj2.y + obj2.size &&
               obj1.y + obj1.size > obj2.y;
    }
    
    handleSpawning(currentTime) {
        // Spawn enemies
        if (currentTime - this.lastEnemySpawn > 2000) { // Every 2 seconds
            this.enemies.push(new BasicEnemy(Math.random() * this.width, Math.random() * this.height));
            this.lastEnemySpawn = currentTime;
        }
        
        // Spawn power-ups
        if (currentTime - this.lastPowerUpSpawn > 10000) { // Every 10 seconds
            this.powerUps.push(new HealthPowerUp(Math.random() * this.width, Math.random() * this.height));
            this.lastPowerUpSpawn = currentTime;
        }
    }
    
    render() {
        // Clear canvas
        this.ctx.fillStyle = '#000';
        this.ctx.fillRect(0, 0, this.width, this.height);
        
        // Debug: draw a test rectangle to make sure canvas is working
        this.ctx.fillStyle = '#444';
        this.ctx.fillRect(10, 10, 50, 50);
        
        // Draw trails
        this.trails.forEach(trail => trail.render(this.ctx));
        
        // Draw player
        this.player.render(this.ctx);
        
        // Draw enemies
        this.enemies.forEach(enemy => enemy.render(this.ctx));
        
        // Draw power-ups
        this.powerUps.forEach(powerUp => powerUp.render(this.ctx));
        
        // Draw overlays
        if (this.gameState === 'paused') {
            this.showPauseOverlay();
        } else if (this.gameState === 'gameOver') {
            this.showGameOverOverlay();
        }
    }
    
    showPauseOverlay() {
        document.getElementById('pauseOverlay').style.display = 'flex';
    }
    
    showGameOverOverlay() {
        document.getElementById('gameOverOverlay').style.display = 'flex';
        document.getElementById('finalScore').textContent = this.score;
        document.getElementById('finalHighScore').textContent = this.highScore;
    }
    
    togglePause() {
        if (this.gameState === 'playing') {
            this.gameState = 'paused';
        } else if (this.gameState === 'paused') {
            this.gameState = 'playing';
            document.getElementById('pauseOverlay').style.display = 'none';
        }
    }
    
    gameOver() {
        this.gameState = 'gameOver';
        if (this.score > this.highScore) {
            this.highScore = this.score;
            localStorage.setItem('waveGameHighScore', this.highScore.toString());
        }
    }
    
    restart() {
        this.gameState = 'playing';
        this.score = 0;
        this.level = 1;
        this.health = 100;
        this.player = new Player(this.width / 2, this.height / 2);
        this.enemies = [new BasicEnemy(Math.random() * this.width, Math.random() * this.height)];
        this.trails = [];
        this.powerUps = [];
        this.scoreTimer = 0;
        
        document.getElementById('gameOverOverlay').style.display = 'none';
        this.updateHUD();
    }
    
    updateHUD() {
        document.getElementById('score').textContent = this.score;
        document.getElementById('level').textContent = this.level;
        document.getElementById('highScore').textContent = this.highScore;
        document.getElementById('healthFill').style.width = this.health + '%';
    }
}

class Player {
    constructor(x, y) {
        this.x = x;
        this.y = y;
        this.size = 32;
        this.speed = 300;
    }
    
    update(deltaTime, keys, touchMovement = { x: 0, y: 0 }) {
        let vx = 0, vy = 0;
        
        // Handle keyboard input
        if (keys['KeyW'] || keys['ArrowUp']) vy = -this.speed;
        if (keys['KeyS'] || keys['ArrowDown']) vy = this.speed;
        if (keys['KeyA'] || keys['ArrowLeft']) vx = -this.speed;
        if (keys['KeyD'] || keys['ArrowRight']) vx = this.speed;
        
        // Handle touch input (override keyboard if active)
        if (Math.abs(touchMovement.x) > 0.1 || Math.abs(touchMovement.y) > 0.1) {
            vx = touchMovement.x * this.speed;
            vy = touchMovement.y * this.speed;
        }
        
        // Normalize diagonal movement
        if (vx !== 0 && vy !== 0) {
            vx *= 0.707;
            vy *= 0.707;
        }
        
        // Update position
        this.x += vx * deltaTime;
        this.y += vy * deltaTime;
    }
    
    render(ctx) {
        ctx.fillStyle = '#fff';
        ctx.fillRect(this.x, this.y, this.size, this.size);
    }
}

class BasicEnemy {
    constructor(x, y) {
        this.x = x;
        this.y = y;
        this.size = 16;
        this.speed = 100;
    }
    
    update(deltaTime, player) {
        // Move towards player
        const dx = player.x - this.x;
        const dy = player.y - this.y;
        const distance = Math.sqrt(dx * dx + dy * dy);
        
        if (distance > 0) {
            this.x += (dx / distance) * this.speed * deltaTime;
            this.y += (dy / distance) * this.speed * deltaTime;
        }
    }
    
    render(ctx) {
        ctx.fillStyle = '#f00';
        ctx.fillRect(this.x, this.y, this.size, this.size);
    }
}

class Trail {
    constructor(x, y) {
        this.x = x;
        this.y = y;
        this.alpha = 1.0;
        this.fadeSpeed = 2.0;
    }
    
    update(deltaTime) {
        this.alpha -= this.fadeSpeed * deltaTime;
    }
    
    render(ctx) {
        if (this.alpha > 0) {
            ctx.fillStyle = `rgba(255, 255, 255, ${this.alpha * 0.5})`;
            ctx.fillRect(this.x - 2, this.y - 2, 4, 4);
        }
    }
}

class HealthPowerUp {
    constructor(x, y) {
        this.x = x;
        this.y = y;
        this.size = 12;
        this.timer = 0;
    }
    
    update(deltaTime) {
        this.timer += deltaTime;
    }
    
    render(ctx) {
        ctx.fillStyle = '#0f0';
        ctx.fillRect(this.x, this.y, this.size, this.size);
    }
}

// Initialize game when page loads
window.addEventListener('load', () => {
    new Game();
});
