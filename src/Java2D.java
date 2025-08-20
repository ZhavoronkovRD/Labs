package pr;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class Java2D extends JFrame {
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int windowWidth = 1000;
        int windowHeight = 1000;
        this.setSize(windowWidth, windowHeight);

        Rectangle2D rect1 = new Rectangle2D.Double(70, 100, 325, 195);
        g2.setColor(Color.GREEN);
        AffineTransform translateTransform1 = new AffineTransform();
        translateTransform1.translate(100, 0);
        g2.transform(translateTransform1);

        g2.fill(rect1);
        g2.setColor(Color.black);
        g2.draw(rect1);

        Ellipse2D clipOval = new Ellipse2D.Double(50, 120, 600, 290);
        g2.setClip(clipOval);

        Rectangle2D rect2 = new Rectangle2D.Double(330, 160, 195, 325);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        g2.setColor(Color.BLACK);
        AffineTransform oldTransform = g2.getTransform();
        g2.rotate(Math.toRadians(45), 80 + 330 + 195 / 2, 160 + 325 / 2);
        g2.fill(rect2);
        g2.setColor(Color.black);
        g2.draw(rect2);

        g2.setTransform(oldTransform);
        g2.setClip(null);

        // Сбрасываем прозрачность и композицию
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));

        Ellipse2D ellipse = new Ellipse2D.Double(230,500,200,200);
        g2.setPaint(new GradientPaint(100,150,
                new Color(255,0,0),200,150, new Color(0,0,200)));

        Ellipse2D ellipse1 = new Ellipse2D.Double(10,500,200,200);
        g2.setPaint(new GradientPaint(100,900,
                new Color(255,0,0),200,150, new Color(0,0,200)));

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.fill(ellipse);

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.fill(ellipse1);

        g2.setStroke(new BasicStroke(12F, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_BEVEL ));

        g2.drawLine(430, 600, 470, 600);
        g2.drawLine(470, 600, 470, 700);

        Arc2D arc_2=new
                Arc2D.Double(350,350,450,450,0,90,Arc2D.CHORD);
        g2.draw(arc_2);

        // Создаем пунктирную линию с точками между штрихами
        float[] dashPattern = {25, 10, 10, 10}; // Пользовательский паттерн для пунктирной линии
        BasicStroke dashStroke = new BasicStroke(20, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 0, dashPattern, 0);
        g2.setStroke(dashStroke);
        g2.setColor(new Color(0, 0, 0, 0.3f)); // Черный цвет с прозрачностью
        g2.drawLine(-90, 20, windowWidth, windowHeight+80);
    }

    public static void main(String[] args) {
        Java2D gd = new Java2D();
        gd.setTitle("GraphDemo2");
        gd.setSize(1000, 1000);
        gd.setResizable(false);
        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gd.setVisible(true);
    }
}