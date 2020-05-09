package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;

import java.util.ArrayList;
import java.util.List;

public class OrganizationServiceHandlerSubject implements Subject<String, OrganizationModel> {
    private List<Observer<String, OrganizationModel>> listOfObservers = new ArrayList<>();
    private String orgKey = null;
    private OrganizationModel organizationModel = null;

    /**
     * {@inheritDoc}
     */
    @Override
    public void registerObserver(Observer<String, OrganizationModel> observer) { this.listOfObservers.add(observer); }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObserver(Observer<String, OrganizationModel> observer) { this.listOfObservers.remove(observer); }

    /**
     * {@inheritDoc}
     */
    @Override
    public OrganizationModel notifyObservers(String id) {
        OrganizationModel organization = null;
        for (Observer<String, OrganizationModel> observer: listOfObservers) {
            organization = observer.updateServiceHandler(orgKey);
        }
        return organization;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean notifyObservers(String id, OrganizationModel organizationModel) {
        boolean result = false;
        for (Observer<String, OrganizationModel> observer: listOfObservers) {
            result = observer.updateServiceHandler(orgKey, organizationModel);
        }
        return result;
    }

    public OrganizationModel checkLogin(String orgKey) {
        this.orgKey = orgKey;
        return notifyObservers(orgKey);
    }
}
