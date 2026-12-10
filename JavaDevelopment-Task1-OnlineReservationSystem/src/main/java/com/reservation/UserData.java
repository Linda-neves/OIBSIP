package com.reservation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Manages SQLite database connectivity and schema initialization for the Online Reservation System
 * @author Olinda Neves
 */
public class UserData {
	
	/**
     * JDBC connection URL pointing to the local SQLite database file.
     */
    public static final String USERDATA_URL = "jdbc:sqlite:reservations.db";

    /**
     * Opens and returns a JDBC connection to the local SQLite database.
     * @return an active {@link Connection} to {@code reservations.db}
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(USERDATA_URL);
    }

    /**
     * Creates the required database tables if they do not exist and inserts
     */
    public static void createTable() {
        String userSql = "CREATE TABLE IF NOT EXISTS users ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " username TEXT NOT NULL UNIQUE,"
                + " password TEXT NOT NULL"
                + ");";

        String reservationSql = "CREATE TABLE IF NOT EXISTS reservations ("
                + " pnr TEXT PRIMARY KEY,"
                + " passenger_name TEXT NOT NULL,"
                + " train_number INTEGER NOT NULL,"
                + " train_name TEXT NOT NULL,"
                + " class_type TEXT NOT NULL,"
                + " source TEXT NOT NULL,"
                + " destination TEXT NOT NULL,"
                + " date TEXT NOT NULL"
                + ");";

        String trainSql = "CREATE TABLE IF NOT EXISTS trains ("
                + " train_number INTEGER PRIMARY KEY,"
                + " train_name TEXT NOT NULL"
                + ");";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(userSql);
            stmt.execute(reservationSql);
            stmt.execute(trainSql);

            stmt.execute("INSERT OR IGNORE INTO users (username, password) VALUES ('user1', 'password1'), ('user2', 'password2');");
            stmt.execute("INSERT OR IGNORE INTO trains (train_number, train_name) VALUES (101, 'Express A'), (102, 'Express B'), (103, 'Express C');");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}