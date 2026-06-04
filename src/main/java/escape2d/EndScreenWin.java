package escape2d;

import static escape2d.Constants.DrawingConstants.*; 

import java.awt.*;
import java.awt.event.ActionEvent;

import javax.swing.*;

import java.awt.event.ActionListener;

public class EndScreenWin extends JPanel implements ActionListener {

    private App app;

    int borderWidth = 120;
    int width = totalWidth - borderWidth, 
        height = totalHeight - borderWidth;

    public EndScreenWin(App app) {

        System.out.println("WinScreen Made");
        this.app = app;

        setOpaque(false); // https://docs.oracle.com/javase/tutorial/uiswing/components/panel.html
        setLayout(null);
        setBounds(borderWidth, borderWidth, totalWidth - 2 * borderWidth, totalHeight - 2 * borderWidth);
        
        JLabel msg = new JLabel("Victory!", SwingConstants.CENTER);
        msg.setBounds(borderWidth, borderWidth, width, height);
        msg.setBackground(Color.LIGHT_GRAY);
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 80);
        msg.setFont(font);
        add(msg); 

        JButton restart = new JButton("Next Level");
        restart.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        // restart.setBounds(borderWidth + width / 2 - 30, borderWidth + height + 20, 60, 60);
        restart.setBounds(0, 0, 100, 100);
        restart.setBackground(Color.BLACK);
        restart.addActionListener(this);
        add(restart);
    }

    @Override 
    public void actionPerformed(ActionEvent e) {
        app.resetGame();
        app.removePanel(this);
    }
}
