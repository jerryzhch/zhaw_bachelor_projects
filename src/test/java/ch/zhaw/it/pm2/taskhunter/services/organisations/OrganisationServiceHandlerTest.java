package ch.zhaw.it.pm2.taskhunter.services.organisations;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.OrganizationModel;
import ch.zhaw.it.pm2.taskhunter.observers.OrganizationServiceHandlerSubject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * OrganisationServiceHandlerTest class to test the OrganisationServiceHandler getter functionalities (model conversion).
 * @author: Tirabassi, Luca (tirabluc)
 */
class OrganisationServiceHandlerTest {

    @Mock
    ApiInterface api;
    @Mock
    OrganizationServiceHandlerSubject organisationServiceHandlerSubject;
    OrganisationServiceHandler organisationServiceHandler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        organisationServiceHandler = new OrganisationServiceHandler(api, organisationServiceHandlerSubject);
        configureApi();
    }

    private void configureApi() {
        Map<BigDecimal, String> res = new HashMap<>();
        String organization = "{\"organizationId\":1,\"organizationKey\":\"ZHAW\",\"organizationName\":\"\",\"organizationAddress\":{\"addressId\":1,\"street\":\"\",\"houseNo\":\"\",\"zipCode\":\"\",\"cityName\":\"\",\"country\":\"\"},\"organizationProjectList\":[{\"projectName\":\"Project1\",\"projectDescription\":\"Test project\",\"projectOrganisationKey\":\"ZHAW\",\"nameOfProjectManager\":null,\"projectId\":123456,\"projectTaskList\":[]}]}";
        res.put(BigDecimal.ONE, organization);
        when(api.get()).thenReturn(res);
        when(api.get("ZHAW")).thenReturn(organization);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, String> organization = api.get();
        assertEquals(1, organization.size());
    }

    @Test
    void testGet() {
        OrganizationModel organizationModel = organisationServiceHandler.get("ZHAW");
        assertEquals(BigDecimal.ONE, organizationModel.getOrganizationId());
        assertEquals("ZHAW", organizationModel.getOrganizationKey());
        assertEquals(1, organizationModel.getOrganizationProjectList().size());
    }
}