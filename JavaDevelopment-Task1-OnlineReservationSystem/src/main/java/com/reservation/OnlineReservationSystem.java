package com.reservation;

import javafx.application.Application;
import javafx.stage.Stage;


/**
 * Main entry point for the Online Reservation System JavaFX application.
 *
 * Initializes the local SQLite database schema and launches the primary
 * login and registration stage.
 * @author Olinda Neves
 */
public class OnlineReservationSystem extends Application {

	/**
	 * Initializes the database tables and displays the initial login screen.
	 * @param primaryStage the primary window stage
	 */
    @Override
    public void start(Stage primaryStage) {
        UserData.createTable();
        LoginRegisterPane.show(primaryStage);
    }

    /**
     * Launches the JavaFX application.
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        launch(args);
    }
}