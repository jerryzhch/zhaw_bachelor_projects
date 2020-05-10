package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.services.project.ProjectServiceHandler;

import java.math.BigDecimal;
import java.util.Map;

public class ProjectServiceHandlerSubject implements Subject<BigDecimal, ProjectModel>{


    /**
     * Registers an observer
     *
     * @param observer is the context of the object which wants to observe the subject
     */
    @Override
    public void registerObserver(Observer<BigDecimal, ProjectModel> observer) {

    }

    /**
     * Unregisters an observer
     *
     * @param observer is the context of the object which wants to unregister from observing the subject
     */
    @Override
    public void removeObserver(Observer<BigDecimal, ProjectModel> observer) {

    }

    /**
     * Notifies all registered observers
     */
    @Override
    public Map<BigDecimal, ProjectModel> notifyObservers() {
        return null;
    }

    /**
     * Notifies all registered observers
     *
     * @param id
     */
    @Override
    public ProjectModel notifyObservers(BigDecimal id) {
        return null;
    }

    /**
     * Notifies all registered observers
     *
     * @param id
     * @param organzitationModel
     */
    @Override
    public boolean notifyObservers(BigDecimal id, ProjectModel organzitationModel) {
        return false;
    }
}
