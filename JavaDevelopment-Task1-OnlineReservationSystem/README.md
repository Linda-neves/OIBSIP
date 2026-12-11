# **Online Reservation System**



An Online Reservation System built with JavaFX and SQLite as part of the Oasis Infobyte (OIBSIP) Java Development Internship. The application allows users to register and authenticate accounts, book train tickets with automatic PNR generation, view active reservations, and cancel bookings with database persistence.





### **Features**



• User Authentication \& Registration: Secure login and new account creation backed by SQLite with duplicate password validation.

• Ticket Booking: Interactive reservation form that auto-populates train names from train numbers, validates journey dates and passenger  inputs, and generates a unique 6-character alphanumeric PNR.

• Booking Confirmation Dialog: Displays a detailed summary popup upon successful reservation.

• View Reservations: Displays all saved bookings from the local database with one-click refresh.

• Ticket Cancellation: Searches bookings by PNR, displays full reservation details for verification, and permanently removes confirmed cancellations from the database.





### Screenshots



##### Login \& Registration

##### Book a Reservation

##### View \& Cancel Reservations





### **Tech Stack**



• Language: Java 25

• GUI Framework: JavaFX (javafx-controls)

• Database: SQLite (org.xerial:sqlite-jdbc)

• Build \& Dependency Management: Apache Maven







### **Prerequisites**



• JDK 21 (or compatible Java version configured in pom.xml)

• Apache Maven (or an IDE with built-in Maven support such as Eclipse or VS Code)





### How to Run





#### Option 1: Using Maven (Terminal / VS Code)



1.Clone the repository:



git clone https://github.com/Linda-neves/OIBSIP.git

cd OIBSIP/JavaDevelopment-Task1-OnlineReservationSystem



2.Run the application with the JavaFX Maven plugin:



mvn javafx:run







#### Option 2: Using Eclipse



1\. Open Eclipse and select File > Import... > Maven > Existing Maven Projects.

2\. Browse to the JavaDevelopment-Task1-OnlineReservationSystem folder and click Finish.

3\. Right-click the project in Package Explorer > Run As > Maven build..., enter javafx:run in Goals, and click Run.







### Default Test Credentials \& Sample Trains



On first launch, UserData automatically creates reservations.db and seeds sample data:

• Test Accounts:

&#x09;• Username: user1 | Password: password1

&#x09;• Username: user2 | Password: password2

• Available Train Numbers:

&#x09;• 101 — Express A

&#x09;• 102 — Express B

&#x09;• 103 — Express C





### **Author**



• **Olinda Neves** — [GitHub Profile](https://github.com/Linda-neves)

