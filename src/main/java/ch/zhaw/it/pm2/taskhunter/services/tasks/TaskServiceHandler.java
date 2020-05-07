package ch.zhaw.it.pm2.taskhunter.services.tasks;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * TaskServiceHandler that handles API requests/responses for tasks.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class TaskServiceHandler implements DataInterface<TaskModel>{

    private final ApiInterface api;
    private final Gson gson;

    public TaskServiceHandler(ApiInterface api) {
        this.api = api;
        this.gson = new Gson();
    }

    /**
     * Gets one single object with the specified id.
     *
     * @param id the id to get.
     * @return returns result.
     */
    @Override
    public TaskModel get(BigDecimal id) {
        JsonElement taskJson = api.get(id);
        return gson.fromJson(taskJson, TaskModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, TaskModel> get() {
        Map<BigDecimal, JsonElement> taskList = api.get();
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
        api.post(gson.toJson(newRec));
        return true;
    }

    /**
     * Delete one single object matching the id.
     *
     * @param id the id of the object to be deleted.
     * @return returns true if successful.
     */
    @Override
    public boolean delete(BigDecimal id) {
        api.delete(id);
        return true;
    }

    /**
     * Update one single object.
     *
     * @param record the new updated object.
     * @return returns true if successful.
     */
    @Override
    public boolean put(TaskModel record) {
        api.put(record.getTaskId(), gson.toJson(record));
        return false;
    }
}
