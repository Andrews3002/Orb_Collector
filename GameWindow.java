import javax.swing.*;			// need this for GUI objects
import java.awt.*;			// need this for Layout Managers
import java.awt.event.*;
import java.util.HashMap;

public class GameWindow extends JFrame 
				implements ActionListener,
					   KeyListener,
					   MouseListener
{
    private Container c;
    private JPanel mainPanel;
    private GamePanel gamePanel;

    HashMap<String, Boolean> keys = new HashMap<>();
    public boolean up, down, left, right;
    public boolean w, a, s, d;
    

    public GameWindow() {
        mainPanel = new JPanel();
		FlowLayout flowLayout = new FlowLayout();
		mainPanel.setLayout(flowLayout);

        gamePanel = new GamePanel(this);

        mainPanel.add(gamePanel);

        c = getContentPane();
        c.add(mainPanel);
        pack();

        setTitle("Assignment 2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);

        gamePanel.startGame();
    }

    public void actionPerformed(ActionEvent e) {
	}


	// implement methods in KeyListener interface

	public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W) w = true;
        if(code == KeyEvent.VK_A) a = true;
        if(code == KeyEvent.VK_S) s = true;
        if(code == KeyEvent.VK_D) d = true;

        if(code == KeyEvent.VK_UP) up = true;
        if(code == KeyEvent.VK_DOWN) down = true;
        if(code == KeyEvent.VK_LEFT) left = true;
        if(code == KeyEvent.VK_RIGHT) right = true;

        if (code == KeyEvent.VK_ESCAPE) System.exit(0);
    }

	public void keyReleased(KeyEvent e) {

        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W) w = false;
        if(code == KeyEvent.VK_A) a = false;
        if(code == KeyEvent.VK_S) s = false;
        if(code == KeyEvent.VK_D) d = false;

        if(code == KeyEvent.VK_UP) up = false;
        if(code == KeyEvent.VK_DOWN) down = false;
        if(code == KeyEvent.VK_LEFT) left = false;
        if(code == KeyEvent.VK_RIGHT) right = false;
    }

	public void keyTyped(KeyEvent e) {
	}


	// implement methods in MouseListener interface

	public void mouseClicked(MouseEvent e) {
	}


	public void mouseEntered(MouseEvent e) {
	}

	public void mouseExited(MouseEvent e) {
	}

	public void mousePressed(MouseEvent e) {
	}

	public void mouseReleased(MouseEvent e) {
	}
}