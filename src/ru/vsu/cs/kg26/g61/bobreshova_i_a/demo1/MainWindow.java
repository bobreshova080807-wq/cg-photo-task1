package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JPanel paintArea;
    private DrawPanel dp;

    public MainWindow() {
        contentPane = new JPanel(new BorderLayout());
        paintArea = new JPanel(new BorderLayout());
        buttonOK = new JButton("OK");
        buttonCancel = new JButton("Cancel");

        setContentPane(contentPane);

        dp = new DrawPanel();
        dp.setPreferredSize(new Dimension(2000, 1300)); // Фиксированный размер сцены
        paintArea.add(dp, BorderLayout.CENTER);
        contentPane.add(paintArea, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(buttonOK);
        buttonPanel.add(buttonCancel);
        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(e -> dispose());
        buttonCancel.addActionListener(e -> dispose());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow frame = new MainWindow();
            frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
            frame.pack(); // Размер окна подстраивается под содержимое (2000x1300 + кнопки)
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}