package ch.zhaw.it.pm2.taskhunter.services.tasks;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.TaskServiceHandlerSubject;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * TaskServiceHandler that handles API requests/responses for tasks.
 *
 * @author Luca Tirabassi (tirabluc)
 */
public class TaskServiceHandler implements DataInterface<BigDecimal, TaskModel>, Observer<BigDecimal, TaskModel> {

    private final ApiInterface api;
    private final TaskServiceHandlerSubject taskServiceHandlerSubject;
    private final Gson gson;

    public TaskServiceHandler(ApiInterface api, TaskServiceHandlerSubject taskServiceHandlerSubject) {
        this.api = api;
        this.taskServiceHandlerSubject = taskServiceHandlerSubject;
        this.gson = FxGson.create();

        this.taskServiceHandlerSubject.registerObserver(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, TaskModel> updateServiceHandler() {
        Map<BigDecimal, TaskModel> tasks = null;
        tasks = get();
        return tasks;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TaskModel updateServiceHandler(BigDecimal id) {
        TaskModel task = null;
        if (id != null) {
            task = get(id);
        }
        return task;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateServiceHandler(BigDecimal id, TaskModel taskModel) {
        boolean result = false;
        if (id != null && taskModel != null) {
            result = put(taskModel);
        } else if (id == null && taskModel != null) {
            result = post(taskModel);
        }

        return result;
    }

    /**
     * Gets one single object with the specified id.
     *
     * @param id the id to get.
     * @return returns result.
     */
    @Override
    public TaskModel get(BigDecimal id) {
        String taskJson = api.get(id);
        return gson.fromJson(taskJson, TaskModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, TaskModel> get() {
        Map<BigDecimal, String> taskList = api.get();
        Map<BigDecimal, TaskModel> returnList = new HashMap<>();

        taskList.forEach((id, jsonElement) -> {
            returnList.put(id, gson.fromJson(jsonElement, TaskModel.class));
        });

        return returnList;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    @Override
    public boolean post(TaskModel newRec) {
        return api.post(gson.toJson(newRec));
    }

    /**
     * Delete one single object matching the id.
     *
     * @param id the id of the object to be deleted.
     * @return returns true if successful.
     */
    @Override
    public boolean delete(BigDecimal id) {
        return api.delete(id);
    }

    /**
     * Update one single object.
     *
     * @param record the new updated object.
     * @return returns true if successful.
     */
    @Override
    public boolean put(TaskModel record) {
        return api.put(record.getTaskId(), gson.toJson(record));
    }
}
