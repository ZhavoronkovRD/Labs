package zhavoronkov;

import javax.swing.*;
import java.awt.*;
public class GraphDemo extends JFrame {

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        g.setColor(new Color(0,0,255));
        g.setFont(new Font("Serif",Font.ITALIC,18));

        g.drawString("Толстой Л.Н.", 110, 130);

        g.drawLine(70,165,210,145);

        g.drawRect(50, 105, 180, 75);

        g.setColor(new Color(0,100,0));
        g.drawOval(60, 120, 30, 30);
        g.drawLine(75,120,75,150);
        g.drawLine(60,135,90,135);

        g.setColor(new Color(0,100,10));
        g.drawOval(155, 153, 60, 25);

        g.setColor(Color.BLACK);
        int[] xPoints = {130, 150, 170};
        int[] yPoints = {170, 140, 170};
        g.drawPolygon(xPoints, yPoints, 3);

        xPoints = new int[]{100, 80, 120, 140};
        yPoints = new int[]{140, 170, 170, 140};
        g.drawPolygon(xPoints, yPoints, 4);

    }
    public static void main(String[] args) {
        GraphDemo gd = new GraphDemo();

        gd.setTitle("Пример графики на Java");

        gd.setSize(300, 300);

        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        gd.setVisible(true);
    }
}