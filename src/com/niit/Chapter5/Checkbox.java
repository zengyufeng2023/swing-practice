package com.niit.Chapter5;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Checkbox extends JFrame {
    //    创建复选框控件
//    构造参数里边画国以传入一个文本的值
    JCheckBox checkBox = new JCheckBox("hello");
    //    创建按钮控件
    JButton button = new JButton("next");

    public Checkbox(String title) {
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);

//      将复选框加入到容器
        root.add(checkBox);
//        初始化
        checkBox.setSelected(true);

        root.add(button);
//        界面初始化
        checkBox.setSelected(false);
        button.setEnabled(false);

        checkBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (checkBox.isSelected()) {
                    button.setEnabled(true);
                } else {
                    button.setEnabled(false);
                }
            }
        });
    }
}
