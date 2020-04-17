package ch.zhaw.pm2.multichat.protocol.observerpattern;

import ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler;

import java.util.ArrayList;
import java.util.List;

/**
 * The StateSubject class handles the observers for any status changes of the chat client
 *
 * @author: egolfmar (Egolf, Marc)
 */
public class StateSubject implements Subject {

    private ConnectionHandler.State newState;
    private List<Observer> listOfObservers = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer observer) {
        this.listOfObservers.add(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer observer) {
        this.listOfObservers.remove(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void notifyObservers() {
        for (Observer observer : listOfObservers) {
            observer.updateState(newState);
        }
    }

    /**
     * Updates the data fields and initiates the notification of the observers
     *
     * @param newState is the new state of the chat client
     */
    public void update(ConnectionHandler.State newState) {
        this.newState = newState;
        notifyObservers();
    }
}
