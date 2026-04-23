package com.niit.Chapter5;

import javax.swing.*;
import java.awt.*;

public class ColorLabel extends JFrame {
    public ColorLabel(String title) {
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);

        ColorShow a1 = new ColorShow("1", Color.YELLOW);
        ColorShow a2 = new ColorShow("2", Color.GREEN);
        ColorShow a3 = new ColorShow("3", Color.LIGHT_GRAY);
        ColorShow a4 = new ColorShow("4", Color.CYAN);

     /*   JLabel a2 = new JLabel("2");
        a2.setOpaque(true);
        a2.setBackground(Color.GREEN);
        a2.setPreferredSize(new Dimension(60, 30));
        a2.setHorizontalAlignment(SwingConstants.CENTER);*/


        root.add(a1);
        root.add(a2);
        root.add(a3);
        root.add(a4);
    }

    private static class ColorShow extends JLabel {
        public ColorShow(String text, Color bgColor) {
            this.setText(text);
            this.setOpaque(true);
            this.setBackground(bgColor);
            this.setPreferredSize(new Dimension(60, 30));
            this.setHorizontalAlignment(SwingConstants.CENTER);
        }
    }
}