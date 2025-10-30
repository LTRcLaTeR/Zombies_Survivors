package game_oop;
import javax.swing.*;
import java.awt.*;

public class MainMenu extends JPanel {
    private JFrame frame;
    private int selectedStage = 1;
    private JLabel stageLabel;
    private Image backgroundImage;
    public MainMenu(JFrame frame) {
        this.frame = frame;
        setPreferredSize(new Dimension(1280, 720));
        setLayout(null);
        backgroundImage = new ImageIcon(getClass().getResource(
            "/game_oop/assets/OOP_Background/menu.png"
        )).getImage();
        JLabel title = new JLabel("<html><div style='text-align:center;'>Zombies<br>Survivors</div></html>");
        title.setFont(new Font("MV Boli", Font.BOLD, 90)); 
        title.setForeground(Color.BLACK);
        title.setBounds(720, 100, 550, 250);
        add(title);
        JButton startBtn = createTransparentButton("PLAY");
        JButton stage1Btn = createTransparentButton("Select Stage 1");
        JButton stage2Btn = createTransparentButton("Select Stage 2");
        JButton exitBtn = createTransparentButton("EXIT");
        stageLabel = new JLabel("Selected Stage: 1");
        stageLabel.setFont(new Font("Arial", Font.BOLD, 26));
        stageLabel.setForeground(Color.BLACK);
        int btnX = 860;
        int btnWidth = 320;
        int btnHeight = 60;
        int btnStartY = 360;
        startBtn.setBounds(btnX-100, btnStartY, btnWidth, btnHeight);
        stage1Btn.setBounds(btnX-100, btnStartY + 70, btnWidth, 50);
        stage2Btn.setBounds(btnX-100, btnStartY + 130, btnWidth, 50);
        stageLabel.setBounds(btnX-50, btnStartY + 190, 300, 50);
        exitBtn.setBounds(btnX-100, btnStartY + 260, btnWidth, 50); 
        add(startBtn);
        add(stage1Btn);
        add(stage2Btn);
        add(stageLabel);
        add(exitBtn);
        startBtn.addActionListener(e -> {
            frame.setContentPane(new Bg1(selectedStage));
            frame.revalidate();
            frame.repaint();
        });
        stage1Btn.addActionListener(e -> {
            selectedStage = 1;
            stageLabel.setText("Selected Stage: 1");
        });
        stage2Btn.addActionListener(e -> {
            selectedStage = 2;
            stageLabel.setText("Selected Stage: 2");
        });
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JButton createTransparentButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 36));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setForeground(new Color(50, 50, 50));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setForeground(Color.BLACK);
            }
        });
        return button;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
