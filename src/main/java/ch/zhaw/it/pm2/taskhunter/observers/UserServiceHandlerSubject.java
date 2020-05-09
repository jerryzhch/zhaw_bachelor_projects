package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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

    /**
     * {@inheritDoc}
     */
    @Override
    public UserModel notifyObservers(BigDecimal id) {
        UserModel user = null;
        for (Observer<BigDecimal, UserModel> observer: listOfObservers) {
            user = observer.updateServiceHandler(id);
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
}
