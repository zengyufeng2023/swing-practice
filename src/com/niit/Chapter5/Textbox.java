package com.niit.Chapter5;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Textbox extends JFrame {
    JTextField textField = new JTextField(20);

    public Textbox(String title) {
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);

        root.add(textField);
        textField.setText("hello");

        JButton button = new JButton("ok");
        root.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                test();
            }
        });

    }

    public void test() {
        String str = textField.getText();
        System.out.println(str);
    }
}
