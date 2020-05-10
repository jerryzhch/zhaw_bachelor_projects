package ch.zhaw.it.pm2.taskhunter.services.project;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.ProjectServiceHandlerSubject;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * ProjectServiceHandler handling the API calls for ProjectModel
 * @author: Tirabassi, Luca (tirabluc)
 */
public class ProjectServiceHandler implements DataInterface<BigDecimal, ProjectModel>, Observer<BigDecimal, ProjectModel> {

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
        return gson.fromJson(api.get(id), ProjectModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, ProjectModel> get() {
        Map<BigDecimal, String> projectsJson = api.get();
        Map<BigDecimal, ProjectModel> projects = new HashMap<>();
        projectsJson.forEach((projectId, project) -> {
            projects.put(projectId, gson.fromJson(project, ProjectModel.class));
        });
        return projects;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    @Override
    public boolean post(ProjectModel newRec) {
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
    public boolean put(ProjectModel record) {
        return api.put(record.getProjectId(), gson.toJson(record));
    }

    /**
     * Triggers creation or update of an given model object
     */
    @Override
    public Map<BigDecimal, ProjectModel> updateServiceHandler() {
        Map<BigDecimal, ProjectModel> projects = null;
        projects = get();

        return projects;
    }

    /**
     * Triggers creation or update of an given model object
     *
     * @param id is a id
     */
    @Override
    public ProjectModel updateServiceHandler(BigDecimal id) {
        ProjectModel project = null;
        if (id != null) {
            project = get(id);
        }

        return project;
    }

    /**
     * Triggers creation or update of an given model object
     *
     * @param id
     * @param model is a {@link ProjectModel} instance
     */
    @Override
    public boolean updateServiceHandler(BigDecimal id, ProjectModel model) {
        boolean result = false;
        if (id != null && model != null) {
            result = put(model);
        } else if (id == null && model != null) {
            result = post(model);
        }

        return result;
    }
}
