package game_oop;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Zombie {
    protected int x, y;           // position (center)
    protected int size = 180;
    protected double speed = 2.0;
    protected int hp = 115;
    protected int damage = 15;
    protected Image[] runFrames;
    protected int frameIndex = 0;
    protected long lastFrameTime = 0;
    protected int frameDelay = 150;
    protected boolean facingLeft = false;

    // 🕒 Attack cooldown system
    protected long lastAttackTime = 0;
    protected int attackCooldown = 10000; // milliseconds (1 attack per second)
    
    public Zombie(int startX, int startY) {
        this.x = startX;
        this.y = startY;
    }

    protected Image loadImage(String path) {
        return new ImageIcon(getClass().getResource(path)).getImage();
    }

    public void update(Player player) {
        // Move toward the player
        int dx = player.getX() - x;
        int dy = player.getY() - y;

        double len = Math.sqrt(dx * dx + dy * dy);
        if (len > 1) {
            x += Math.round(dx / len * speed);
            y += Math.round(dy / len * speed);
            facingLeft = dx < 0;
        }

        // Animate running
        long now = System.currentTimeMillis();
        if (now - lastFrameTime > frameDelay) {
            frameIndex = (frameIndex + 1) % runFrames.length;
            lastFrameTime = now;
        }
    }

    public void draw(Graphics2D g2, int screenX, int screenY) {
        Image frame = runFrames[frameIndex % runFrames.length];
        int drawX = screenX - size / 2;
        int drawY = screenY - size / 2;

        if (facingLeft) {
            g2.drawImage(frame, drawX + size, drawY, -size, size, null);
        } else {
            g2.drawImage(frame, drawX, drawY, size, size, null);
        }
    }

    // 🧟 Attack cooldown check
    public boolean canAttack() {
        long now = System.currentTimeMillis();
        if (now - lastAttackTime >= attackCooldown) {
            lastAttackTime = now;
            return true;
        }
        return false;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getSize() { return size; }
    public int getDamage() { return damage; }

    public void takeDamage(int dmg) { hp -= dmg; }
    public boolean isDead() { return hp <= 0; }

    public Rectangle getHitBox() {
        return new Rectangle(x - size / 2, y - size / 2, size, size);
    }

    public boolean isInAttackRange(Player player) {
        int dx = player.getX() - x;
        int dy = player.getY() - y;
        double dist = Math.sqrt(dx * dx + dy * dy);
        int attackRange = size / 2 + 20;
        return dist < attackRange;
    }
}
