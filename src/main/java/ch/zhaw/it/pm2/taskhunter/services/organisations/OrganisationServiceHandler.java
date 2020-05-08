package ch.zhaw.it.pm2.taskhunter.services.organisations;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganisationModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * OrganisationServiceHandler class for handling API-Requests for the OrganisationModel.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class OrganisationServiceHandler implements DataInterface<OrganisationModel> {
    private final ApiInterface api;
    private final Gson gson;

    public OrganisationServiceHandler(ApiInterface api) {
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
    public OrganisationModel get(BigDecimal id) {
        return gson.fromJson(api.get(id), OrganisationModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, OrganisationModel> get() {
        Map<BigDecimal, JsonElement> organisationsJson = api.get();
        Map<BigDecimal, OrganisationModel> organisations = new HashMap<>();
        organisationsJson.forEach((id, organisation) -> {
            organisations.put(id, gson.fromJson(organisation, OrganisationModel.class));
        });
        return organisations;
    }

    /**
     * Inserts one new single object into the backend.
     *
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    @Override
    public boolean post(OrganisationModel newRec) {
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
    public boolean put(OrganisationModel record) {
        return api.put(record.getOrganizationId(), gson.toJson(record));
    }
}
