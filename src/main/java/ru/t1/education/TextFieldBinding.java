package ru.t1.education;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

// Обёртка для JTextField, привязывающая его к ViewModel
// Это позволяет легко связать текстовое поле с моделью
public class TextFieldBinding extends JTextField {
    private final ViewModel viewModel;

    public TextFieldBinding(ViewModel viewModel) {
        this.viewModel = viewModel;
        updateTextFromModel();
        bindToModel();
    }

    private void updateTextFromModel() {
        setText(viewModel.getText() == null ? "" : viewModel.getText());
    }

    private void bindToModel() {
        // Слушаем изменения в текстовом поле
        // Это позволяет обновлять модель при изменении текста в текстовом поле
        getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { updateModel(); }
            @Override
            public void removeUpdate(DocumentEvent e) { updateModel(); }
            @Override
            public void changedUpdate(DocumentEvent e) { updateModel(); }
        });

        // Слушаем изменения в модели
        viewModel.addModelListener(evt -> {
            // Обновляем текстовое поле, если изменился текст в модели
            if (Model.TEXT_PROPERTY.equals(evt.getPropertyName())) {
                // Используем invokeLater для обновления в потоке Swing
                // Это нужно, чтобы не блокировать GUI при обновлении текста
                // Обновление текста в Swing не должно вызывать исключений
                // и должно быть потокобезопасным.
                // Это важно, если мы используем Swing в нескольких потоках.
                // Например, если мы используем Swing в приложении с GUI и в потоке сервера.
                // В этом случае, мы можем получить исключение, если обновить текст в потоке сервера.
                // Это связано с тем, что Swing не потокобезопасен.
                SwingUtilities.invokeLater(this::updateTextFromModel);
            }
        });
    }

    private void updateModel() {
        String newValue = getText();
        // Обновляем модель только, если значение изменилось
        if (!newValue.equals(viewModel.getText())) {
            // Обновление модели не должно вызывать исключений
            // и должно быть потокобезопасным.
            // Это важно, если мы используем Swing в нескольких потоках.
            // Например, если мы используем Swing в приложении с GUI и в потоке сервера.
            // В этом случае, мы можем получить исключение, если обновить модель в потоке сервера.
            // Это связано с тем, что Swing не потокобезопасен.
            viewModel.setText(newValue);
        }
    }
}