package zhavoronkov;

import javax.swing.*;
import java.awt.*;
public class asa extends JFrame {

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        g.setColor(new Color(255,0,0));
        g.setFont(new Font("Serif",Font.BOLD,22));

        g.drawString("Java 2", 110, 130);



        g.drawRoundRect(50, 105, 180, 75,20,20);
        g.drawRect(80, 125, 80, 35);

        g.setColor(new Color(0,100,0));


        g.setColor(new Color(0,100,10));
        g.fillOval(155, 153, 60, 25);

        g.setColor(Color.BLACK);
        int[] xPoints = {130, 150, 170, 190, 110};
        int[] yPoints = {170, 140, 170, 170, 140};
        g.drawPolygon(xPoints, yPoints, 10);

        xPoints = new int[]{100, 80, 120, 140};
        yPoints = new int[]{140, 170, 170, 140};
        g.drawPolygon(xPoints, yPoints, 4);

    }
    public static void main(String[] args) {
        asa gd = new asa();

        gd.setTitle("Пример графики на Java");

        gd.setSize(300, 300);

        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        gd.setVisible(true);
    }
}