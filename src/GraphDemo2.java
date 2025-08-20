package zhavoronkov;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;



public class GraphDemo2 extends JFrame {
//Переопределяем метод paint, который вызывается
//автоматически,когда необходимо перерисовать окно

    private static final long serialVersionUID = 1L;


    public void paint(Graphics g) {
        super.paint(g);
//Получаем объект класса Graphics2D
        Graphics2D g2 = (Graphics2D) g;
//Устанавливаем параметры пера
        g2.setStroke(new BasicStroke(12F, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_BEVEL ));

        Ellipse2D ellipse = new Ellipse2D.Double(50,200,200,200);
        g2.setPaint(new GradientPaint(100,150,
                new Color(255,0,0),200,150, new Color(0,0,200)));

        Ellipse2D ellipse1 = new Ellipse2D.Double(300,200,200,200);
        g2.setPaint(new GradientPaint(300,350,
                new Color(255,0,0),200,150, new Color(0,0,200)));

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.fill(ellipse);

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.fill(ellipse1);

//Рисуем прямоугольники с закруглёнными краями
        g.drawRect(250, 400, 70, 85);


//Рисуем две линии
        g2.drawLine(500, 300, 550, 300);
        g2.drawLine(550, 294, 550, 400);

        float[] dashPattern = {12.0F,12.0F};
        g2.setStroke(new BasicStroke(12.0F, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0F, dashPattern, 4));
        g2.drawLine(250, 194, 250, 200);
        g2.drawLine(150, 94, 150, 100);



//Меняем перо
        g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_BEVEL ));

//Сбрасываем режим сглаживания, чтобы увидеть, что это даёт
//g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
//RenderingHints.VALUE_ANTIALIAS_OFF);

        Arc2D arc_2=new
                Arc2D.Double(150,150,250,250,0,90,Arc2D.CHORD);
        g2.draw(arc_2);

//Обязательно сравните качество изображения
//со сглаживанием и без него!!!
//Создаём и выводим кривую третьего порядка, предварительно
//включив сглаживание и изменив цвет и перо.

//Создаём и выводим путь

    }


    public static void main(String[] args) {
        GraphDemo2 gd = new GraphDemo2();

        gd.setTitle("Градиентная заливка");
        gd.setSize(300, 300);
        gd.setResizable(false);
        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gd.setVisible(true);

        gd.setTitle("Градиентная заливка");
        gd.setSize(500, 500);
        gd.setResizable(false);
        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gd.setVisible(true);

//Определяем заголовок окна
        gd.setTitle("Java 2D");
//Определяем размер окна
        gd.setSize(1000, 1000);
//Запрещаем пользователю изменять размеры окна
        gd.setResizable(false);
//Определяем, что при закрытии окна заканчивается работа
//программы
        gd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//Делаем окно видимым
        gd.setVisible(true);
    }
}

