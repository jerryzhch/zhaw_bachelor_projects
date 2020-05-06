package ch.zhaw.it.pm2.taskhunter.services.tasks;

import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.TaskModel;
import com.google.gson.Gson;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * TaskServiceHandler that handles API requests/responses for tasks.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class TaskServiceHandler implements DataInterface<TaskModel> {

    /**
     * Gets one single object with the specified id.
     *
     * @param id the id to get
     * @return returns result
     */
    @Override
    public TaskModel getOne(BigDecimal id) {
        return null;
    }

    /**
     * Gets all the objects matching the query criteria.
     *
     * @param queryCriteria the criteria to select from the backend
     * @return returns a list of matching objects
     */
    @Override
    public List<TaskModel> getMany(Gson queryCriteria) {
        return null;
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend
     */
    @Override
    public List<TaskModel> getAll() {
        return null;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted
     * @return returns true if successful
     */
    @Override
    public boolean insertOne(TaskModel newRec) {
        return false;
    }

    /**
     * Insert a list of objects into the backend.
     *
     * @param newRecs alist of records to be inserted.
     * @return returns true if successful
     */
    @Override
    public boolean insertMany(List<TaskModel> newRecs) {
        return false;
    }

    /**
     * Delete one single object matching the id.
     *
     * @param id the id of the object to be deleted.
     * @return returns true if successful
     */
    @Override
    public boolean deleteOne(BigDecimal id) {
        return false;
    }

    /**
     * Update one single object.
     *
     * @param record the new updated object.
     * @return returns true if successful
     */
    @Override
    public boolean updateOne(TaskModel record) {
        return false;
    }

    /**
     * Updates all the objects matching the QueryCriteria by the set value.
     *
     * @param queryCriteria the QueryCriteria to match.
     * @param value         the value to be set.
     * @return returns true if successful
     */
    @Override
    public boolean updateMany(Map<String, String> queryCriteria, Gson value) {
        return false;
    }
}
