package com.niit.Chapter5;

import javax.swing.*;
import java.awt.*;

public class LabelControl extends JFrame {
    public LabelControl(String title) {
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);
        JLabel label = new JLabel();
        root.add(label);

        label.setText("hello");
//        设置样式
        label.setFont(new Font("微软雅黑", Font.PLAIN, 14));
//        设置颜色
        label.setForeground(new Color(255, 255, 0));
//        设置背景色为不透明
        label.setOpaque(true);
        label.setBackground(new Color(0, 255, 0));

//        设置大小
        label.setPreferredSize(new Dimension(160, 20));
//        设置文字对齐方式
        label.setHorizontalAlignment(SwingConstants.CENTER);
    }
}
