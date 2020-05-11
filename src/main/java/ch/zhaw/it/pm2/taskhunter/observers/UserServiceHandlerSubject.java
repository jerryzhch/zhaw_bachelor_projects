package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UserServiceHandlerSubject implements Subject<BigDecimal, UserModel> {
    private List<Observer<BigDecimal, UserModel>> listOfObservers = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer<BigDecimal, UserModel> observer) { this.listOfObservers.add(observer); }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer<BigDecimal, UserModel> observer) { this.listOfObservers.remove(observer); }
    // TODO: do use this method directly
    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, UserModel> notifyObservers() {
        Map<BigDecimal, UserModel> users = null;
        for (Observer<BigDecimal, UserModel> observer: listOfObservers) {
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
        for (Observer<BigDecimal, UserModel> observer: listOfObservers) {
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
        for (Observer<BigDecimal, UserModel> observer: listOfObservers) {
            result = observer.updateServiceHandler(id, userModel);
        }
        return result;
    }

    public Map<BigDecimal, UserModel> checkUser() {
        return notifyObservers();
    }

    public boolean createUser(UserModel userModel) {
        return notifyObservers(null, userModel);
    }

    public UserModel getUserAfterCreation(BigDecimal id) {
        return notifyObservers(id);
    }
}
