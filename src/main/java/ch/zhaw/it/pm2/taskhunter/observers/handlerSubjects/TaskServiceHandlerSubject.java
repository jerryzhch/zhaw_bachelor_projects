package ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects;

import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.Subject;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@inheritDoc}
 */
public class TaskServiceHandlerSubject implements Subject<BigDecimal, TaskModel> {
    private final List<Observer<BigDecimal, TaskModel>> listOfObservers = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer<BigDecimal, TaskModel> observer) {
        this.listOfObservers.add(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer<BigDecimal, TaskModel> observer) {
        this.listOfObservers.remove(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, TaskModel> notifyObservers() {
        Map<BigDecimal, TaskModel> tasks = null;
        for (Observer<BigDecimal, TaskModel> observer : listOfObservers) {
            tasks = observer.updateServiceHandler();
        }
        return tasks;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TaskModel notifyObservers(BigDecimal id) {
        TaskModel task = null;
        for (Observer<BigDecimal, TaskModel> observer : listOfObservers) {
            task = observer.updateServiceHandler(id);
        }
        return task;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean notifyObservers(BigDecimal id, TaskModel taskModel) {
        boolean result = false;
        for (Observer<BigDecimal, TaskModel> observer : listOfObservers) {
            result = observer.updateServiceHandler(id, taskModel);
        }
        return result;
    }
}
