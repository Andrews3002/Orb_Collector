public class GameLoop implements Runnable {

    private Thread thread;
    private boolean running;

    private GamePanel panel;

    private final int FPS = 60;

    public GameLoop(GamePanel panel) {
        this.panel = panel;
    }

    public void start() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public void run() {

        long targetTime = 1000000000 / FPS;

        while (running) {

            long start = System.nanoTime();

            panel.update();
            panel.repaint();

            long elapsed = System.nanoTime() - start;
            long wait = targetTime - elapsed;

            if (wait > 0) {

                try {
                    Thread.sleep(wait / 1000000);
                } catch (Exception e) {}

            }
        }
    }
}