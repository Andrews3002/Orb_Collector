import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.awt.Color;

public class GamePanel extends JPanel implements Runnable {

    public static final int WIDTH = 500;
    public static final int HEIGHT = 500;

    BufferedImage buffer;
    Graphics bufferGraphics;

    private Thread thread;
    private boolean running;

    private final int FPS = 60;

    private GameWindow window;

    BufferedImage background;

    int centerX = (WIDTH / 2)-50;
    int centerY = (HEIGHT / 2)-70;

    int bgX = 0;
    int bgY = 0;

    int minBgX = 0;
    int maxBgX;

    int minBgY;
    int maxBgY = 0;

    Player player;

    ArrayList<SolidObject> solids;

    public GamePanel(GameWindow window) {
        this.window = window;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
        bufferGraphics = buffer.getGraphics();

        setFocusable(true);

        addKeyListener(window);

        player = new Player();

        solids = new ArrayList<>();

        // Example: 4 solid objects in world coordinates
        solids.add(new SolidObject(100, 100, 50, 50));
        solids.add(new SolidObject(400, 200, 100, 50));
        solids.add(new SolidObject(700, 400, 60, 80));
        solids.add(new SolidObject(300, 600, 120, 60));

        player.x = 0;
        player.y = 0;

        try {
            background = ImageIO.read(new File("background.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        maxBgX = -background.getWidth() + WIDTH;
        minBgY = -background.getHeight() + HEIGHT;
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
        int speed = 5;

        int playerWidth = 48 * 2;
        int playerHeight = 64 * 2;

        if(window.left || window.a) {
            if (player.x > centerX){
                player.x -= speed;
                player.worldX -= speed;
            }
            else if (bgX == minBgX){
                player.x -= speed;
                if(player.x < 0) player.x = 0;
                else player.worldX -= speed;
            }
            else{
                bgX += speed;
                player.worldX -= speed;
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.right || window.d) {

            if(player.x < centerX) {
                player.x += speed;
                player.worldX += speed;
            }
            else if (bgX == maxBgX){
                player.x += speed;
                if(player.x + playerWidth > WIDTH)
                    player.x = WIDTH - playerWidth;
                else
                    player.worldX += speed;
            }
            else{
                bgX -= speed;
                player.worldX += speed;
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.up || window.w) {
            if (player.y > centerY){
                player.y -= speed;
                player.worldY -= speed;
            }
            else if (bgY == maxBgY){
                player.y -= speed;
                if(player.y < 0) player.y = 0;
                else player.worldY -= speed;
            }
            else{
                bgY += speed;
                player.worldY -= speed;
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.down || window.s) {

            if(player.y < centerY) {
                player.y += speed;
                player.worldY += speed;
            }
            else if(bgY == minBgY) {
                player.y += speed;
                if(player.y + playerHeight > HEIGHT)
                    player.y = HEIGHT - playerHeight;     
                else
                    player.worldY += speed;        
            }
            else {
                bgY -= speed;
                player.worldY += speed;
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        player.update(window);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        render(g);
    }

    public void render(Graphics g) {
        Graphics bufferGraphics = buffer.getGraphics();

        bufferGraphics.clearRect(0, 0, WIDTH, HEIGHT);
        bufferGraphics.drawImage(background, bgX, bgY, null);
        for(SolidObject s : solids) {
            s.draw(bufferGraphics, bgX, bgY);
        }
        player.draw(bufferGraphics);

        bufferGraphics.dispose(); // free resources

        g.drawImage(buffer, 0, 0, null);
    }
}