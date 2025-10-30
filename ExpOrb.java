package game_oop;

import java.awt.*;
import javax.swing.ImageIcon;

public class ExpOrb {
    private int x, y;
    private int size = 40;
    private int value; // EXP value
    private Image sprite;

    public ExpOrb(int x, int y, int value) {
        this.x = x;
        this.y = y;
        this.value = value;
        this.sprite = new ImageIcon(getClass().getResource(
            "/game_oop/assets/exp_orb.png"
        )).getImage();
    }

    public void draw(Graphics2D g2) {
        g2.drawImage(sprite, x - size / 2, y - size / 2, size, size, null);
    }

    public Rectangle getHitBox() {
        return new Rectangle(x - size / 2, y - size / 2, size, size);
    }

    public int getValue() { return value; }
}
