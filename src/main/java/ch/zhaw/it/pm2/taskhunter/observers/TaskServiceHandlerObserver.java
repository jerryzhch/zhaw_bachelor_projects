package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;

/**
 * The TaskServiceHandlerObserver interface defines the general fields of an observer class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface TaskServiceHandlerObserver {
    /**
     * Triggers creation or update of an task
     *
     * @param taskModel is a {@link TaskModel} instance
     */
    void updateServiceHandler(TaskModel taskModel);
}
