package org.example.model;

public enum BookStatus {
    AVAILABLE("AVAILABLE"), BORROWED("BORROWED"), COMING_SOON("COMING_SOON");

    public String value;

    BookStatus(String value) {
        this.value = value;
    }
}
