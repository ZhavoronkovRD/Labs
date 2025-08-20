package pak;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.lang.*;
public class pakk extends JFrame
{
    int gb = 3,gs=0,gf=0,ge=0,tm=0,k=0,sg=4,gm,kf=0,km=0,ex=0,prav=0,och=0;
    String[] af = new String[]{"1941","1935","2005","1939","Арарат"
            ,"Эльбрус","Альпы","Эверест","Кабачок","Огурец","Дыня","Баклажан"
            ,"115","102","202","122","Бодров О.А.","Панина И.С.","Устюков Д.И.","Митрошин А.А."};
    String[] vopro = new String[]{"В каком году началась Вторая Мировая Война?","Какая самая высокая гора в мире?",
            "Что из этого не тыква?","В каком возрасте умер самый старый человек на земле?"
            ,"Самый лучший преподаватель в РГРТУ?"};
    int[] ind = new int[]{1,2,3,4};
    int[] indtx = new int[]{1,2,3,4,5};
    int[] indtx1 = new int[]{0,1,2,3,4};
    int[] indtp = new int[]{0,0,0,0,0};
    int[] indc = new int[]{0,1,2,3};
    int[] indx = new int[]{0,0,0,0};
    JButton fs1,fs2,fs3,fs4,fs5,fs6,fs7,pn;
    JLabel sas,sas1,ov,vopr;

