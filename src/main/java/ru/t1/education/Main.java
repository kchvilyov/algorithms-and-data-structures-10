package ru.t1.education;

import javax.swing.*;
import java.awt.*;

// Пример приложения: два поля синхронизированы через одну модель
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Создаём модель
            Model model = new Model();

            // Создаём ViewModel
            ViewModel viewModel = new ViewModel(model);

            // Окно
            JFrame frame = new JFrame("MVVM Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(3, 1, 10, 10));
            frame.setSize(400, 200);
            frame.setLocationRelativeTo(null);

            // Два синхронизированных поля
            TextFieldBinding field1 = new TextFieldBinding(viewModel);
            TextFieldBinding field2 = new TextFieldBinding(viewModel);

            // Кнопка сброса
            JButton resetButton = new JButton("Reset");
            resetButton.addActionListener(e -> viewModel.setText(""));

            frame.add(new JLabel("Field 1:", SwingConstants.CENTER));
            frame.add(field1);
            frame.add(new JLabel("Field 2:", SwingConstants.CENTER));
            frame.add(field2);
            frame.add(new JLabel("Action:", SwingConstants.CENTER));
            frame.add(resetButton);

            frame.setVisible(true);
        });
    }
}