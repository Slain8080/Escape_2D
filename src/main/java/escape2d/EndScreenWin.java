package escape2d;

import static escape2d.Constants.DrawingConstants.*; 

import java.awt.*;
import java.awt.event.ActionEvent;

import javax.swing.*;

import java.awt.event.ActionListener;

public class EndScreenWin extends JPanel implements ActionListener {

    private App app;

    int borderWidth = 180;
    int xPos = borderWidth, 
        yPos = borderWidth;
    int width = totalWidth - borderWidth, 
        height = totalHeight - borderWidth;

    public EndScreenWin(App app) {

        this.app = app;

        setOpaque(false); // https://docs.oracle.com/javase/tutorial/uiswing/components/panel.html
        setLayout(null);
        setSize(totalWidth, totalHeight);
        
        JTextArea msg = new JTextArea("YOU WON!!!");
        msg.setSize(totalWidth, totalHeight);
        msg.setLineWrap(false);
        msg.setEditable(false);
        msg.setBackground(Color.LIGHT_GRAY);
        msg.setBounds(xPos, yPos, width, height);
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 80);
        msg.setFont(font);
        add(msg); 

        JButton restart = new JButton("Next Level");
        restart.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        restart.setBounds(totalWidth / 2 - 50, totalHeight - 2 - 30, 100, 60);
        restart.addActionListener(this);

        add(restart);
    }

    @Override 
    public void actionPerformed(ActionEvent e) {
        app.resetLevel();
    }
}
