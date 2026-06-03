package escape2d;

import static escape2d.Constants.DrawingConstants.*; 

import java.awt.*;
import javax.swing.*;

public class EndScreenWin extends JPanel {

    int borderWidth = 180;
    int xPos = borderWidth, 
        yPos = borderWidth;
    int width = totalWidth - borderWidth, 
        height = totalHeight - borderWidth;

    public EndScreenWin() {

        setOpaque(false); // https://docs.oracle.com/javase/tutorial/uiswing/components/panel.html
        setLayout(null);
        setSize(totalWidth, totalHeight);
        
        JTextArea guide = new JTextArea("YOU LOSE :(");
        guide.setSize(totalWidth, totalHeight);
        guide.setLineWrap(false);
        guide.setEditable(false);
        guide.setBackground(Color.LIGHT_GRAY);
        guide.setBounds(xPos, yPos, width, height);
        Font font = new Font(Font.MONOSPACED, Font.BOLD, 80);
        guide.setFont(font);
        add(guide); 
    }
}
