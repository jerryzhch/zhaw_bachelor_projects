package ch.zhaw.it.pm2.taskhunter.mvc.views;

import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.OrganizationServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.ProjectServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.TaskServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.handlerSubjects.UserServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import ch.zhaw.it.pm2.taskhunter.services.organizations.OrganizationServiceHandler;
import ch.zhaw.it.pm2.taskhunter.services.project.ProjectServiceHandler;
import ch.zhaw.it.pm2.taskhunter.services.tasks.TaskServiceHandler;
import ch.zhaw.it.pm2.taskhunter.services.users.UserServiceHandler;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class GuiView extends Application {
    private final FileIO fileIo = new FileIO();

    private final OrganizationServiceHandlerSubject organizationServiceHandlerSubject = new OrganizationServiceHandlerSubject();
    private final UserServiceHandlerSubject userServiceHandlerSubject = new UserServiceHandlerSubject();
    private final ProjectServiceHandlerSubject projectServiceHandlerSubject = new ProjectServiceHandlerSubject();
    private final TaskServiceHandlerSubject taskServiceHandlerSubject = new TaskServiceHandlerSubject();

    private final GenericApi userApi = new GenericApi(fileIo, "res/users");
    private final GenericApi taskApi = new GenericApi(fileIo, "res/tasks");
    private final GenericApi projectApi = new GenericApi(fileIo, "res/projects");
    private final GenericApi organizationApi = new GenericApi(fileIo, "res/organizations");

    //datafields used because the service handler user an observer pattern
    private final OrganizationServiceHandler organizationServiceHandler = new OrganizationServiceHandler(organizationApi, organizationServiceHandlerSubject);
    private final UserServiceHandler userServiceHandler = new UserServiceHandler(userApi, userServiceHandlerSubject);
    private final ProjectServiceHandler projectServiceHandler = new ProjectServiceHandler(projectApi, projectServiceHandlerSubject);
    private final TaskServiceHandler taskServiceHandler = new TaskServiceHandler(taskApi, taskServiceHandlerSubject);

    private final GuiHandler guiHandler = new GuiHandler(organizationServiceHandlerSubject, userServiceHandlerSubject, projectServiceHandlerSubject, taskServiceHandlerSubject);

    @Override
    public void start(Stage primaryStage) {
        mainWindow(primaryStage);
    }

    private void mainWindow(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("TaskHunterView.fxml"));
            Pane rootPane = loader.load();
            Scene scene = new Scene(rootPane);

            GuiController guiController = loader.getController();
            guiController.setHandler(guiHandler);

            GuiHandler.setController(guiController);

            stage.setScene(scene);
            stage.setFullScreen(false);
            stage.setMinWidth(1200);
            stage.setMaxWidth(1200);
            stage.setMinHeight(720);
            stage.setMaxHeight(720);
            stage.setTitle("TaskHunter v1.0");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
