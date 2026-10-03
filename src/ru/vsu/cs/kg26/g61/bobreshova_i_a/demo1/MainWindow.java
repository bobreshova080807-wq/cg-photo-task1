package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JDialog {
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
        setModal(true);

        dp = new DrawPanel();
        dp.setPreferredSize(new Dimension(1800, 1200));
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
            MainWindow dialog = new MainWindow();
            dialog.pack();
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        });
    }
}