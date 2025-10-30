package game_oop;

import java.awt.Image;
import javax.swing.ImageIcon;

public class ManZombie extends Zombie {
    public ManZombie(int startX, int startY) {
        super(startX, startY);
        runFrames = new Image[] {
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_1.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_2.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_3.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_4.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_5.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_6.png")).getImage(),
            new ImageIcon(getClass().getResource("/game_oop/assets/OOP_Zombie/Man_Zombie/Run/run_7.png")).getImage(),
        };
    }
}

