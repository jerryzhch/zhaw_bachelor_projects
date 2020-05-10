package ch.zhaw.it.pm2.taskhunter.observers;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * The OrganizationServiceHandlerObserver interface defines the general fields of an observer class
 *
 * @param <T> type of the handled model object.
 * @author Marc Egolf (egolfmar)
 */
public interface Observer<T, O> {
    /**
     * Triggers creation or update of an given model object
     *
     */
    Map<T, O> updateServiceHandler();
    /**
     * Triggers creation or update of an given model object
     *
     * @param id is a id
     */
    O updateServiceHandler(T id);

    /**
     * Triggers creation or update of an given model object
     *
     * @param model is a {@link T} instance
     */
    boolean updateServiceHandler(T id, O model);
}
