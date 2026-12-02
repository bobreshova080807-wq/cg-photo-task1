package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class MainWindow extends JFrame {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private DrawPanel dp;
    private JSlider zoomSlider;
    private JLabel zoomLabel;

    public MainWindow() {
        contentPane = new JPanel(new BorderLayout());
        buttonOK = new JButton("OK");
        buttonCancel = new JButton("Cancel");
        setContentPane(contentPane);

        dp = new DrawPanel();
        contentPane.add(dp, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        zoomLabel = new JLabel("Масштаб: 100%");
        controlPanel.add(zoomLabel);

        zoomSlider = new JSlider(20, 300, 100);
        zoomSlider.setMajorTickSpacing(50);
        zoomSlider.setMinorTickSpacing(10);
        zoomSlider.setPaintTicks(true);
        zoomSlider.setPaintLabels(true);
        zoomSlider.setPreferredSize(new Dimension(300, 40));

        zoomSlider.addChangeListener(e -> {
            int value = zoomSlider.getValue();
            double zoom = value / 100.0;
            zoomLabel.setText("Масштаб: " + value + "%");
            dp.setManualZoom(zoom);
        });

        controlPanel.add(zoomSlider);

        JButton btnMinus = new JButton("-");
        JButton btnPlus = new JButton("+");
        JButton btnReset = new JButton("Сброс");

        btnMinus.addActionListener(e -> zoomSlider.setValue(Math.max(20, zoomSlider.getValue() - 10)));
        btnPlus.addActionListener(e -> zoomSlider.setValue(Math.min(300, zoomSlider.getValue() + 10)));
        btnReset.addActionListener(e -> zoomSlider.setValue(100));

        controlPanel.add(btnMinus);
        controlPanel.add(btnReset);
        controlPanel.add(btnPlus);

        contentPane.add(controlPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(buttonOK);
        buttonPanel.add(buttonCancel);
        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        buttonOK.addActionListener(e -> dispose());
        buttonCancel.addActionListener(e -> dispose());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {

                dp.repaint();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow frame = new MainWindow();
            frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
            frame.setSize(1800, 1300);
            frame.setLocationRelativeTo(null);
            frame.setTitle("Масштабируемая сцена Polaroid");
            frame.setVisible(true);
        });
    }
}