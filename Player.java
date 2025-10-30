package game_oop;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import javax.swing.ImageIcon;

public class Player {
    private int x, y;              
    private int size = 200;        
    private int speed = 5;         
    private int maxHp = 200;
    private int hp = maxHp;
    private int maxExp = 30;
    private int exp = 0;
    private int level = 1;
    private long lastAttackTime = 0;
    private int attackDelay = 450;     // 🕓 Delay between attacks
    private int baseDamage = 40;       // 💥 Base projectile damage
    private Image[] idleFrames;
    private Image[] runFrames;
    private int frameIndex = 0;
    private long lastFrameTime = 0;
    private int frameDelay = 150;
    private boolean facingRight = true;
    private Set<Integer> keysPressed = new HashSet<>();
    private int screenW = 1280;
    private int screenH = 720;

    public Player(int startX, int startY) {
        this.x = startX;
        this.y = startY;

        // Idle animation
        idleFrames = new Image[]{
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_1.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_2.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_3.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_4.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_5.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/idle/Idle_6.png")).getImage()
        };

        // Run animation
        runFrames = new Image[]{
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_1.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_2.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_3.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_4.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_5.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_6.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_7.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Character/Fighter/run/run_8.png")).getImage()
        };
    }

    /** ===================== UPDATE ===================== */
    public void update() {
        boolean moving = false;

        if (keysPressed.contains(KeyEvent.VK_W)) { y -= speed; moving = true; }
        if (keysPressed.contains(KeyEvent.VK_S)) { y += speed; moving = true; }
        if (keysPressed.contains(KeyEvent.VK_A)) { x -= speed; facingRight = false; moving = true; }
        if (keysPressed.contains(KeyEvent.VK_D)) { x += speed; facingRight = true; moving = true; }

        // Keep player inside screen
        if (x < size / 2) x = size / 2;
        if (y < size / 2) y = size / 2;
        if (x > screenW - size / 2) x = screenW - size / 2;
        if (y > screenH - size / 2) y = screenH - size / 2;

        // Animate
        long now = System.currentTimeMillis();
        if (now - lastFrameTime > frameDelay) {
            lastFrameTime = now;
            frameIndex++;
            frameIndex %= (moving ? runFrames.length : idleFrames.length);
        }
    }

    /** ===================== DRAW ===================== */
    public void draw(Graphics2D g2) {
        Image img = (keysPressed.isEmpty()) ?
                idleFrames[frameIndex % idleFrames.length] :
                runFrames[frameIndex % runFrames.length];

        int drawX = x - size / 2;
        int drawY = y - size / 2;

        if (facingRight)
            g2.drawImage(img, drawX, drawY, size, size, null);
        else
            g2.drawImage(img, drawX + size, drawY, -size, size, null);
    }

    /** ===================== ATTACK ===================== */
    public Projectile autoAttack() {
        long now = System.currentTimeMillis();
        if (now - lastAttackTime < attackDelay) return null;
        lastAttackTime = now;

        double dirX = facingRight ? 1 : -1;
        double dirY = 0;
        return new Projectile(x, y, dirX, dirY, facingRight, getDamage());
    }
    /** ===================== LEVEL SYSTEM ===================== */
    public void addExp(int amount) {
        exp += amount;
        if (exp >= maxExp) {
            exp = 0;
            level++;
            
            maxExp = (int) Math.round(30 * Math.pow(1.2, level - 1));
            
            // 💥 Attack power up
            baseDamage += 7.5;

            // ⚡ Faster attack speed (min 300ms delay)
            if(attackDelay>200){
                attackDelay = Math.max(200, attackDelay - 25);
            }
            else{
                baseDamage += 2.5;
            }
        }
    }
    /** ===================== INPUT ===================== */
    public void keyPressed(int keyCode) { keysPressed.add(keyCode); }
    public void keyReleased(int keyCode) { keysPressed.remove(keyCode); }

    /** ===================== DAMAGE ===================== */
    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp < 0) hp = 0;
    }

    /** ===================== GETTERS ===================== */
    public Rectangle getHitBox() { return new Rectangle(x - size / 2, y - size / 2, size, size); }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWorldX() { return x; }
    public int getWorldY() { return y; }
    public int getSize() { return size; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getExp() { return exp; }
    public int getMaxExp() { return maxExp; }
    public int getLevel() { return level; }
    public int getDamage() { return baseDamage; } // 🧩 For Projectile damage
}
