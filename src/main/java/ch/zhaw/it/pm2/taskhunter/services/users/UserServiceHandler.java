package ch.zhaw.it.pm2.taskhunter.services.users;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.UserServiceHandlerSubject;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * UserServiceHandler class for handling API-Requests for the UserModel.
 *
 * @author Luca Tirabassi (tirabluc)
 */
public class UserServiceHandler implements DataInterface<BigDecimal, UserModel>, Observer<BigDecimal, UserModel> {

    private final ApiInterface api;
    private final UserServiceHandlerSubject userServiceHandlerSubject;
    private final Gson gson;

    public UserServiceHandler(ApiInterface api, UserServiceHandlerSubject userServiceHandlerSubject) {
        this.api = api;
        this.userServiceHandlerSubject = userServiceHandlerSubject;
        this.gson = FxGson.create();

        this.userServiceHandlerSubject.registerObserver(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, UserModel> updateServiceHandler() {
        Map<BigDecimal, UserModel> users = null;
        users = get();
        return users;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UserModel updateServiceHandler(BigDecimal id) {
        UserModel user = null;
        if (id != null) {
            user = get(id);
        }
        return user;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateServiceHandler(BigDecimal id, UserModel userModel) {
        boolean result = false;
        if (id != null && userModel != null) {
            result = put(userModel);
        } else if (id == null && userModel != null) {
            result = post(userModel);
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
    public UserModel get(BigDecimal id) {
        String user = api.get(id);
        return gson.fromJson(user, UserModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, UserModel> get() {
        Map<BigDecimal, String> usersJson = api.get();
        Map<BigDecimal, UserModel> users = new HashMap<>();
        usersJson.forEach((id, user) -> {
            users.put(id, gson.fromJson(user, UserModel.class));
        });
        return users;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    @Override
    public boolean post(UserModel newRec) {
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
    public boolean put(UserModel record) {
        return api.put(record.getUserId(), gson.toJson(record));
    }
}
