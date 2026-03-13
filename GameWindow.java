import javax.swing.*;			// need this for GUI objects
// import java.awt.*;			// need this for Layout Managers
// import java.awt.event.*;

public class GameWindow extends JFrame 
				// implements ActionListener,
				// 	   KeyListener,
				// 	   MouseListener
{
    private GamePanel gamePanel;

    public GameWindow() {
        gamePanel= new GamePanel();

        add(gamePanel);
        pack();

        setTitle("Assignment 2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);

        gamePanel.startGame();
    }
}