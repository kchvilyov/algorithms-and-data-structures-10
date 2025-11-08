package ru.t1.education;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

public class ViewModelTest {
    private Model model;
    private ViewModel viewModel;
    private AtomicReference<String> lastEventValue;

    @BeforeEach
    void setUp() {
        model = new Model();
        viewModel = new ViewModel(model);
        lastEventValue = new AtomicReference<>();
        PropertyChangeListener listener = (PropertyChangeEvent evt) -> {
            if (Model.TEXT_PROPERTY.equals(evt.getPropertyName())) {
                lastEventValue.set((String) evt.getNewValue());
            }
        };
        model.addPropertyChangeListener(listener);
    }

    @Test
    void shouldUpdateModelWhenSetText() {
        viewModel.setText("Hello");
        assertEquals("Hello", model.getText());
    }

    @Test
    void shouldFirePropertyChangeWhenTextChanges() {
        viewModel.setText("World");
        assertEquals("World", lastEventValue.get());
    }

    @Test
    void shouldUpdateViewModelWhenModelChanges() {
        model.setText("Direct");
        assertEquals("Direct", viewModel.getText());
    }
}