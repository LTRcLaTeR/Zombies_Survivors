package game_oop;

import java.awt.*;
import javax.swing.ImageIcon;

public class Projectile {
    private double x, y;
    private double startX, startY;
    private int size = 150;
    private int speed = 10;
    private int damage;
    private double dirX, dirY;
    private boolean facingRight;
    private Image sprite;

    private double maxRange = 400;
    private boolean expired = false;

    public Projectile(int startX, int startY, double dirX, double dirY, boolean facingRight, int damage) {
        this.x = startX;
        this.y = startY;
        this.startX = startX;
        this.startY = startY;
        this.dirX = dirX;
        this.dirY = dirY;
        this.facingRight = facingRight;
        this.damage = damage;

        sprite = new ImageIcon(getClass().getResource(
            "/game_oop/assets/OOP_Effect/PNG/10/3.png"
        )).getImage();
    }

    public void update() {
        if (expired) return;
        x += dirX * speed;
        y += dirY * speed;

        double dx = x - startX;
        double dy = y - startY;
        if (Math.sqrt(dx * dx + dy * dy) >= maxRange) expired = true;
    }

    public void draw(Graphics2D g2, int camX, int camY, int screenW, int screenH) {
        if (expired) return;
        int screenX = (int) x - camX - size / 2;
        int screenY = (int) y - camY - size / 2;

        if (facingRight)
            g2.drawImage(sprite, screenX, screenY, size, size, null);
        else
            g2.drawImage(sprite, screenX + size, screenY, -size, size, null);
    }

    public Rectangle getHitBox() {
        double scale = 0.3;
        int boxSize = (int) (size * scale);
        return new Rectangle(
            (int) (x - boxSize / 2),
            (int) (y - boxSize / 2),
            boxSize,
            boxSize
        );
    }

    public boolean isExpired() { return expired; }
    public int getDamage() { return damage; }
}
