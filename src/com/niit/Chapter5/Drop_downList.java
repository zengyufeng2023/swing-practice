package com.niit.Chapter5;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Drop_downList extends JFrame {
    //        定义一个下拉列表
    JComboBox<String> comboBox = new JComboBox<>();

    public Drop_downList(String title) {
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);


        root.add(comboBox);
//        添加项
        comboBox.addItem("red");
        comboBox.addItem("blue");
        comboBox.addItem("green");
//        初始化
        comboBox.setSelectedIndex(2);

//        添加按钮
        JButton button = new JButton("hello");
        root.add(button);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                test();
            }
        });
    }

    public void test() {
//        当前选中的项
        int select = comboBox.getSelectedIndex();
        System.out.println(select);
//        获取数量
        int count = comboBox.getItemCount();
//        获取下标的值
        String value = comboBox.getItemAt(0);
        System.out.println(count + value);

    }

}
