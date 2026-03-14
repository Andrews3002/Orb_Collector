import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.HashMap;

public class Player {

    int x = 200;
    int y = 125;

    BufferedImage spriteIdle, spriteUp, spriteDown, spriteLeft, spriteRight;

    BufferedImage[] idleFrames, upFrames, downFrames, leftFrames, rightFrames;

    BufferedImage[] currentFrames;
    int frameIndex = 0;
    int frameCounter = 0;
    int frameDelay = 10;

    boolean movingUp, movingDown, movingLeft, movingRight;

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
    }

    public void draw(Graphics g) {
        int scale = 2;
        int frameWidth = 48;
        int frameHeight = 64;

        g.drawImage(
            currentFrames[frameIndex], 
            x, 
            y, 
            frameWidth * scale, 
            frameHeight * scale, 
            null
        );
    }
}