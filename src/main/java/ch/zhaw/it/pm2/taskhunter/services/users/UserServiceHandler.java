package ch.zhaw.it.pm2.taskhunter.services.users;
/**
 * UserServiceHandler class for handling API-Requests for the UserModel.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserServiceHandler {

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class UserServiceHandler implements DataInterface<UserModel> {

    private final ApiInterface api;
    private final Gson gson;

    public UserServiceHandler(ApiInterface api) {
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
    public UserModel get(BigDecimal id) {
        JsonElement user = api.get(id);
        return gson.fromJson(user, UserModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, UserModel> get() {
        Map<BigDecimal, JsonElement> usersJson = api.get();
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
