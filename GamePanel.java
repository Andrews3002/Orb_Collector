import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel implements Runnable {

    public static final int WIDTH = 500;
    public static final int HEIGHT = 400;

    private Thread thread;
    private boolean running;

    private final int FPS = 60;

    private GameWindow window;

    Player player;

    public GamePanel(GameWindow window) {
        this.window = window;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(window);

        player = new Player();
    }


    public void startGame() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public void run() {

        long targetTime = 1000000000 / FPS;

        while (running) {

            long start = System.nanoTime();

            update();
            repaint();

            long elapsed = System.nanoTime() - start;
            long wait = targetTime - elapsed;

            if (wait > 0) {

                try {
                    Thread.sleep(wait / 1000000);
                } catch (Exception e) {}

            }
        }
    }

    public void update() {

        player.update(window);

    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        render(g);
    }

    public void render(Graphics g) {

        g.setColor(Color.WHITE);
    
        player.draw(g);
    }
}