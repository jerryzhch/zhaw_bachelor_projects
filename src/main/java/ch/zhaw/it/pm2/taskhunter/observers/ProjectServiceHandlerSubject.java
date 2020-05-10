package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.services.project.ProjectServiceHandler;

import java.util.Map;

public class ProjectServiceHandlerSubject implements Subject<String, ProjectModel>{
    /**
     * Registers an observer
     *
     * @param observer is the context of the object which wants to observe the subject
     */
    @Override
    public void registerObserver(Observer<String, ProjectModel> observer) {

    }

    /**
     * Unregisters an observer
     *
     * @param observer is the context of the object which wants to unregister from observing the subject
     */
    @Override
    public void removeObserver(Observer<String, ProjectModel> observer) {

    }

    /**
     * Notifies all registered observers
     */
    @Override
    public Map<String, ProjectModel> notifyObservers() {
        return null;
    }

    /**
     * Notifies all registered observers
     *
     * @param id
     */
    @Override
    public ProjectModel notifyObservers(String id) {
        return null;
    }

    /**
     * Notifies all registered observers
     *
     * @param id
     * @param organzitationModel
     */
    @Override
    public boolean notifyObservers(String id, ProjectModel organzitationModel) {
        return false;
    }

}
