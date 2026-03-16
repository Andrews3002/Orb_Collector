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
    ArrayList<Collectable> collectables;

    int score = 0;

    public GamePanel(GameWindow window) {
        this.window = window;

        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
        bufferGraphics = buffer.getGraphics();

        setFocusable(true);

        addKeyListener(window);

        player = new Player();

        solids = new ArrayList<>();

        solids.add(new SolidObject(150, 120, 100, 80));
        solids.add(new SolidObject(420, 620, 110, 70));
        solids.add(new SolidObject(780, 310, 120, 90));
        solids.add(new SolidObject(1050, 900, 140, 70));
        solids.add(new SolidObject(1320, 150, 100, 80));

        solids.add(new SolidObject(1580, 540, 120, 100));
        solids.add(new SolidObject(1820, 1030, 130, 70));
        solids.add(new SolidObject(2100, 250, 110, 90));
        solids.add(new SolidObject(2360, 780, 140, 80));
        solids.add(new SolidObject(2600, 450, 120, 70));

        solids.add(new SolidObject(2850, 1200, 150, 90));
        solids.add(new SolidObject(3120, 320, 110, 80));
        solids.add(new SolidObject(3360, 870, 120, 70));
        solids.add(new SolidObject(3600, 140, 100, 90));
        solids.add(new SolidObject(3880, 610, 130, 80));

        solids.add(new SolidObject(4120, 980, 140, 100));
        solids.add(new SolidObject(4380, 450, 110, 70));
        solids.add(new SolidObject(4620, 1180, 150, 90));
        solids.add(new SolidObject(4860, 300, 120, 80));
        solids.add(new SolidObject(5050, 820, 100, 70));

        solids.add(new SolidObject(900, 1500, 140, 90));
        solids.add(new SolidObject(1900, 1650, 130, 80));
        solids.add(new SolidObject(2750, 1700, 150, 100));
        solids.add(new SolidObject(3550, 1550, 120, 80));
        solids.add(new SolidObject(4450, 1650, 140, 90));

        collectables = new ArrayList<>();

        int mapWidth = 5120;
        int mapHeight = 2000;

        int cols = 5;
        int rows = 4;

        int cellWidth = mapWidth / cols;
        int cellHeight = mapHeight / rows;

        for(int r = 0; r < rows; r++) {

            for(int c = 0; c < cols; c++) {

                boolean placed = false;

                while(!placed) {

                    int x = c * cellWidth + (int)(Math.random() * (cellWidth - 200));
                    int y = r * cellHeight + (int)(Math.random() * (cellHeight - 200));

                    Collectable newCollectable = new Collectable(x, y);

                    boolean intersectsSolid = false;

                    for(SolidObject s : solids) {

                        if(newCollectable.intersects(s.x, s.y, s.width, s.height)) {
                            intersectsSolid = true;
                            break;
                        }
                    }

                    if(!intersectsSolid) {
                        collectables.add(newCollectable);
                        placed = true;
                    }
                }
            }
        }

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

            int nextWorldX = player.worldX - speed;
            int nextWorldY = player.worldY;

            if(!isColliding(nextWorldX, nextWorldY)) {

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
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.right || window.d) {
            int nextWorldX = player.worldX + speed;
            int nextWorldY = player.worldY;

            if(!isColliding(nextWorldX, nextWorldY)) {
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

            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.up || window.w) {

            int nextWorldX = player.worldX;
            int nextWorldY = player.worldY - speed;

            if(!isColliding(nextWorldX, nextWorldY)) {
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
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        if(window.down || window.s) {

            int nextWorldX = player.worldX;
            int nextWorldY = player.worldY + speed;

            if(!isColliding(nextWorldX, nextWorldY)) {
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
            }

            System.out.println("Player world coordinates: " + player.worldX + ", " + player.worldY);
        }

        int px = player.worldX + player.hitboxOffsetX;
        int py = player.worldY + player.hitboxOffsetY;

        for(Collectable c : collectables) {

            if(!c.collected) {

                if(c.intersects(px, py, player.hitboxWidth, player.hitboxHeight)) {

                    c.collected = true;
                    c.fading = true;
                    score++;

                    System.out.println("Score: " + score);
                }
            }
        }

        player.update(window);

        for(Collectable c : collectables) {
            c.update();
        }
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

        for(Collectable c : collectables) {
            c.draw(bufferGraphics, bgX, bgY);
        }

        player.draw(bufferGraphics);

        bufferGraphics.dispose(); // free resources

        g.drawImage(buffer, 0, 0, null);
    }

    public boolean isColliding(int nextX, int nextY) {

        int playerWidth = player.hitboxWidth;
        int playerHeight = player.hitboxHeight;

        int px = nextX + player.hitboxOffsetX;
        int py = nextY + player.hitboxOffsetY;

        for(SolidObject s : solids) {
            if(s.intersects(px, py, playerWidth, playerHeight)) {
                return true;
            }
        }

        return false;
    }
}