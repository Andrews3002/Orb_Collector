import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Collectable {

    int x, y;   // world coordinates

    int width = 48;
    int height = 48;

    BufferedImage spriteSheet;
    BufferedImage[] frames;

    int frameIndex = 0;
    int frameCounter = 0;
    int frameDelay = 10;

    boolean collected = false;
    boolean fading = false;
    float alpha = 1.0f;

    public Collectable(int x, int y) {
        this.x = x;
        this.y = y;

        loadSprites();
    }

    private void loadSprites() {
        try {

            spriteSheet = ImageIO.read(
                getClass().getResourceAsStream("/collectable.png")
            );
            
            int frameWidth = 192;
            int frameHeight = 192;

            int columns = 5;
            int totalFrames = 22;

            frames = new BufferedImage[totalFrames];

            for(int i = 0; i < totalFrames; i++) {

                int row = i / columns;
                int col = i % columns;

                frames[i] = spriteSheet.getSubimage(
                    col * frameWidth,
                    row * frameHeight,
                    frameWidth,
                    frameHeight
                );
            }

        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {

        frameCounter++;

        if(frameCounter > frameDelay) {
            frameIndex++;
            frameCounter = 0;

            if(frameIndex >= frames.length) {
                frameIndex = 0;
            }
        }

        if(fading) {
            alpha -= 0.05f;

            if(alpha <= 0f) {
                alpha = 0f;
            }
        }
    }

    public void draw(Graphics g, int bgX, int bgY) {

        if(alpha <= 0f) return;

        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;

        java.awt.Composite original = g2.getComposite();

        g2.setComposite(
            java.awt.AlphaComposite.getInstance(
                java.awt.AlphaComposite.SRC_OVER,
                alpha
            )
        );

        g2.drawImage(
            frames[frameIndex],
            x + bgX,
            y + bgY,
            width,
            height,
            null
        );

        g2.setComposite(original);
    }

    public boolean intersects(int px, int py, int pWidth, int pHeight) {

        boolean left = px < x + width;
        boolean right = px + pWidth > x;
        boolean above = py < y + height;
        boolean below = py + pHeight > y;

        return left && right && above && below;
    }
}