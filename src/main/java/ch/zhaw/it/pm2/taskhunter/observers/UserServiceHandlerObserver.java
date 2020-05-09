package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;

/**
 * The UserServiceHandlerObserver interface defines the general fields of an observer class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface UserServiceHandlerObserver {
    /**
     * Triggers creation or update of a user
     *
     * @param userModel is a {@link UserModel} instance
     */
    void updateServiceHandler(UserModel userModel);
}
