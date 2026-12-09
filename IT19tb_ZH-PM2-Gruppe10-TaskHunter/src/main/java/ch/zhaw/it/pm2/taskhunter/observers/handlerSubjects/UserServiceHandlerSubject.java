package ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.Subject;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@inheritDoc}
 */
public class UserServiceHandlerSubject implements Subject<BigDecimal, UserModel> {
    private final List<Observer<BigDecimal, UserModel>> listOfObservers = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer<BigDecimal, UserModel> observer) {
        this.listOfObservers.add(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer<BigDecimal, UserModel> observer) {
        this.listOfObservers.remove(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, UserModel> notifyObservers() {
        Map<BigDecimal, UserModel> users = null;
        for (Observer<BigDecimal, UserModel> observer : listOfObservers) {
            users = observer.updateServiceHandler();
        }
        return users;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UserModel notifyObservers(BigDecimal id) {
        UserModel user = null;
        for (Observer<BigDecimal, UserModel> observer : listOfObservers) {
            try {
                user = observer.updateServiceHandler(id);
            } catch (Exception e) {
                return user;
            }
        }
        return user;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean notifyObservers(BigDecimal id, UserModel userModel) {
        boolean result = false;
        for (Observer<BigDecimal, UserModel> observer : listOfObservers) {
            result = observer.updateServiceHandler(id, userModel);
        }
        return result;
    }
}
