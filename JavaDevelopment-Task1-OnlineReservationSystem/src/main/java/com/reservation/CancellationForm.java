package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * Provides a JavaFX user interface component for looking up and cancelling
 * existing train reservations using a 6-character PNR number.
 * @author Olinda Neves
 */
public class CancellationForm extends VBox {

	/**
	 * Method to create and setup a cancellation section 
	 */
    public CancellationForm() {
        setAlignment(Pos.TOP_CENTER);
        setSpacing(10);
        setPadding(new Insets(15));

        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);

        Label pnrLabel = new Label("PNR Number:");
        TextField pnrField = new TextField();
        pnrField.setPromptText("Enter 6-character PNR");

        Button fetchButton = new Button("Fetch Booking");
        inputBox.getChildren().addAll(pnrLabel, pnrField, fetchButton);

        Label detailsLabel = new Label("Booking Details:");
        TextArea detailsArea = new TextArea();
        detailsArea.setEditable(false);
        detailsArea.setPrefHeight(180);
        detailsArea.setStyle("-fx-font-family: monospace; -fx-font-size: 12px;");

        Button cancelButton = new Button("Confirm Cancellation");
        cancelButton.setDisable(true);

        Label statusLabel = new Label();
        statusLabel.setWrapText(true);

        final String[] fetchedPnr = {null};

        fetchButton.setOnAction(e -> {
            String pnr = pnrField.getText().trim().toUpperCase();
            if (!pnr.isEmpty()) {
                String sql = "SELECT * FROM reservations WHERE pnr = ?";
                try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, pnr);
                    ResultSet result = pstmt.executeQuery();

                    if (result.next()) {
                        fetchedPnr[0] = pnr;
                        statusLabel.setText("");
                        String details = String.format(
                            "PNR Number: %s%nPassenger Name: %s%nTrain Number: %d%nTrain Name: %s%nClass Type: %s%nSource: %s%nDestination: %s%nDate: %s",
                            result.getString("pnr"),
                            result.getString("passenger_name"),
                            result.getInt("train_number"),
                            result.getString("train_name"),
                            result.getString("class_type"),
                            result.getString("source"),
                            result.getString("destination"),
                            result.getString("date")
                        );
                        detailsArea.setText(details);
                        cancelButton.setDisable(false);
                    } else {
                        fetchedPnr[0] = null;
                        detailsArea.clear();
                        statusLabel.setTextFill(Color.RED);
                        statusLabel.setText("No reservation found with PNR: " + pnr);
                        cancelButton.setDisable(true);
                    }
                } catch (SQLException ex) {
                    statusLabel.setTextFill(Color.RED);
                    statusLabel.setText("Database Error: " + ex.getMessage());
                }
            } else {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Please enter a PNR number.");
            }
        });

        cancelButton.setOnAction(e -> {
            if (fetchedPnr[0] == null) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("No reservation selected for cancellation.");
                return;
            }

            Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmationAlert.setTitle("Confirm Cancellation");
            confirmationAlert.setHeaderText("Are you sure?");
            confirmationAlert.setContentText("Do you want to permanently cancel PNR " + fetchedPnr[0] + "?");

            Optional<ButtonType> result = confirmationAlert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                String sql = "DELETE FROM reservations WHERE pnr = ?";
                try (Connection conn = UserData.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, fetchedPnr[0]);
                    int rowsAffected = pstmt.executeUpdate();

                    if (rowsAffected > 0) {
                        statusLabel.setTextFill(Color.GREEN);
                        statusLabel.setText("Reservation cancelled successfully.");
                        pnrField.clear();
                        detailsArea.clear();
                        fetchedPnr[0] = null;
                        cancelButton.setDisable(true);
                    } else {
                        statusLabel.setTextFill(Color.RED);
                        statusLabel.setText("Failed to cancel reservation. Try again.");
                    }
                } catch (SQLException ex) {
                    statusLabel.setTextFill(Color.RED);
                    statusLabel.setText("Database Error: " + ex.getMessage());
                }
            }
        });

        getChildren().addAll(inputBox, detailsLabel, detailsArea, cancelButton, statusLabel);
    }
}