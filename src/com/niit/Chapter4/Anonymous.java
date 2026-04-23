package com.niit.Chapter4;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Anonymous extends JFrame {
    JLabel timeLabel = new JLabel("00:00:00");
    public  Anonymous (String title){
        super(title);
        JPanel root = new JPanel();
        this.setContentPane(root);
        JButton button = new JButton("测试");
        root.add(button);
        root.add(timeLabel);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("按钮被点击了");
                showTime();
            }
        });
    }

    public void showTime(){
//        取得当前时间
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String s = sdf.format(new Date());
        System.out.println(s);
//        设置显示
        timeLabel.setText(s);
    }
}
