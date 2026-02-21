package com.lms.observer;

public class PatronNotifier implements Observer {

    @Override
    public void update(String patronId, String isbn) {
        System.out.println("Notification: Patron " + patronId +
                " — Book with ISBN " + isbn + " is now available.");
    }
}
