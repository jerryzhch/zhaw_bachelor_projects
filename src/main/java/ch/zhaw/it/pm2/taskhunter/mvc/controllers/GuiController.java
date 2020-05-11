package ch.zhaw.it.pm2.taskhunter.mvc.controllers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.logging.Logger;

/**
 * Balance BalanceModel class representing the balance model.
 *
 * @author Buser, Alessandro (buserale)
 */
public class GuiController {

    private UserModel userModel;
    private GuiHandler handler;
    private static final Logger logger = Logger.getLogger(GuiController.class.getName());

    public void setHandler(final GuiHandler guiHandler) {
        handler = guiHandler;
    }

    @FXML
    public Pane welcome;

    @FXML
    public TextField orgKey;

    @FXML
    public TextField username;

    @FXML
    public PasswordField password;

    @FXML
    private Button loginButton;

    @FXML
    public Text loginError;

    @FXML
    public void login() {
        logger.info("User clicked on login.");
        final boolean canLogin = handler.login();
        if (canLogin) {
            loginError.setText("");
            welcome.setVisible(false);
            main.setVisible(true);
            mainPage.setVisible(true);
            leaderPage.setVisible(false);
            newTasksPage.setVisible(false);
            newUsersPage.setVisible(false);
            profilePage.setVisible(false);
        }
    }

    @FXML
    public Text userDataName;

    @FXML
    public Text userDataRole;

    @FXML
    public Text userDataPoints;

    public void initializeModel(final UserModel model) {
        userModel = model;
        setFxmlBindingsUser();
    }

    /**
     * Sets the bindings for the JavaFX UI fields
     */
    private void setFxmlBindingsUser() {
        userDataName.textProperty().bind(userModel.usernameProperty());
        userDataRole.textProperty().bind(userModel.roleProperty());
        profilePoints.textProperty().bind(userModel.experiencePointsProperty().asString());
        userDataPoints.textProperty().bind(userModel.experiencePointsProperty().asString());
    }

    @FXML
    public Pane main;

    @FXML
    private Button mainButton;

    @FXML
    private Button leaderButton;

    @FXML
    public Button newTasksButton;

    @FXML
    public Button newUsersButton;

    @FXML
    public Button newProjectButton;

    @FXML
    private Button profileButton;

    @FXML
    private Button backButton;

    @FXML
    private VBox mainPage;

    @FXML
    private VBox leaderPage;

    @FXML
    private VBox newTasksPage;

    @FXML
    private VBox newUsersPage;

    @FXML
    private VBox newProjectPage;

    @FXML
    private VBox profilePage;

    @FXML
    public void showMain() {
        logger.info("User clicked on TASKS.");
        mainPage.setVisible(true);
        leaderPage.setVisible(false);
        newTasksPage.setVisible(false);
        newUsersPage.setVisible(false);
        newProjectPage.setVisible(false);
        profilePage.setVisible(false);
    }

    ;

    @FXML
    public void showLeader() {
        logger.info("User clicked on LEADERBOARD.");
        mainPage.setVisible(false);
        leaderPage.setVisible(true);
        newTasksPage.setVisible(false);
        newUsersPage.setVisible(false);
        newProjectPage.setVisible(false);
        profilePage.setVisible(false);
    }

    ;

    @FXML
    public void showNewTasks() {
        logger.info("User clicked on CREATE TASKS.");
        mainPage.setVisible(false);
        leaderPage.setVisible(false);
        newTasksPage.setVisible(true);
        newUsersPage.setVisible(false);
        newProjectPage.setVisible(false);
        profilePage.setVisible(false);
        handler.populateProjectList();
    }

    ;

    @FXML
    public void showNewUsers() {
        logger.info("User clicked on CREATE USER.");
        mainPage.setVisible(false);
        leaderPage.setVisible(false);
        newTasksPage.setVisible(false);
        newUsersPage.setVisible(true);
        newProjectPage.setVisible(false);
        profilePage.setVisible(false);
    }

    ;

    @FXML
    public void showProfile() {
        logger.info("User clicked on PROFILE.");
        mainPage.setVisible(false);
        leaderPage.setVisible(false);
        newTasksPage.setVisible(false);
        newUsersPage.setVisible(false);
        newProjectPage.setVisible(false);
        profilePage.setVisible(true);
    }

    ;

    @FXML
    public void showNewProject() {
        logger.info("User clicked on CREATE PROJECT.");
        mainPage.setVisible(false);
        leaderPage.setVisible(false);
        newTasksPage.setVisible(false);
        newUsersPage.setVisible(false);
        newProjectPage.setVisible(true);
        profilePage.setVisible(false);
        handler.populateProjectManagerList();
    }

    ;


    @FXML
    public VBox toDoBox;

    @FXML
    public VBox inProgressBox;

    @FXML
    public VBox doneBox;

    @FXML
    public void clickedBack() {
        logger.info("User clicked on BACK.");
        welcome.setVisible(true);
        main.setVisible(false);
        handler.clearTasks();
    }

    @FXML
    public TextField newTaskTitle;

    @FXML
    public TextField newTaskPoints;

    @FXML
    public TextField newTaskDescription;

    @FXML
    public TextField newTaskSkills;

    @FXML
    public ComboBox newTaskProject;

    @FXML
    private Button createTask;

    @FXML
    public Text createTaskError;

    @FXML
    public void createTask() {
        logger.info("User clicked on Create Task Submit Button.");
        handler.makeTask();
    }

    @FXML
    public TextField newUserName;

    @FXML
    public ComboBox newUserRole;

    @FXML
    public TextField newUserSkills;

    @FXML
    public PasswordField newUserPassword;

    @FXML
    private Button createUser;

    @FXML
    public Text createUserError;

    @FXML
    public void createUser() {
        logger.info("User clicked on Create User Submit Button.");
        handler.makeUser();
    }

    @FXML
    public VBox leaderboard;

    @FXML
    public VBox profileSkills;

    @FXML
    public Text profileSkill;

    @FXML
    public Text profilePoints;

    @FXML
    public TextField newProjectName;

    @FXML
    public TextField newProjectDescription;

    @FXML
    private Button createProject;

    @FXML
    public ComboBox newProjectManager;

    @FXML
    public Text createProjectError;

    @FXML
    public void createProject() {
        logger.info("User clicked on Create Project Submit Button.");
        handler.makeProject();
    }


}