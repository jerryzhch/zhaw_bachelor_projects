package ch.zhaw.pm2.multichat.protocol.observerpattern;

/**
 * The Subject interface defines the general fields of a subject class
 *
 * @author: egolfmar (Egolf, Marc)
 */
public interface Subject {
    /**
     * Registers an observer
     *
     * @param observer is the context of the object which wants to observe the subject
     */
    public void registerObserver(Observer observer);

    /**
     * Unregisters an observer
     *
     * @param observer is the context of the object which wants to unregister from observing the subject
     */
    public void removeObserver(Observer observer);

    /**
     * Notifies all registered observers
     *
     */
    public void notifyObservers();
}
