package ch.zhaw.it.pm2.taskhunter.mvc.views;

import ch.zhaw.it.pm2.taskhunter.App;
import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.observers.OrganizationServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.ProjectServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.TaskServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.observers.UserServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import ch.zhaw.it.pm2.taskhunter.services.organisations.OrganisationServiceHandler;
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

    private FileIO fileIo = new FileIO();

    //TODO: Are this datafields all final?
    private OrganizationServiceHandlerSubject organizationServiceHandlerSubject = new OrganizationServiceHandlerSubject();
    private UserServiceHandlerSubject userServiceHandlerSubject = new UserServiceHandlerSubject();
    private ProjectServiceHandlerSubject projectServiceHandlerSubject = new ProjectServiceHandlerSubject();
    private TaskServiceHandlerSubject taskServiceHandlerSubject = new TaskServiceHandlerSubject();

    private GenericApi userApi = new GenericApi(fileIo, "res/users");
    private GenericApi taskApi = new GenericApi(fileIo, "res/tasks");
    private GenericApi projectApi = new GenericApi(fileIo, "res/projects");
    private GenericApi organizationApi = new GenericApi(fileIo, "res/organizations");

    private OrganisationServiceHandler organisationServiceHandler = new OrganisationServiceHandler(organizationApi, organizationServiceHandlerSubject);
    private UserServiceHandler userServiceHandler = new UserServiceHandler(userApi, userServiceHandlerSubject);
    private ProjectServiceHandler projectServiceHandler = new ProjectServiceHandler(projectApi, projectServiceHandlerSubject);
    private TaskServiceHandler taskServiceHandler = new TaskServiceHandler(taskApi, taskServiceHandlerSubject);

    private GuiHandler guiHandler = new GuiHandler(organizationServiceHandlerSubject, userServiceHandlerSubject, projectServiceHandlerSubject, taskServiceHandlerSubject);

    public static void run(String[] args) {
        launch(args);
    }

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
