package ch.zhaw.it.pm2.taskhunter.services.project;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.projects.ProjectModel;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.ProjectServiceHandlerSubject;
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
 * ProjectServiceHandlerTest class to test the ProjectServiceHandler getter functionalities (model conversion).
 * @author: Tirabassi, Luca (tirabluc)
 */
class ProjectServiceHandlerTest {

    @Mock
    ApiInterface api;
    @Mock
    ProjectServiceHandlerSubject projectServiceHandlerSubject;

    ProjectServiceHandler projectServiceHandler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        projectServiceHandler = new ProjectServiceHandler(api, projectServiceHandlerSubject);
        configureApi();
    }

    private void configureApi() {
        Map<BigDecimal, String> res = new HashMap<>();
        String project1 = "{\"projectName\":\"Project1\",\"projectDescription\":\"Test project\",\"projectOrganizationKey\":\"ZHAW\",\"nameOfProjectManager\":Manager,\"projectId\":123456,\"projectTaskList\":[]}";
        res.put(BigDecimal.ONE, project1);
        when(api.get()).thenReturn(res);
        when(api.get(BigDecimal.ONE)).thenReturn(project1);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, ProjectModel> res = projectServiceHandler.get();
        assertEquals(1, res.size());
    }

    @Test
    void testGet() {
        ProjectModel projectModel = projectServiceHandler.get(BigDecimal.ONE);
        assertEquals(new BigDecimal(123456), projectModel.getProjectId());
        assertEquals(0, projectModel.getProjectTaskList().size());
        assertEquals("ZHAW", projectModel.getProjectOrganizationKey());
        assertEquals("Project1", projectModel.getProjectName());
        assertEquals("Manager", projectModel.getProjectManager());
        assertEquals("Test project", projectModel.getProjectDescription());
    }
}