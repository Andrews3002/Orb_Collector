import java.awt.Color;
import java.awt.Graphics;

public class SolidObject {
    public int x, y, width, height;

    public SolidObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Check if a rectangle (player) intersects this solid object
    public boolean intersects(int px, int py, int pWidth, int pHeight) {
        return px < x + width &&
               px + pWidth > x &&
               py < y + height &&
               py + pHeight > py;
    }

    public void draw(Graphics g, int bgX, int bgY) {
        // draw relative to background position
        g.setColor(Color.RED); // or any color
        g.fillRect(x + bgX, y + bgY, width, height);
    }
}