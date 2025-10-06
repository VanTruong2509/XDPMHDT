package org.example.model;

public class Survey {
    private String name;
    private String purpose;

    public Survey(String name, String purpose) {
        this.name = name;
        this.purpose = purpose;
    }

    public String getName() {
        return name;
    }

    public String getPurpose() {
        return purpose;
    }

    @Override
    public String toString() {
        return "Survey{" +
                "name='" + name + '\'' +
                ", purpose='" + purpose + '\'' +
                '}';
    }
}
