package calculator;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    JButton clear, sub, add, mul, div, mod;
    JLabel l1, l2, l3;
    JTextField t1, t2, t3;

    Calculator() {
        this.setTitle("Calculator");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(new GridLayout(6, 2));

        clear = new JButton("clear");
        sub = new JButton("-");
        add = new JButton("+");
        mul = new JButton("*");
        div = new JButton("/");
        mod = new JButton("%");

        clear.addActionListener(this);
        sub.addActionListener(this);
        add.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        mod.addActionListener(this);

        l1 = new JLabel("First Num");
        l2 = new JLabel("Second Num");
        l3 = new JLabel("Result");

        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t3 = new JTextField(10);
        t3.setEditable(false);

        this.add(l1);
        this.add(t1);
        this.add(l2);
        this.add(t2);
        this.add(l3);
        this.add(t3);
        this.add(add);
        this.add(sub);
        this.add(div);
        this.add(mul);
        this.add(mod);
        this.add(clear);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clear) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
            return;
        }

        String s1 = t1.getText().trim();
        String s2 = t2.getText().trim();
        if (s1.isEmpty() || s2.isEmpty()) {
            t3.setText("Enter Numbers");
            return;
        }

        int num1, num2;
        try {
            num1 = Integer.parseInt(s1);
            num2 = Integer.parseInt(s2);
        } catch (NumberFormatException ex) {
            t3.setText("Invalid Input");
            return;
        }

        int result = 0;
        if (e.getSource() == add) {
            result = num1 + num2;
        } else if (e.getSource() == sub) {
            result = num1 - num2;
        } else if (e.getSource() == mul) {
            result = num1 * num2;
        } else if (e.getSource() == mod) {
            if (num2 == 0) {
                t3.setText("Cannot mod by zero");
                return;
            }
            result = num1 % num2;
        } else if (e.getSource() == div) {
            if (num2 == 0) {
                t3.setText("Cannot divide by zero");
                return;
            }
            result = num1 / num2;
        }

        t3.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new Calculator();
    }
}