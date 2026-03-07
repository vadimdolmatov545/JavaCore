package lesson8.classwork.homework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class TestButton extends JFrame {

    private int value;
//    protected int number = 1;

    public TestButton (int initialValue) {
        setTitle("Test window");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setBounds(300,300,500,400);
        Font font = new Font ("Arial",Font.BOLD,32);

        JLabel counterValueView = new JLabel();
        counterValueView.setFont(font);
        counterValueView.setHorizontalAlignment(SwingConstants.CENTER);
        add(counterValueView,BorderLayout.CENTER);

        value = initialValue;


        counterValueView.setText(String.valueOf(value));

        JButton decrementButton = new JButton("<");
        decrementButton.setFont(font);
        add(decrementButton,BorderLayout.WEST);
        JButton incrementButton = new JButton(">");
        incrementButton.setFont(font);
        add(incrementButton,BorderLayout.EAST);
        decrementButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                value--;
                counterValueView.setText(String.valueOf(value));
            }
        });
        incrementButton.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent actionEvent){
//               value = number;
               value++;


               counterValueView.setText(String.valueOf(value));

           }
        });


        JButton button = new JButton("Сброс");
        button.setFont(font);
        add(button, BorderLayout.SOUTH);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                value = 0;
                counterValueView.setText(String.valueOf(value));
            }
        });




        JTextField textField = new JTextField();
        add(textField, BorderLayout.NORTH);
        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(textField.getText());
//                int i = 0;
//                value = Integer.parseInt(String.valueOf(textField.getText()));
                value = Integer.parseInt((textField.getText()));
//                counterValueView.setText(String.valueOf(value));
//                value = value + i;

            }
        });{

        }
        setVisible(true);


    }

    public static void main(String[] args) {
        new TestButton(0);
    }

}
