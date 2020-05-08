package ch.zhaw.it.pm2.taskhunter.mvc.controllers;

import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import javafx.beans.Observable;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class GuiController {

    private UserModel userModel;
    private GuiHandler handler;

    public GuiController(){
        handler = new GuiHandler();
    }

    @FXML
    public Pane welcome;

    @FXML
    public TextField org_key;

    @FXML
    public TextField username;

    @FXML
    public TextField password;

    @FXML
    private Button login_button;

    @FXML
    public Text login_error;

    @FXML
    public void login() {
        boolean canLogin = handler.login();
        if (canLogin) {
            welcome.setVisible(false);
            main.setVisible(true);
            main_page.setVisible(true);
            leader_page.setVisible(false);
            new_tasks_page.setVisible(false);
            new_users_page.setVisible(false);
            profile_page.setVisible(false);
        }
    }

    @FXML
    public Text user_data_name;

    @FXML
    public Text user_data_role;

    @FXML
    public Text user_data_points;

    public void initializeModel(UserModel model) {
        userModel = model;
        setFxmlBindingsUser();
    }

    /**
     * Sets the bindings for the JavaFX UI fields
     */
    //userModel.experiencePointsProperty().getName()
    private void setFxmlBindingsUser() {
        user_data_name.textProperty().bind(userModel.firstNameProperty());
        user_data_role.textProperty().bind(userModel.privilegesProperty().get(0).privilegeNameProperty()); //TODO: set to role property
        profile_points.textProperty().bind(userModel.experiencePointsProperty().asString());
        user_data_points.textProperty().bind(userModel.experiencePointsProperty().asString());
        //user_data_points.textProperty().bind(userModel.experiencePointsProperty());
    }

    @FXML
    public Pane main;

    @FXML
    private Button main_button;

    @FXML
    private Button leader_button;

    @FXML
    private Button new_tasks_button;

    @FXML
    private Button new_users_button;

    @FXML
    private Button new_project_button;

    @FXML
    private Button profile_button;

    @FXML
    private Button back_button;

    @FXML
    private VBox main_page;

    @FXML
    private VBox leader_page;

    @FXML
    private VBox new_tasks_page;

    @FXML
    private VBox new_users_page;

    @FXML
    private VBox new_project_page;

    @FXML
    private VBox profile_page;

    @FXML
    public void show_main() {
        main_page.setVisible(true);
        leader_page.setVisible(false);
        new_tasks_page.setVisible(false);
        new_users_page.setVisible(false);
        new_project_page.setVisible(false);
        profile_page.setVisible(false);
    }

    ;

    @FXML
    public void show_leader() {
        main_page.setVisible(false);
        leader_page.setVisible(true);
        new_tasks_page.setVisible(false);
        new_users_page.setVisible(false);
        new_project_page.setVisible(false);
        profile_page.setVisible(false);
    }

    ;

    @FXML
    public void show_new_tasks() {
        main_page.setVisible(false);
        leader_page.setVisible(false);
        new_tasks_page.setVisible(true);
        new_users_page.setVisible(false);
        new_project_page.setVisible(false);
        profile_page.setVisible(false);
    }

    ;

    @FXML
    public void show_new_users() {
        main_page.setVisible(false);
        leader_page.setVisible(false);
        new_tasks_page.setVisible(false);
        new_users_page.setVisible(true);
        new_project_page.setVisible(false);
        profile_page.setVisible(false);
    }

    ;

    @FXML
    public void show_profile() {
        main_page.setVisible(false);
        leader_page.setVisible(false);
        new_tasks_page.setVisible(false);
        new_users_page.setVisible(false);
        new_project_page.setVisible(false);
        profile_page.setVisible(true);
    }

    ;

    @FXML
    public void show_new_project() {
        main_page.setVisible(false);
        leader_page.setVisible(false);
        new_tasks_page.setVisible(false);
        new_users_page.setVisible(false);
        new_project_page.setVisible(true);
        profile_page.setVisible(false);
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
        welcome.setVisible(true);
        main.setVisible(false);
    }

    @FXML
    public TextField new_task_title;

    @FXML
    public TextField new_task_points;

    @FXML
    public TextField new_task_description;

    @FXML
    public TextField new_task_skills;

    @FXML
    public TextField new_task_project;

    @FXML
    private Button create_task;

    @FXML
    public Text create_task_error;

    @FXML
    public void createTask() {
        handler = new GuiHandler();
        handler.makeTask();
    }

    @FXML
    public TextField new_user_name;

    @FXML
    public TextField new_user_role;

    @FXML
    public TextField new_user_skills;

    @FXML
    public TextField new_user_password;

    @FXML
    private Button create_user;

    @FXML
    public Text create_user_error;

    @FXML
    public void createUser() {
        handler.makeUser();
    }

    @FXML
    public VBox leaderboard;

    @FXML
    public VBox profile_skills;

    @FXML
    public Text profile_skill;

    @FXML
    public Text profile_points;

    @FXML
    public TextField new_project_name;

    @FXML
    public TextField new_project_description;

    @FXML
    private Button create_project;

    @FXML
    public Text create_project_error;

    @FXML
    public void createProject() {
        handler.makeProject();
    }


}