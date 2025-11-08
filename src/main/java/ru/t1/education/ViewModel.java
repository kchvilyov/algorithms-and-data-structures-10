package ru.t1.education;

// ViewModel управляет одной или несколькими моделями
public class ViewModel {
    private final Model model;

    public ViewModel(Model model) {
        this.model = model;
    }

    public String getText() {
        return model.getText();
    }

    public void setText(String text) {
        model.setText(text);
    }

    public void addModelListener(java.beans.PropertyChangeListener listener) {
        model.addPropertyChangeListener(listener);
    }
}