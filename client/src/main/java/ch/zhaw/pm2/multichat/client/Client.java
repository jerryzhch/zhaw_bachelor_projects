package ch.zhaw.pm2.multichat.client;

import javafx.application.Application;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

/**
 * The Client class is the entry point of the client application and launches it
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class Client {
    private static final Logger LOGGER = Logger.getLogger(Client.class.getCanonicalName());

    /**
     * The entry point of the client application
     *
     * @param args are the passed command line arguments
     */
    public static void main(String[] args) {
        // Initialize LogManager: must only be done once at application startup
        try {
            InputStream config = Client.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
        // Start UI
        LOGGER.info("Starting Client Application");
        Application.launch(ClientUI.class, args);
        LOGGER.info("Client Application ended");
    }
}

