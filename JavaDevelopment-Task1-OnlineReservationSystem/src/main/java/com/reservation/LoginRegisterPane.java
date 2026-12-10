package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * Provides the user authentication and account registration interface for the Online Reservation System.
 * @author Olinda Neves
 */
public class LoginRegisterPane extends GridPane {

	//attribute
    private Label mLabel;

    /**
     * Constructs either a login form or a user registration form inside a grid layout.
     * @param primaryStage the main application stage used to transition scenes after login
     * @param isLogin checks if user exists or not
     */
    public LoginRegisterPane(Stage primaryStage, boolean isLogin) {
        setAlignment(Pos.CENTER);
        setHgap(10);
        setVgap(10);
        setPadding(new Insets(20));

        if (isLogin) {
            buildLoginPane(primaryStage);
        } else {
            buildRegisterPane();
        }
    }

    /**
     * Builds the login input controls and configures database credential verification.
     * @param primaryStage the main application stage to update upon successful login
     */
    private void buildLoginPane(Stage primaryStage) {
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        Button loginButton = new Button("Login");
        mLabel = new Label();
        mLabel.setTextFill(Color.RED);
        mLabel.setWrapText(true);

        add(usernameLabel, 0, 0);
        add(usernameField, 1, 0);
        add(passwordLabel, 0, 1);
        add(passwordField, 1, 1);
        add(loginButton, 1, 2);
        add(mLabel, 0, 3, 2, 1);

        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                mLabel.setTextFill(Color.RED);
                mLabel.setText("Please enter both username and password.");
                return;
            }

            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                pstmt.setString(2, password);
                ResultSet result = pstmt.executeQuery();

                if (result.next()) {
                    ReservationForm reservationForm = new ReservationForm(primaryStage);
                    Scene mainScene = new Scene(reservationForm, 600, 500);
                    primaryStage.setTitle("Online Reservation System");
                    primaryStage.setScene(mainScene);
                } else {
                    mLabel.setTextFill(Color.RED);
                    mLabel.setText("Access Denied: Invalid username or password.");
                }
            } catch (SQLException ex) {
                mLabel.setTextFill(Color.RED);
                mLabel.setText("Database Error: " + ex.getMessage());
            }
        });
    }

    /**
     * Builds the registration input controls and configures new user insertion into the database
     */
    private void buildRegisterPane() {
        Label usernameRLabel = new Label("Username:");
        TextField usernameRField = new TextField();
        Label passwordRLabel = new Label("Password:");
        PasswordField passwordRField = new PasswordField();
        Label confirmRLabel = new Label("Confirm Password:");
        PasswordField confirmRField = new PasswordField();
        Button registerButton = new Button("Register");
        mLabel = new Label();
        mLabel.setWrapText(true);

        add(usernameRLabel, 0, 0);
        add(usernameRField, 1, 0);
        add(passwordRLabel, 0, 1);
        add(passwordRField, 1, 1);
        add(confirmRLabel, 0, 2);
        add(confirmRField, 1, 2);
        add(registerButton, 1, 3);
        add(mLabel, 0, 4, 2, 1);

        registerButton.setOnAction(e -> {
            String username = usernameRField.getText().trim();
            String password = passwordRField.getText();
            String confirmPassword = confirmRField.getText();

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                mLabel.setTextFill(Color.RED);
                mLabel.setText("Please fill in all fields.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                mLabel.setTextFill(Color.RED);
                mLabel.setText("Passwords do not match.");
                return;
            }

            String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
            try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                pstmt.setString(2, password);
                pstmt.executeUpdate();

                mLabel.setTextFill(Color.GREEN);
                mLabel.setText("Registration successful! Switch to the Login tab.");
                usernameRField.clear();
                passwordRField.clear();
                confirmRField.clear();
            } catch (SQLException ex) {
                mLabel.setTextFill(Color.RED);
                if (ex.getMessage().contains("UNIQUE constraint failed")) {
                    mLabel.setText("Username already exists. Please choose another.");
                } else {
                    mLabel.setText("Database Error: " + ex.getMessage());
                }
            }
        });
    }

    /**
     * Displays the tabbed Login and Register window on the given stage.
     * @param primaryStage the primary stage on which to render the authentication scene
     */
    public static void show(Stage primaryStage) {
        primaryStage.setTitle("Transport Reservation - Login");

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.getTabs().addAll(
            new Tab("Login", new LoginRegisterPane(primaryStage, true)),
            new Tab("Register", new LoginRegisterPane(primaryStage, false))
        );

        Scene scene = new Scene(tabPane, 420, 320);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}