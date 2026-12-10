package com.reservation;

import javafx.application.Application;
import javafx.stage.Stage;

public class OnlineReservationSystem extends Application {

    @Override
    public void start(Stage primaryStage) {
        UserData.createTable();
        LoginRegisterPane.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}