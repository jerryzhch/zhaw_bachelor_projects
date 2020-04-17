package ch.zhaw.pm2.multichat.protocol.observerpattern;

import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;

import java.util.ArrayList;
import java.util.List;

public class StateSubject implements Subject {

    private ConnectionHandler.State newState;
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
            observer.updateState(newState);
        }
    }

    public void update(ConnectionHandler.State newState) {
        this.newState = newState;
        notifyObservers();
    }
}
