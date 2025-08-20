package zhavoronkov;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Java4 extends JFrame {

    public Java4() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Верхняя панель
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(new JLabel("Главное меню"));
        topPanel.add(new JSeparator(SwingConstants.HORIZONTAL));
        topPanel.add(new JLabel("Панель инструментов"));

        // Панель в верхней части экрана
        JPanel topContainerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topContainerPanel.add(topPanel);
        add(topContainerPanel, BorderLayout.NORTH);

        // Панель для разделения окна на две части
        JSplitPane splitPane = new JSplitPane();

        // Панель с закладками (справа)
        JTabbedPane tabPane = new JTabbedPane();
        JTextArea textArea = new JTextArea(Text());
        JScrollPane textAreaScrollPane = new JScrollPane(textArea);
        tabPane.addTab("Правда", textAreaScrollPane);

        // Панель с флажками (справа)
        JPanel checkPanel = new JPanel();
        checkPanel.setLayout(new BoxLayout(checkPanel, BoxLayout.Y_AXIS));
        checkPanel.add(new JCheckBox("С колесами"));
        checkPanel.add(new JCheckBox("С дверями"));
        checkPanel.add(new JCheckBox("С крышой"));
        checkPanel.add(new JRadioButton("Радиокнопка"));
        tabPane.addTab("Комплектация машины", checkPanel);

        // Панель инструментов
        JToolBar toolBar = new JToolBar("");
        JPanel toolPanel = new JPanel();
        // Добавление выпадающего меню
        add(toolPanel, BorderLayout.NORTH);
        toolPanel.add(new JLabel("Гарниры"));
        String[] items = {"Плов", "Рататуй", "Капоната"};
        JComboBox<String> comboBox = new JComboBox<>(items);
        toolPanel.add(comboBox);
        toolBar.add(toolPanel);
        tabPane.addTab("Меню", toolBar);

        add(toolPanel, BorderLayout.NORTH);
        toolPanel.add(new JLabel("Основное"));
        String[] items1 = {"Стейк рибай", "Фрикасе", "Гуляш"};
        JComboBox<String> comboBox1 = new JComboBox<>(items1);
        toolPanel.add(comboBox1);
        toolBar.add(toolPanel);
        tabPane.addTab("Меню", toolBar);

        // Закладка 4 - Меню
        JMenu menu = new JMenu("Указатель");
        JMenuItem menuItem1 = new JMenuItem("Направо пойдешь");
        JMenuItem menuItem2 = new JMenuItem("Налево пойдешь");
        menu.add(menuItem1);
        menu.add(menuItem2);
        // Обработчик события для пункта меню 1
        menuItem1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Java4.this, "Станешь богатым");
            }
        });
        // Обработчик события для пункта меню 2
        menuItem2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Java4.this, "Зачет автоматом");
            }
        });
        JPanel menuPanel = new JPanel();
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(menu);
        menuPanel.add(menuBar);
        tabPane.addTab("Распутье", menuPanel);

        // Закладка 5 - JList/JTable
        String[] listData = {"Оценка: 1", "Оценка: 2", "Оценка: 3", "Оценка: 4", "Оценка: 5"};
        JList<String> list = new JList<>(listData);
        String[] columnNames = {"Блюдо", "Грамовка", "Цена"};
        Object[][] rowData = {
                {"Стейк рибай", "600 гр", "1500 руб"},
                {"Фрикасе", "450 гр", "650 руб"},
                {"Гуляш", "450 гр", "400 руб"},
                {"Плов", "200 гр", "150 руб"},
                {"Рататуй", "150 гр", "250 руб"},
                {"Капоната", "200 гр", "300 руб"}
        };
        DefaultTableModel tableModel = new DefaultTableModel(rowData, columnNames);
        JTable table = new JTable(tableModel);
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.add(new JLabel("JList"));
        listPanel.add(list);
        listPanel.add(Box.createVerticalStrut(10));
        listPanel.add(new JLabel("JTable "));
        listPanel.add(new JScrollPane(table));
        tabPane.addTab("Список", listPanel);



        splitPane.setRightComponent(tabPane);

        // Панель с текстовыми заголовками и JTree (слева)
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.add(new JLabel("JTree      "));

        DefaultMutableTreeNode root = new DefaultMutableTreeNode("заяй");
        DefaultMutableTreeNode l2 = new DefaultMutableTreeNode("утка");
        DefaultMutableTreeNode l3 = new DefaultMutableTreeNode("яблоко");
        root.add(l2);
        root.add(l3);

        JTree tree = new JTree(root);
        DefaultMutableTreeNode newNode = new DefaultMutableTreeNode("яйцо");
        l2.add(newNode);
        leftPanel.add(new JScrollPane(tree));

        splitPane.setLeftComponent(leftPanel);

        // Добавление разделенных панелей в основное окно
        JPanel scrollPanel = new JPanel(new BorderLayout());
        scrollPanel.add(splitPane);
        JScrollPane scroll = new JScrollPane(scrollPanel, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        add(scroll);

        setSize(1000, 900);
        setVisible(true);
    }

    private String Text() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < 50; i++) {
            text.append("Митрошин молодец! Митрошин молодец! Митрошин молодец! Митрошин молодец! Митрошин молодец! Митрошин молодец! Митрошин молодец! Митрошин молодец!\n");
        }
        return text.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Java4());
    }
}
