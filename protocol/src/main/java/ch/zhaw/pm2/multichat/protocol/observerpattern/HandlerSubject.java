package ch.zhaw.pm2.multichat.protocol.observerpattern;

import java.util.ArrayList;
import java.util.List;

public class HandlerSubject implements Subject {

    private String type;
    private String message;
    private String sender;
    private String receiver;
    private List<Observer> listOfObservers = new ArrayList<>();

    @Override
    public void registerObserver(Observer observer) {
        this.listOfObservers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        this.listOfObservers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : listOfObservers) {
            observer.updateHandler(type, message, sender, receiver);
        }
    }

    public void update(String type, String message, String sender, String receiver) {
        this.type = type;
        this.message = message;
        this.sender = sender;
        this.receiver = receiver;
        notifyObservers();
    }
}
