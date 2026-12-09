package ch.zhaw.it.pm2.taskhunter.services.tasks;

import ch.zhaw.it.pm2.taskhunter.enums.TaskTypes;
import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.tasks.TaskModel;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.TaskServiceHandlerSubject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/**
 * TaskServiceHandlerTest class to test the TaskServiceHandlerTest getter functionalities (model conversion).
 * @author: Tirabassi, Luca (tirabluc)
 */
class TaskServiceHandlerTest {

    @Mock
    ApiInterface api;
    @Mock
    TaskServiceHandlerSubject taskServiceHandlerSubject;
    TaskServiceHandler taskServiceHandler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        taskServiceHandler = new TaskServiceHandler(api, taskServiceHandlerSubject);
        configureApi();
    }

    private void configureApi() {
        Map<BigDecimal, String> res = new HashMap<>();
        String task1 = "{\"stringProperties\":{\"taskName\":\"Task1\",\"taskDescription\":\"This is the first task.\",\"taskActionButtonText\":\"Accept\",\"taskOrganizationKey\":\"ZHAW\",\"taskProjectBelongingName\":\"Project1\",\"taskOccupiedBy\":\"\"},\"objectProperties\":{\"taskId\":1,\"taskPoints\":500,\"taskCategory\":\"TODO\"},\"listProperties\":{\"taskRoleRequirements\":[],\"taskSkillRequirements\":[\"java\",\"MVC\"]},\"taskOccupied\":false}";
        String task2 = "{\"stringProperties\":{\"taskName\":\"task2\",\"taskDescription\":\"Task2\",\"taskActionButtonText\":\"Accept\",\"taskOrganizationKey\":\"ZHAW\",\"taskProjectBelongingName\":\"Project1\",\"taskOccupiedBy\":\"\"},\"objectProperties\":{\"taskId\":2,\"taskPoints\":999,\"taskCategory\":\"TODO\"},\"listProperties\":{\"taskRoleRequirements\":[],\"taskSkillRequirements\":[\"MVC\",\"C++\"]},\"taskOccupied\":false}";
        res.put(BigDecimal.ONE, task1);
        res.put(new BigDecimal(2), task2);
        when(api.get()).thenReturn(res);
        when(api.get(BigDecimal.ONE)).thenReturn(task1);
        when(api.get(new BigDecimal(2))).thenReturn(task2);
    }

    @Test
    void get() {
        Map<BigDecimal, TaskModel> taskModel = taskServiceHandler.get();
        assertEquals(2, taskModel.size());
    }

    @Test
    void testGet() {
        TaskModel task1 = taskServiceHandler.get(BigDecimal.ONE);
        assertEquals(BigDecimal.ONE, task1.getTaskId());
        assertEquals("Task1", task1.getTaskName());
        assertEquals(TaskTypes.TODO, task1.getTaskCategory());
        assertEquals("Project1", task1.getTaskProjectBelongingId());
        assertEquals(2, task1.getTaskSkillRequirements().size());
        assertEquals("This is the first task.", task1.getTaskDescription());

        TaskModel task2 = taskServiceHandler.get(new BigDecimal(2));
        assertEquals(new BigDecimal(2), task2.getTaskId());
        assertEquals("task2", task2.getTaskName());
        assertEquals(TaskTypes.TODO, task2.getTaskCategory());
        assertEquals("Project1", task2.getTaskProjectBelongingId());
        assertEquals(2, task2.getTaskSkillRequirements().size());
        assertEquals("Task2", task2.getTaskDescription());
    }
}