package ru.t1.education;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

// Обёртка для JTextField, привязывающая его к ViewModel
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
            if (Model.TEXT_PROPERTY.equals(evt.getPropertyName())) {
                SwingUtilities.invokeLater(this::updateTextFromModel);
            }
        });
    }

    private void updateModel() {
        String newValue = getText();
        if (!newValue.equals(viewModel.getText())) {
            viewModel.setText(newValue);
        }
    }
}