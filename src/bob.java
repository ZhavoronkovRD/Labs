package zhavoronkov;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class bob {
    bob(){
        JFrame jf = new JFrame("Простой фрейм");
        JPanel Pn = new JPanel();

        jf.setSize(150, 150);

        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton b = new JButton ("Казимир");
        b.setSize(100,100);
        b.setLocation(50, 50);

        JButton b2 = new JButton ("Мандаринка");
        Pn.add(b);
        Pn.add(b2);
        jf.add(Pn);
        jf.setVisible(true);
    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            public void run(){
                new bob();
            }
        });
    }
}



