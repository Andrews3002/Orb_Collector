import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private GameLoop loop;
    private KeyHandler keyHandler;

    Player player;

    public GamePanel() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        keyHandler = new KeyHandler();
        addKeyListener(keyHandler);

        player = new Player();
    }

    public void startGame() {
        loop = new GameLoop(this);
        loop.start();
    }

    public void update() {

        player.update();

    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        render(g);
    }

    public void render(Graphics g) {

        g.setColor(Color.WHITE);
        g.drawString("Game Running", 350, 300);

        player.draw(g);
    }
}