package org.example;

import javafx.beans.property.*;

public class Student {

    private IntegerProperty id;
    private StringProperty name;
    private StringProperty major;

    public Student(int id, String name, String major) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.major = new SimpleStringProperty(major);
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty majorProperty() {
        return major;
    }
}
