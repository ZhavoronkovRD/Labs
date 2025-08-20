package pr;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class CompositeTest extends JFrame {

    private JButton btn1;
    private int clickCount = 0;

    public CompositeTest() {
        JPanel panel1 = new JPanel();
        btn1 = new JButton("поймай меня");
        panel1.add(btn1);
        add(panel1, BorderLayout.CENTER);

        btn1.addMouseListener(new ClickListener());
    }

    private class ClickListener extends MouseAdapter {
        @Override
        public void mouseEntered(MouseEvent e) {
            clickCount++;

            if (clickCount % 3 == 0) {
                btn1.doClick();
                clickCount = 0;
            } else {
                moveButton();
            }
        }

        private void moveButton() {
            Random random = new Random();
            int newX = random.nextInt(getWidth() - btn1.getWidth());
            int newY = random.nextInt(getHeight() - btn1.getHeight());
            btn1.setLocation(newX, newY);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CompositeTest demo = new CompositeTest();
            demo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            demo.setSize(300, 300);
            demo.setVisible(true);
        });
    }
}