    public  pakk(){
        JFrame frame = new JFrame("кто хочет стать миллионером?");
        frame.setSize(1000,900);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        panel.setLayout(new BorderLayout());
        fs1 = new JButton("первый");
        fs2 = new JButton("второй");
        fs3 = new JButton("третий");
        fs4 = new JButton("четвертый");
        fs5 = new JButton("Следующий");
        fs7 = new JButton("ВЫХОД");
        sas = new JLabel("Ваш ответ?");
        sas1 = new JLabel("Счет = ");
        ov = new JLabel("КОНЕЦ ИГРЫ");
        vopr = new JLabel("Вопрос");
        ov.setFont(new Font("Seriaf",Font.ITALIC,44));
        sas.setFont(new Font("Seriaf",Font.ITALIC,22));
        sas1.setFont(new Font("Seriaf",Font.ITALIC,22));
        vopr.setFont(new Font("Seriaf",Font.ITALIC,35));
        sas.setLocation(800,500);
        sas1.setLocation(800,300);
        ov.setLocation(700,500);
        fs6 = new JButton("НАЧАТЬ ИГРУ");
        fs6.setFont(new Font("Serif",Font.ITALIC,20));
        fs6.setSize(400,200);
        fs6.setLocation(300,250);
        fs1.setSize(200,100);
        fs1.setLocation(410,100);
        fs2.setSize(200,100);
        fs2.setLocation(410,250);
        fs3.setSize(200,100);
        fs3.setLocation(410,400);
        fs4.setSize(200,100);
        fs4.setLocation(410,550);
        fs5.setSize(200,100);
        fs5.setLocation(410,700);
        fs7.setSize(100,50);
        fs7.setLocation(100,700);
        fs1.setBackground(Color.WHITE);
        fs2.setBackground(Color.WHITE);
        fs3.setBackground(Color.WHITE);
        fs4.setBackground(Color.WHITE);
        fs7.setBackground(Color.WHITE);
        frame.getContentPane().add(fs6);
        frame.getContentPane().add(fs1);
        frame.getContentPane().add(fs2);
        frame.getContentPane().add(fs3);
        frame.getContentPane().add(fs4);
        frame.getContentPane().add(fs5);
        frame.getContentPane().add(fs7);
        frame.getContentPane().add(sas);
        panel.add(sas);
        panel2.add(sas1);
        panel1.add(ov);
        panel3.add(vopr);
        frame.getContentPane().add(panel,BorderLayout.WEST);
        frame.getContentPane().add(panel2,BorderLayout.EAST);
        frame.getContentPane().add(panel1);
        frame.getContentPane().add(panel3,BorderLayout.NORTH);
        frame.setVisible(true);
        fs1.setVisible(false);
        fs2.setVisible(false);
        fs3.setVisible(false);
        fs4.setVisible(false);
        fs5.setVisible(false);
        sas.setVisible(false);
        sas1.setVisible(false);
        ov.setVisible(false);
        vopr.setVisible(false);



        fs1.addMouseListener(new ClickListener1());
        fs2.addMouseListener(new ClickListener2());
        fs3.addMouseListener(new ClickListener3());
        fs4.addMouseListener(new ClickListener4());
        fs5.addMouseListener(new ClickListener5());
        fs6.addMouseListener(new ClickListener6());
        fs7.addMouseListener(new ClickListener7());
    }
    private class ClickListener7 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            System.exit(0);
        }
        public void mouseEntered (MouseEvent e) {
            fs7.setBackground(Color.lightGray);

        }
        public void mouseExited (MouseEvent e) {
            fs7.setBackground(Color.WHITE);

        }
    }
    private class ClickListener6 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            fs6.setVisible(false);
            fs1.setVisible(true);
            fs2.setVisible(true);
            fs3.setVisible(true);
            fs4.setVisible(true);
            fs5.setVisible(true);
            sas.setVisible(true);
            sas1.setVisible(true);
            vopr.setVisible(true);

            while(kf <1) {
                indtp[kf] = indtx1[(int) (Math.random() * 5)];
                if (indtx[indtp[kf]] != 0) {
                    indtx[indtp[kf]] = 0;
                    km=indtp[kf];
                    kf++;
                }
            }
            while (k<4) {
                indx[k] = indc[(int) (Math.random() * 4)];
                if (ind[indx[k]] != 0) {
                    ind[indx[k]] = 0;
                    k++;
                }
            }
            vopr.setText(vopro[km]);
            sas.setText("Ваш ответ?");
            fs1.setText(af[indx[0]+km*sg]);
            fs1.setBackground(Color.WHITE);
            fs2.setText(af[indx[1]+km*sg]);
            fs2.setBackground(Color.WHITE);
            fs3.setText(af[indx[2]+km*sg]);
            fs3.setBackground(Color.WHITE);
            fs4.setText(af[indx[3]+km*sg]);
            fs4.setBackground(Color.WHITE);
            gs = 0;
            k=0;
            kf=0;
            ind[0] = 1;
            ind[1] = 2;
            ind[2] = 3;
            ind[3] = 4;
        }
    }

    private class ClickListener1 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            gs++;
            if ((indx[0]+1) %4 == 0) {
                fs1.setBackground(Color.GREEN);
                sas.setText("ВЕРНО");
                if (prav <1){
                    och+=50;
                    String bax = Integer.toString(och);
                    sas1.setText("Счёт = "+bax);
                    prav++;
                }
            } else{
                fs1.setBackground(Color.RED);
                sas.setText("НЕВЕРНО");
                prav++;
            }
        }
        public void mouseEntered (MouseEvent e) {
            if (gs ==0) {
                fs1.setBackground(Color.lightGray);
            }
        }
        public void mouseExited (MouseEvent e) {
            if (gs ==0) {
                fs1.setBackground(Color.WHITE);
            }
        }
    }
    private class ClickListener2 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            gs++;
            if ((indx[1]+1) %4 == 0) {
                fs2.setBackground(Color.GREEN);
                sas.setText("ВЕРНО");
                if (prav <1){
                    och+=50;
                    String bax = Integer.toString(och);
                    sas1.setText("Счёт = "+bax);
                    prav++;
                }
            }
            else{
                fs2.setBackground(Color.RED);
                sas.setText("НЕВЕРНО");
                prav++;
            }
        }
        public void mouseEntered (MouseEvent e) {
            if (gs ==0) {
                fs2.setBackground(Color.lightGray);
            }
        }
        public void mouseExited (MouseEvent e) {
            if (gs ==0) {
                fs2.setBackground(Color.WHITE);
            }
        }
    }
    private class ClickListener3 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            gs++;
            if ((indx[2]+1) %4 ==0) {
                fs3.setBackground(Color.GREEN);
                sas.setText("ВЕРНО");
                if (prav <1){
                    och+=50;
                    String bax = Integer.toString(och);
                    sas1.setText("Счёт = "+bax);
                    prav++;
                }
            }
            else{
                fs3.setBackground(Color.RED);
                sas.setText("НЕВЕРНО");
                prav++;
            }
        }
        public void mouseEntered (MouseEvent e) {
            if (gs ==0) {
                fs3.setBackground(Color.lightGray);
            }
        }
        public void mouseExited (MouseEvent e) {
            if (gs ==0) {
                fs3.setBackground(Color.WHITE);
            }
        }
    }
    private class ClickListener4 extends MouseAdapter{
        @Override

        public void mouseClicked (MouseEvent e) {
            gs++;
            if ((indx[3]+1) %4 == 0) {
                fs4.setBackground(Color.GREEN);
                sas.setText("ВЕРНО");
                if (prav <1){
                    och+=50;
                    String bax = Integer.toString(och);
                    sas1.setText("Счёт = "+bax);
                    prav++;
                }
            } else{
                fs4.setBackground(Color.RED);
                sas.setText("НЕВЕРНО");
                prav++;
            }
        }
        public void mouseEntered (MouseEvent e) {
            if (gs ==0) {
                fs4.setBackground(Color.lightGray);
            }
        }
        public void mouseExited (MouseEvent e) {
            if (gs ==0) {
                fs4.setBackground(Color.WHITE);
            }
        }
    }
    private class ClickListener5 extends MouseAdapter{
        @Override
        public void mouseClicked (MouseEvent e) {
            ex++;
            if (ex==5){
                sas.setText("КОНЕЦ ИГРЫ");
                sas.setVisible(false);
                sas.setLocation(500,500);
                fs1.setVisible(false);
                fs2.setVisible(false);
                fs3.setVisible(false);
                fs4.setVisible(false);
                fs5.setVisible(false);
                vopr.setVisible(false);
                ov.setVisible(true);
                ov.setLocation(700,500);
            }
            if (ex<5) {
                while (kf < 1) {
                    indtp[kf] = indtx1[(int) (Math.random() * 5)];
                    if (indtx[indtp[kf]] != 0) {
                        indtx[indtp[kf]] = 0;
                        km = indtp[kf];
                        kf++;
                    }
                }
                while (k < 4) {
                    indx[k] = indc[(int) (Math.random() * 4)];
                    if (ind[indx[k]] != 0) {
                        ind[indx[k]] = 0;
                        k++;
                    }
                }
                vopr.setText(vopro[km]);
                sas.setText("Ваш ответ?");
                fs1.setText(af[indx[0] + km * sg]);
                fs1.setBackground(Color.WHITE);
                fs2.setText(af[indx[1] + km * sg]);
                fs2.setBackground(Color.WHITE);
                fs3.setText(af[indx[2] + km * sg]);
                fs3.setBackground(Color.WHITE);
                fs4.setText(af[indx[3] + km * sg]);
                fs4.setBackground(Color.WHITE);
                gs = 0;
                k = 0;
                kf = 0;
                ind[0] = 1;
                ind[1] = 2;
                ind[2] = 3;
                ind[3] = 4;
                prav=0;


            }
        }
    }
    public static void main(String[] args) {
        pakk sw = new pakk();

    }
}
