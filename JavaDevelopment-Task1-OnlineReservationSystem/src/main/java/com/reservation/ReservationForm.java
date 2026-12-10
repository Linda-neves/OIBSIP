package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Random;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Main dashboard interface for booking, viewing, and cancelling train reservations.
 * @author Olinda Neves
 */
public class ReservationForm extends BorderPane {

	/**
	 * Constructs the main reservation dashboard
	 * @param primaryStage the primary application stage used to return to the login view on logout
	 */
    public ReservationForm(Stage primaryStage) {
        setPadding(new Insets(15));

        Label titleLabel = new Label("Transportation Reservation");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        setTop(titleLabel);
        BorderPane.setAlignment(titleLabel, Pos.CENTER);
        BorderPane.setMargin(titleLabel, new Insets(0, 0, 10, 0));

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.getTabs().addAll(
            new Tab("Reserve", buildReservePane()),
            new Tab("View Reservations", buildViewReservationsPane()),
            new Tab("Cancel Reservation", new CancellationForm())
        );

        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> LoginRegisterPane.show(primaryStage));

        HBox bottomBox = new HBox(10, logoutButton);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(10, 15, 5, 15));

        setCenter(tabPane);
        setBottom(bottomBox);
    }

    /**
     * Builds the ticket booking form, validates passenger and journey inputs, generates a unique PNR, and saves new reservations to the database.
     */
    private GridPane buildReservePane() {
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(15));

        Label passengerNameLabel = new Label("Passenger Name:");
        TextField passengerNameField = new TextField();
        passengerNameField.setPromptText("Enter passenger name");

        Label trainNumberLabel = new Label("Train Number:");
        TextField trainNumberField = new TextField();
        trainNumberField.setPromptText("e.g. 101, 102, 103");

        Label trainNameLabel = new Label("Train Name:");
        TextField trainNameField = new TextField();
        trainNameField.setEditable(false);

        Label classTypeLabel = new Label("Class Type:");
        ChoiceBox<String> classChoiceBox = new ChoiceBox<>();
        classChoiceBox.getItems().addAll("First Class", "Second Class", "Third Class");
        classChoiceBox.setValue("First Class");

        Label dateLabel = new Label("Date of Journey:");
        DatePicker datePicker = new DatePicker(LocalDate.now().plusDays(1));
        datePicker.setEditable(false);

        Label sourceLabel = new Label("Source Station:");
        TextField sourceField = new TextField();
        sourceField.setPromptText("Enter source station");

        Label destinationLabel = new Label("Destination Station:");
        TextField destinationField = new TextField();
        destinationField.setPromptText("Enter destination station");

        Button reserveButton = new Button("Book Ticket");

        Label statusLabel = new Label();
        statusLabel.setWrapText(true);
        statusLabel.setMaxWidth(350);

        trainNumberField.textProperty().addListener((observable, oldValue, newValue) -> {
            trainNameField.setText(getTrainName(newValue));
        });

        gridPane.add(passengerNameLabel, 0, 0);
        gridPane.add(passengerNameField, 1, 0);
        gridPane.add(trainNumberLabel, 0, 1);
        gridPane.add(trainNumberField, 1, 1);
        gridPane.add(trainNameLabel, 0, 2);
        gridPane.add(trainNameField, 1, 2);
        gridPane.add(classTypeLabel, 0, 3);
        gridPane.add(classChoiceBox, 1, 3);
        gridPane.add(dateLabel, 0, 4);
        gridPane.add(datePicker, 1, 4);
        gridPane.add(sourceLabel, 0, 5);
        gridPane.add(sourceField, 1, 5);
        gridPane.add(destinationLabel, 0, 6);
        gridPane.add(destinationField, 1, 6);
        gridPane.add(reserveButton, 1, 7);
        gridPane.add(statusLabel, 0, 8, 2, 1);

        reserveButton.setOnAction(e -> {
            String name = passengerNameField.getText().trim();
            String trainNumber = trainNumberField.getText().trim();
            String trainName = trainNameField.getText().trim();
            String classType = classChoiceBox.getValue();
            LocalDate date = datePicker.getValue();
            String source = sourceField.getText().trim();
            String destination = destinationField.getText().trim();

            if (name.isEmpty() || trainNumber.isEmpty() || classType == null || date == null || source.isEmpty() || destination.isEmpty()) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Please fill in all fields.");
                return;
            }

            int trainNum;
            try {
                trainNum = Integer.parseInt(trainNumber);
            } catch (NumberFormatException ex) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Train number must be numeric.");
                return;
            }

            if (trainName.isEmpty() || trainName.equals("Train not found") || trainName.equals("Invalid Train Number")) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Please enter a valid train number (101, 102, or 103).");
                return;
            }

            if (date.isBefore(LocalDate.now())) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Please select today or a future date.");
                return;
            }

            String pnr = generatePNR();
            String sql = "INSERT INTO reservations (pnr, passenger_name, train_number, train_name, class_type, source, destination, date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, pnr);
                pstmt.setString(2, name);
                pstmt.setInt(3, trainNum);
                pstmt.setString(4, trainName);
                pstmt.setString(5, classType);
                pstmt.setString(6, source);
                pstmt.setString(7, destination);
                pstmt.setString(8, date.toString());
                pstmt.executeUpdate();

                String summary = String.format(
                    "PNR Number: %s%nPassenger: %s%nTrain: %d - %s%nClass: %s%nRoute: %s to %s%nDate: %s",
                    pnr, name, trainNum, trainName, classType, source, destination, date
                );

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Booking Confirmed");
                alert.setHeaderText("Reservation Successful!");
                alert.setContentText(summary);
                alert.showAndWait();

                statusLabel.setTextFill(Color.GREEN);
                statusLabel.setText("Booked! PNR: " + pnr);

                passengerNameField.clear();
                trainNumberField.clear();
                trainNameField.clear();
                classChoiceBox.setValue("First Class");
                sourceField.clear();
                destinationField.clear();
                datePicker.setValue(LocalDate.now().plusDays(1));

            } catch (SQLException ex) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Database Error: " + ex.getMessage());
            }
        });

        return gridPane;
    }

    /**
     * Builds the reservation history view that queries and displays all booked tickets from the database.
     */
    private VBox buildViewReservationsPane() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));
        box.setAlignment(Pos.TOP_CENTER);

        Button refreshButton = new Button("Refresh Reservations");
        TextArea listArea = new TextArea();
        listArea.setEditable(false);
        listArea.setPrefHeight(280);
        listArea.setStyle("-fx-font-family: monospace; -fx-font-size: 12px;");

        Runnable loadBookings = () -> {
            StringBuilder sb = new StringBuilder();
            String sql = "SELECT * FROM reservations";
            try (Connection conn = UserData.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    sb.append(String.format("PNR: %s | %s | Train %d (%s) | %s | %s -> %s | %s%n",
                        rs.getString("pnr"),
                        rs.getString("passenger_name"),
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("class_type"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("date")
                    ));
                }
                listArea.setText(sb.length() > 0 ? sb.toString() : "No reservations found.");
            } catch (SQLException ex) {
                listArea.setText("Database Error: " + ex.getMessage());
            }
        };

        refreshButton.setOnAction(e -> loadBookings.run());
        loadBookings.run();

        box.getChildren().addAll(refreshButton, listArea);
        return box;
    }

    /**
     * Looks up the train name associated with a given train number from the database.
     * @param trainNumber the train number entered by the user
     * @return the matching train name, or a status message if invalid or not found
     */
    private String getTrainName(String trainNumber) {
    	if (trainNumber == null || trainNumber.trim().isEmpty()) 
    	{
    		return "";
    		}
    		try {
    		int number = Integer.parseInt(trainNumber.trim());
    		String sql = "SELECT train_name FROM trains WHERE train_number = ?";
    		try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
    		pstmt.setInt(1, number);
    		ResultSet result = pstmt.executeQuery();
    		if (result.next()) {
    		return result.getString("train_name");
    		} else {
    		return "Train not found";
    		}
    		} catch (SQLException e) {
    		return "DB Error";
    		}
    		} catch (NumberFormatException e) {
    		return "Invalid Train Number";
    		}
        }
    
    /**
     * Generates a random 6-character alphanumeric Passenger Name Record (PNR) code.
     */
    private String generatePNR() {
    	String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    	StringBuilder pnr = new StringBuilder();
    	Random random = new Random();
    	for (int i = 0; i < 6; i++) {
    	pnr.append(characters.charAt(random.nextInt(characters.length())));
    	}
    	return pnr.toString();
    	}
    	

    }