package com.niit.Chapter4;

import javax.swing.*;

public class Test {
    public static void main(String[] args) {
//        JFrame指一个窗口,构造方法的参数为窗口标题
        Lambda incident = new Lambda("哈哈");
//        当关闭窗口时，退出整个程序（在Swing高级篇教程中会介绍）
        incident.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        设置窗口大小
        incident.setSize(400, 300);
//        显示窗口
        incident.setVisible(true);
    }
}
