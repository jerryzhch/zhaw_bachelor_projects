package ch.zhaw.it.pm2.taskhunter;

import ch.zhaw.it.pm2.taskhunter.mvc.views.GuiView;
import javafx.application.Application;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class GuiRun {
    private static final Logger logger = Logger.getLogger(App.class.getCanonicalName());


    public static void main(String[] args) {
        // Initialize LogManager: must only be done once at application startup
        try {
            InputStream config = App.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            logger.log(Level.CONFIG, "No log.properties", e);
        }
        Application.launch(GuiView.class, args);

    }
}
