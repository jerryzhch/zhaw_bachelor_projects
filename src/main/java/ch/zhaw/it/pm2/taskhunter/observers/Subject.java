package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;

import java.math.BigDecimal;
import java.util.Map;

/**
 * The Subject interface defines the general fields of a subject class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface Subject<T, O> {
    /**
     * Registers an observer
     *
     * @param observer is the context of the object which wants to observe the subject
     */
    void registerObserver(Observer<T, O> observer);

    /**
     * Unregisters an observer
     *
     * @param observer is the context of the object which wants to unregister from observing the subject
     */
    void removeObserver(Observer<T, O> observer);

    /**
     * Notifies all registered observers
     */
    Map<T, O> notifyObservers();

    /**
     * Notifies all registered observers
     */
    O notifyObservers(T id);

    /**
     * Notifies all registered observers
     */
    boolean notifyObservers(T id, O organzitationModel);
}
