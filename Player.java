import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Player {

    int x;
    int y;

    int worldX = 0;
    int worldY = 0;

    int speed = 4;

    BufferedImage spriteIdle, spriteUp, spriteDown, spriteLeft, spriteRight;

    BufferedImage[] idleFrames, upFrames, downFrames, leftFrames, rightFrames;

    BufferedImage[] currentFrames;
    int frameIndex = 0;
    int frameCounter = 0;
    int frameDelay = 10;

    boolean movingUp, movingDown, movingLeft, movingRight;

    int hitboxWidth = 36;
    int hitboxHeight = 55;

    int hitboxOffsetX = 30;
    int hitboxOffsetY = 60;

    public boolean tinted = false;
    int tintTimer = 0;
    final int TINT_DURATION = 30; // 30 frames = 0.5s at 60fps

    public Player() {
        loadSpriteSheets();
        loadFrames();

        currentFrames = idleFrames;
    }

    private void loadSpriteSheets() {
        try {
            spriteIdle = ImageIO.read(getClass().getResourceAsStream("/idle.png"));
            spriteUp = ImageIO.read(getClass().getResourceAsStream("/walk_up.png"));
            spriteDown = ImageIO.read(getClass().getResourceAsStream("/walk_down.png"));
            spriteLeft = ImageIO.read(getClass().getResourceAsStream("/walk_left.png"));
            spriteRight = ImageIO.read(getClass().getResourceAsStream("/walk_right.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFrames() {
        int frameWidth = 48;
        int frameHeight = 64;
        int frameCount = 8;

        idleFrames = new BufferedImage[frameCount];
        upFrames = new BufferedImage[frameCount];
        downFrames = new BufferedImage[frameCount];
        leftFrames = new BufferedImage[frameCount];
        rightFrames = new BufferedImage[frameCount];

        for(int i = 0; i < frameCount; i++) {
            idleFrames[i] = spriteIdle.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
            upFrames[i] = spriteUp.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
            downFrames[i] = spriteDown.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
            leftFrames[i] = spriteLeft.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
            rightFrames[i] = spriteRight.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
        }
    }

    public void update(GameWindow key) {

        movingUp = movingDown = movingLeft = movingRight = false;

        if(key.up || key.w) { movingUp = true; }
        if(key.down || key.s) { movingDown = true; }
        if(key.left || key.a) { movingLeft = true; }
        if(key.right || key.d) { movingRight = true; }

        if(movingUp) currentFrames = upFrames;
        else if(movingDown) currentFrames = downFrames;
        else if(movingLeft) currentFrames = leftFrames;
        else if(movingRight) currentFrames = rightFrames;
        else currentFrames = idleFrames;

        frameCounter++;
        if(frameCounter > frameDelay) {
            frameIndex++;
            frameCounter = 0;
            if(frameIndex >= currentFrames.length) frameIndex = 0;
        }

        if (tinted) {
            tintTimer--;
            if (tintTimer <= 0) {
                tinted = false;
                tintTimer = 0;
            }
        }
    }

    public void draw(Graphics g) {
        int frameWidth  = 48 * 2;
        int frameHeight = 64 * 2;

        BufferedImage frameToDraw = currentFrames[frameIndex];

        if (tinted) {
            frameToDraw = applyRedTint(frameToDraw);
        }

        g.drawImage(frameToDraw, x, y, frameWidth, frameHeight, null);
    }

    public BufferedImage applyRedTint(BufferedImage frame) {

        int w = frame.getWidth();
        int h = frame.getHeight();

        BufferedImage tinted = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {

                int pixel = frame.getRGB(x, y);

                int a = (pixel >> 24) & 0xFF;
                int r = (pixel >> 16) & 0xFF;
                int g = (pixel >>  8) & 0xFF;
                int b = (pixel      ) & 0xFF;

                // Skip fully transparent pixels
                if (a == 0) {
                    tinted.setRGB(x, y, pixel);
                    continue;
                }

                // Boost red, suppress green and blue
                r = Math.min(255, r + 120);
                g = (int)(g * 0.4f);
                b = (int)(b * 0.4f);

                int newPixel = (a << 24) | (r << 16) | (g << 8) | b;
                tinted.setRGB(x, y, newPixel);
            }
        }

        return tinted;
    }

    public void triggerTint() {
        tinted = true;
        tintTimer = TINT_DURATION;
    }
}