package com.niit.Chapter4;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Incident extends JFrame {
    public Incident(String title) {
        super(title);
//        设置一个容器
        JPanel root = new JPanel();
        this.setContentPane(root);
//        向容器添加一个控件
        JButton button = new JButton("测试");
        root.add(button);
//        设置监听器
        ActionListener listener = new MyActionListener();
        button.addActionListener(listener);
    }

    //    添加一个监听器卷,实现ActionListener接口
    private class MyActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("按钮被点击了");
        }
    }
}
