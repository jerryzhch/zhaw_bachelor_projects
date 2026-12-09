package ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects;

import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.Subject;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@inheritDoc}
 */
public class ProjectServiceHandlerSubject implements Subject<BigDecimal, ProjectModel> {
    private final List<Observer<BigDecimal, ProjectModel>> listOfObservers = new ArrayList<>();

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer<BigDecimal, ProjectModel> observer) {
        this.listOfObservers.add(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer<BigDecimal, ProjectModel> observer) {
        this.listOfObservers.remove(observer);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, ProjectModel> notifyObservers() {
        Map<BigDecimal, ProjectModel> projects = null;
        for (Observer<BigDecimal, ProjectModel> observer : listOfObservers) {
            projects = observer.updateServiceHandler();
        }
        return projects;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ProjectModel notifyObservers(BigDecimal id) {
        ProjectModel project = null;
        for (Observer<BigDecimal, ProjectModel> observer : listOfObservers) {
            project = observer.updateServiceHandler(id);
        }
        return project;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean notifyObservers(BigDecimal id, ProjectModel projectModel) {
        boolean result = false;
        for (Observer<BigDecimal, ProjectModel> observer : listOfObservers) {
            result = observer.updateServiceHandler(id, projectModel);
        }
        return result;
    }
}
