import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Player {

    int x = 400;
    int y = 300;

    BufferedImage spriteSheet;
    BufferedImage[] idleFrames;

    int frameIndex = 0;
    int frameCounter = 0;
    int frameDelay = 10;

    public Player() {

        try {
            spriteSheet = ImageIO.read(getClass().getResourceAsStream("/idle.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        loadFrames();
    }

    private void loadFrames() {

        int frameWidth = 48;
        int frameHeight = 64;
        int frameCount = 8;

        idleFrames = new BufferedImage[frameCount];

        for(int i = 0; i < frameCount; i++) {
            idleFrames[i] = spriteSheet.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
        }
    }

    public void update() {

        frameCounter++;

        if(frameCounter > frameDelay) {

            frameIndex++;
            frameCounter = 0;

            if(frameIndex >= idleFrames.length) {
                frameIndex = 0;
            }
        }
    }

    public void draw(Graphics g) {
        g.drawImage(idleFrames[frameIndex], x, y, null);
    }
}