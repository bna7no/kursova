package rsa;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigInteger;
import java.util.List;

public class RSAGUI extends JFrame {

    private RSAKeyPair keys;
    private List<BigInteger> cipherText;

    private JTextArea inputArea;
    private JTextArea outputArea;

    Color menuColor = new Color(30, 30, 40);
    Color bgColor = new Color(240, 240, 240);
    Color buttonColor = new Color(40, 120, 200);

    public RSAGUI() {

        setTitle("RSA шифрування");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);

        mainPanel.add(leftMenu(), BorderLayout.WEST);
        mainPanel.add(mainContent(), BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel leftMenu() {

        JPanel menu = new JPanel();

        menu.setBackground(menuColor);
        menu.setPreferredSize(new Dimension(220, 0));
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel title = new JLabel("RSA меню");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btn512 = makeButton("Ключ 512 біт");
        JButton btn1024 = makeButton("Ключ 1024 біт");
        JButton btn2048 = makeButton("Ключ 2048 біт");
        JButton btnEncrypt = makeButton("Зашифрувати");
        JButton btnDecrypt = makeButton("Розшифрувати");
        JButton btnSwap = makeButton("Поміняти місцями");
        JButton btnTest = makeButton("Перевірка");

        btn512.addActionListener(e -> generateKeys(512));
        btn1024.addActionListener(e -> generateKeys(1024));
        btn2048.addActionListener(e -> generateKeys(2048));
        btnEncrypt.addActionListener(e -> encryptText());
        btnDecrypt.addActionListener(e -> decryptText());
        btnSwap.addActionListener(e -> swapText());
        btnTest.addActionListener(e -> runTest());

        menu.add(title);
        menu.add(Box.createVerticalStrut(25));

        menu.add(btn512);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btn1024);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btn2048);

        menu.add(Box.createVerticalStrut(25));

        menu.add(btnEncrypt);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnDecrypt);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnSwap);
        menu.add(Box.createVerticalStrut(10));
        menu.add(btnTest);

        return menu;
    }

    private JPanel mainContent() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(bgColor);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Програма для RSA шифрування");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.BLACK);

        inputArea = new JTextArea();
        outputArea = new JTextArea();

        inputArea.setFont(new Font("Arial", Font.PLAIN, 16));
        outputArea.setFont(new Font("Arial", Font.PLAIN, 16));

        inputArea.setLineWrap(true);
        outputArea.setLineWrap(true);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        textPanel.setBackground(bgColor);

        textPanel.add(textBlock("Введення тексту", inputArea));
        textPanel.add(textBlock("Результат", outputArea));

        panel.add(title, BorderLayout.NORTH);
        panel.add(textPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel textBlock(String name, JTextArea area) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel label = new JLabel(name);
        label.setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scroll = new JScrollPane(area);

        panel.add(label, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JButton makeButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(buttonColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        return button;
    }

    private void generateKeys(int bits) {

        long start = System.currentTimeMillis();

        keys = RSAService.generateKeys(bits);

        long end = System.currentTimeMillis();

        outputArea.setText("Ключі створено\n\n"
                + "Розмір ключа: " + bits + " біт\n"
                + "Час створення: " + (end - start) + " мс");
    }

    private void encryptText() {

        if (keys == null) {
            JOptionPane.showMessageDialog(this, "Спочатку створіть ключі.");
            return;
        }

        String text = inputArea.getText();

        if (text.equals("")) {
            JOptionPane.showMessageDialog(this, "Введіть текст.");
            return;
        }

        cipherText = RSAService.encrypt(text, keys.getE(), keys.getN());

        outputArea.setText("Зашифрований текст:\n\n"
                + RSAService.cipherToString(cipherText));
    }

    private void decryptText() {

        if (keys == null || cipherText == null) {
            JOptionPane.showMessageDialog(this, "Немає даних для розшифрування.");
            return;
        }

        String result = RSAService.decrypt(cipherText, keys.getD(), keys.getN());

        outputArea.setText("Розшифрований текст:\n\n" + result);
    }

    private void swapText() {

        String temp = outputArea.getText();

        inputArea.setText(temp);
        outputArea.setText("");
    }

    private void runTest() {

        RSAKeyPair testKeys = RSAService.generateKeys(512);

        String text = "Тест RSA";

        List<BigInteger> cipher =
                RSAService.encrypt(text, testKeys.getE(), testKeys.getN());

        String result =
                RSAService.decrypt(cipher, testKeys.getD(), testKeys.getN());

        if (text.equals(result)) {
            outputArea.setText("Перевірка пройдена.");
        } else {
            outputArea.setText("Помилка під час перевірки.");
        }
    }

    public static void main(String[] args) {

        RSAGUI window = new RSAGUI();
        window.setVisible(true);
    }
}