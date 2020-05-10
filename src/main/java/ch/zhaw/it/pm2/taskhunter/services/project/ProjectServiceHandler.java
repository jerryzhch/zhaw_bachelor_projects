package ch.zhaw.it.pm2.taskhunter.services.project;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.ProjectServiceHandlerSubject;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.util.Map;

public class ProjectServiceHandler implements DataInterface<BigDecimal, ProjectModel>, Observer<String, ProjectModel> {

    private final ApiInterface api;
    private final ProjectServiceHandlerSubject projectServiceHandlerSubject;
    private final Gson gson;

    public ProjectServiceHandler(ApiInterface api, ProjectServiceHandlerSubject projectServiceHandlerSubject) {
        this.api = api;
        this.projectServiceHandlerSubject = projectServiceHandlerSubject;
        this.gson = FxGson.create();

        projectServiceHandlerSubject.registerObserver(this);
    }

    /**
     * Gets one single object with the specified id.
     *
     * @param id the id to get.
     * @return returns result.
     */
    @Override
    public ProjectModel get(BigDecimal id) {
        return null;
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, ProjectModel> get() {
        return null;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    @Override
    public boolean post(ProjectModel newRec) {
        return false;
    }

    /**
     * Delete one single object matching the id.
     *
     * @param id the id of the object to be deleted.
     * @return returns true if successful.
     */
    @Override
    public boolean delete(BigDecimal id) {
        return false;
    }

    /**
     * Update one single object.
     *
     * @param record the new updated object.
     * @return returns true if successful.
     */
    @Override
    public boolean put(ProjectModel record) {
        return false;
    }

    /**
     * Triggers creation or update of an given model object
     */
    @Override
    public Map<String, ProjectModel> updateServiceHandler() {
        return null;
    }

    /**
     * Triggers creation or update of an given model object
     *
     * @param id is a id
     */
    @Override
    public ProjectModel updateServiceHandler(String id) {
        return null;
    }

    /**
     * Triggers creation or update of an given model object
     *
     * @param id
     * @param model is a {@link T} instance
     */
    @Override
    public boolean updateServiceHandler(String id, ProjectModel model) {
        return false;
    }
}
