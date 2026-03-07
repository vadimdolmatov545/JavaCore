package lesson8.classwork.example;

import javax.swing.*;
import java.awt.*;

public class Example1 {

    static class MyWindow extends JFrame {
        public MyWindow() {
            setTitle("My Window");
            setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // при нажатии кнопки Х закрывается приложение
            setLocationRelativeTo(null);
            setSize(400,400);
            setLocation(300,300); // расположение при открытии приложения на ПК
//            setBounds(2400,300,400,400);
            setVisible(true); // отобразить приложение

            JButton northButton = new JButton("North");
            add(northButton, BorderLayout.CENTER);

        }

    }

    public static void main(String[] args) {
        new MyWindow();

    }





}
