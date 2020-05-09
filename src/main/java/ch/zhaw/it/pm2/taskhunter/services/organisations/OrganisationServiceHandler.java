package ch.zhaw.it.pm2.taskhunter.services.organisations;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.interfaces.DataInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;
import ch.zhaw.it.pm2.taskhunter.observers.Observer;
import ch.zhaw.it.pm2.taskhunter.observers.OrganizationServiceHandlerSubject;
import com.google.gson.Gson;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * OrganisationServiceHandler class for handling API-Requests for the OrganisationModel.
 *
 * @author Luca Tirabassi (tirabluc)
 */
public class OrganisationServiceHandler implements DataInterface<String, OrganizationModel>, Observer<String, OrganizationModel> {
    private final ApiInterface api;
    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject;
    private final Gson gson;

    public OrganisationServiceHandler(ApiInterface api, OrganizationServiceHandlerSubject organizationServiceHandlerSubject) {
        this.api = api;
        this.organizationServiceHandlerSubject = organizationServiceHandlerSubject;
        this.gson = new Gson();

        this.organizationServiceHandlerSubject.registerObserver(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OrganizationModel updateServiceHandler(String orgKey) {
        OrganizationModel organization = null;
        if (orgKey != null) {
            organization = get(orgKey);
        }
        return organization;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateServiceHandler(String orgKey, OrganizationModel organizationModel) {
        boolean result = false;
        if (orgKey != null && organizationModel != null) {
            result = put(organizationModel);
        } else if (orgKey == null && organizationModel != null) {
            result = post(organizationModel);
        }

        return result;
    }

    /**
     * Gets one single object with the specified id.
     *
     * @param orgKey the orgKey to get.
     * @return returns result.
     */
    @Override
    public OrganizationModel get(String orgKey) {
        return gson.fromJson(api.get(orgKey), OrganizationModel.class);
    }

    /**
     * Gets all objects from the backend.
     *
     * @return returns a list of all objects from the backend.
     */
    @Override
    public Map<BigDecimal, OrganizationModel> get() {
        Map<BigDecimal, String> organisationsJson = api.get();
        Map<BigDecimal, OrganizationModel> organisations = new HashMap<>();
        organisationsJson.forEach((id, organisation) -> {
            organisations.put(id, gson.fromJson(organisation, OrganizationModel.class));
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
    public boolean post(OrganizationModel newRec) {
        return api.post(newRec.getOrganizationKey(), gson.toJson(newRec));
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
    public boolean put(OrganizationModel record) {
        return api.put(record.getOrganizationKey(), gson.toJson(record));
    }
}
