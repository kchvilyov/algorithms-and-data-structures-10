package ru.t1.education;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

// Это класс модели, который будет хранить текст и генерировать события при изменении текста.
public class Model {
    public static final String TEXT_PROPERTY = "text";
    //Это свойство будет хранить текст модели.
    private String text;
    // Это свойство будет генерировать события при изменении
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public String getText() {
        return text;
    }

    public void setText(String text) {
        String oldValue = this.text;
        this.text = text;
        support.firePropertyChange(TEXT_PROPERTY, oldValue, text);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
}