package game_oop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class Bg1 extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private Player player;
    private ArrayList<Zombie> enemies;
    private ArrayList<Projectile> projectiles;
    private ArrayList<ExpOrb> expOrbs;
    private Random rand;
    private Image bgTile;
    private int level;

    private long startTime;
    private long elapsedSeconds;

    private boolean gameOver = false;
    private boolean gameWin = false;
    private JButton backButton;
    

    public Bg1(int level) {
        this.level = level;
        setPreferredSize(new Dimension(1280, 720));
        setBackground(Color.BLACK);
        player = new Player(640, 360); // Start in center
        // ⚔️ Stage 2 special mode → player has only 1 HP
        if (level == 2) {
            player.takeDamage(player.getHp() - 1);
        }
        enemies = new ArrayList<>();
        projectiles = new ArrayList<>();
        expOrbs = new ArrayList<>();
        rand = new Random();
        // Load background image based on stage
        switch (level) {
            case 1:
                bgTile = new ImageIcon(getClass().getResource(
                    "/game_oop/assets/OOP_Background/grass.png"
                )).getImage();
                break;
            case 2:
                bgTile = new ImageIcon(getClass().getResource(
                    "/game_oop/assets/OOP_Background/grass2.png"
                )).getImage();
                break;
            default:
                bgTile = new ImageIcon(getClass().getResource(
                    "/game_oop/assets/OOP_Background/grass.png"
                )).getImage();
                break;
        }
        // Record start time
        startTime = System.currentTimeMillis();
        // Main game timer (30 ms = ~33 FPS)
        timer = new Timer(30, this);
        timer.start();
        // Keyboard input
        setFocusable(true);
        addKeyListener(this);
        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int screenW = getWidth();
        int screenH = getHeight();
        // 🌿 Background
        g2d.drawImage(bgTile, 0, 0, screenW, screenH, null);
        // 💥 Projectiles
        for (Projectile proj : projectiles) {
            proj.draw(g2d, 0, 0, screenW, screenH);
        }
        // 🧟 Zombies
        for (Zombie e : enemies) {
            e.draw(g2d, e.getX(), e.getY());
        }

        // 💎 EXP orbs
        for (ExpOrb orb : expOrbs) {
            orb.draw(g2d);
        }
        //  Player
        player.draw(g2d);
        // ======= UI Section =======
        drawUI(g2d, screenW);
        // ======= Game Over / Win Screen =======
        if (gameOver) drawGameOver(g2d, screenW, screenH);
        if (gameWin) drawGameWin(g2d, screenW, screenH);
    }
    private void drawUI(Graphics2D g2d, int screenW) {
        // ❤️ HP Bar
        int hpBarWidth = 300, hpBarHeight = 25;
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(20, 20, hpBarWidth, hpBarHeight);
        double hpPercent = (double) player.getHp() / player.getMaxHp();
        g2d.setColor(Color.GREEN);
        g2d.fillRect(20, 20, (int) (hpBarWidth * hpPercent), hpBarHeight);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("HP", 25, 37);
        // 💙 EXP Bar
        int expBarWidth = 300, expBarHeight = 25;
        int expX = screenW - expBarWidth - 20;
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(expX, 20, expBarWidth, expBarHeight);
        double expPercent = (double) player.getExp() / player.getMaxExp();
        g2d.setColor(Color.BLUE);
        g2d.fillRect(expX, 20, (int) (expBarWidth * expPercent), expBarHeight);
        g2d.setColor(Color.BLACK);
        g2d.drawString("EXP", expX + 5, 37);
        // 🕹️ Level display
        g2d.setFont(new Font("Arial", Font.BOLD, 28));
        String levelText = "Level " + player.getLevel();
        g2d.drawString(levelText, screenW / 2 - 60, 40);
        // ⏱️ Time display
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Time: " + elapsedSeconds + "s", 20, 70);
    }

    private void drawGameOver(Graphics2D g2d, int screenW, int screenH) {
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(0, 0, screenW, screenH);
        drawCenteredText(g2d, "GAME OVER", screenW, screenH, Color.RED);
        createBackButton(screenW, screenH);
    }

    private void drawGameWin(Graphics2D g2d, int screenW, int screenH) {
        g2d.setColor(new Color(255, 255, 255, 160));
        g2d.fillRect(0, 0, screenW, screenH);
        drawCenteredText(g2d, "YOU WIN!", screenW, screenH, new Color(0, 150, 0));
        createBackButton(screenW, screenH);
    }

    private void drawCenteredText(Graphics2D g2d, String text, int screenW, int screenH, Color color) {
        g2d.setColor(color);
        g2d.setFont(new Font("Arial", Font.BOLD, 80));
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        g2d.drawString(text, (screenW - textWidth) / 2, screenH / 2 - 50);
    }

    private void createBackButton(int screenW, int screenH) {
        if (backButton == null) {
            backButton = new JButton("Back to Stage Select");
            backButton.setFont(new Font("Arial", Font.BOLD, 24));
            backButton.setBounds(screenW / 2 - 180, screenH / 2 + 20, 360, 60);
            backButton.addActionListener(e -> goToMainMenu());
            setLayout(null);
            add(backButton);
            repaint();
        }
    }

    private void goToMainMenu() {
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        frame.setContentPane(new MainMenu(frame));
        frame.revalidate();
    }

    @Override 

    public void actionPerformed(ActionEvent e) { 
        if (gameOver || gameWin) return;  
        player.update(); 
        elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000; 
        if (player.getHp() <= 0) { 
            gameOver = true; 
            timer.stop(); 
            repaint(); 
            return; 
        } 
        ArrayList<Projectile> removeProj = new ArrayList<>(); 
        ArrayList<Zombie> deadZombies = new ArrayList<>(); 
        ArrayList<Zombie> zombiesToRemove = new ArrayList<>(); 
        for (Zombie z : enemies) { 
            z.update(player); 
            if (z.isInAttackRange(player) && z.canAttack()) { 
                player.takeDamage(z.getDamage()); 
                zombiesToRemove.add(z); 
            }
        } 
        enemies.removeAll(zombiesToRemove); 
        for (Projectile proj : projectiles) { 
            proj.update(); 
            if (proj.isExpired()) { 
                removeProj.add(proj); 
                continue; // skip collision check if already expired 
            } 
            Rectangle projBox = proj.getHitBox(); 
            for (Zombie en : enemies) { 
                if (projBox.intersects(en.getHitBox())) { 
                    en.takeDamage(proj.getDamage()); 
                    removeProj.add(proj); 
                    if (en.isDead()) { 
                        deadZombies.add(en); 
                        expOrbs.add(new ExpOrb(en.getX(), en.getY(), 10)); 
                    } 
                    break; 
                } 
            } 
        } 
        projectiles.removeAll(removeProj); 
        enemies.removeAll(deadZombies); 
        ArrayList<ExpOrb> collected = new ArrayList<>(); 
        Rectangle playerBox = player.getHitBox(); 
        for (ExpOrb orb : expOrbs) { 
            if (playerBox.intersects(orb.getHitBox())) { 
                player.addExp(orb.getValue()); 
                collected.add(orb); 
            } 
        } 
        
        expOrbs.removeAll(collected); 
        if (elapsedSeconds < 60) { 
            int spawnChance = Math.max(5, 50 - (int)(elapsedSeconds / 10)); 
            if (rand.nextInt(spawnChance) == 0) { 
                spawnZombie(); 
            } 
        } else { 
            if (enemies.isEmpty()) { 
                gameWin = true; 
                timer.stop(); 
                repaint(); 
                return; 
            } 
        } 
        Projectile p = player.autoAttack(); 
        if (p != null) projectiles.add(p);  
        repaint(); 
    } 
    private void spawnZombie() {
        int spawnDistance = 500;
        double angle = Math.toRadians(rand.nextInt(360));
        int ex = player.getX() + (int)(Math.cos(angle) * spawnDistance);
        int ey = player.getY() + (int)(Math.sin(angle) * spawnDistance);

        Zombie z;
        int type = rand.nextInt(3);
        if (type == 0) z = new WildZombie(ex, ey);
        else if (type == 1) z = new WomenZombie(ex, ey);
        else z = new ManZombie(ex, ey);
        enemies.add(z);
    }

    // ===== Keyboard Controls =====
    @Override
    public void keyPressed(KeyEvent e) { player.keyPressed(e.getKeyCode()); }
    @Override
    public void keyReleased(KeyEvent e) { player.keyReleased(e.getKeyCode()); }
    @Override
    public void keyTyped(KeyEvent e) {}
}
