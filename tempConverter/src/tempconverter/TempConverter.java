package tempconverter;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TempConverter extends JFrame implements ActionListener {
    JButton convert, clear;
    JLabel lFahrenheit, lCelsius;
    JTextField tFahrenheit, tCelsius;

    public TempConverter() {
        this.setTitle("Temperature Converter");
        this.setSize(400, 150);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // شبكة من 3 صفوف وعمودين
        this.setLayout(new GridLayout(3, 2, 5, 5));

        convert = new JButton("Convert");
        clear = new JButton("Clear");

        convert.addActionListener(this);
        clear.addActionListener(this);

        lFahrenheit = new JLabel(" Fahrenheit (F):");
        lCelsius = new JLabel(" Celsius (C):");

        tFahrenheit = new JTextField(10);
        tCelsius = new JTextField(10);
        tCelsius.setEditable(false);

        this.add(lFahrenheit);
        this.add(tFahrenheit);
        this.add(lCelsius);
        this.add(tCelsius);
        this.add(convert);
        this.add(clear);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new TempConverter();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clear) {
            tFahrenheit.setText("");
            tCelsius.setText("");
            return;
        }

        if (e.getSource() == convert) {
            String sFahrenheit = tFahrenheit.getText();

            if (sFahrenheit.isEmpty()) {
                tCelsius.setText("Enter a value!");
                return;
            }

            try {
                double f = Double.parseDouble(sFahrenheit);
                double c = (f - 32) * 5 / 9;
                tCelsius.setText(String.format("%.2f", c));
            } catch (NumberFormatException ex) {
                tCelsius.setText("Invalid Input!");
            }
        }
    }
}