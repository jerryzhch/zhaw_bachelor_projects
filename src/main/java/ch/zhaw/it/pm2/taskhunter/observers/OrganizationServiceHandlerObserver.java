package ch.zhaw.it.pm2.taskhunter.observers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;

/**
 * The OrganizationServiceHandlerObserver interface defines the general fields of an observer class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface OrganizationServiceHandlerObserver {
    /**
     * Triggers creation or update of an organization
     *
     * @param organizationModel is a {@link OrganizationModel} instance
     */
    void updateServiceHandler(OrganizationModel organizationModel);
}
