package ch.zhaw.pm2.multichat.protocol.observerpattern;

import java.util.ArrayList;
import java.util.List;

/**
 * The HandlerSubject class handles the observers for any messages that have to be written into the chat window
 *
 * @author: egolfmar (Egolf, Marc)
 */
public class HandlerSubject implements Subject {

    private String type;
    private String message;
    private String sender;
    private String receiver;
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
            observer.updateHandler(type, message, sender, receiver);
        }
    }

    /**
     * Updates the data fields and initiates the notification of the observers
     *
     * @param type     The type of the message
     * @param message  The body/payload of the message
     * @param sender   The username of the sender
     * @param receiver The username of the receiver(s)
     */
    public void update(String type, String message, String sender, String receiver) {
        this.type = type;
        this.message = message;
        this.sender = sender;
        this.receiver = receiver;
        notifyObservers();
    }
}
