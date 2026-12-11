# ATM Interface (Java Console Application)



A console-based ATM simulation developed in Java that demonstrates core Object-Oriented Programming (OOP) concepts—including encapsulation, separation of concerns, and multi-class architecture.



### Key Features



• Secure Authentication: Validates User ID and PIN with a 3-attempt lockout mechanism.

• Withdrawals \& Deposits: Updates account balances in real time with input and overdraft validation (Insufficient Funds protection).

• Inter-Account Transfers: Validates recipient accounts and funds before transferring money and logging records for both sender and recipient.

• Transaction History: Tracks and displays all session transactions using ArrayList.



### Project Structure



• Main.java — Initializes sample bank accounts and launches the ATM.

• ATM.java — Handles user menus, console I/O, and login attempts.

• Bank.java — Manages registered accounts and user authentication.

• Account.java — Encapsulates user details, balance operations, and transaction logs.

• Transaction.java — Models individual transaction records with timestamps and balances.





### Prerequisites



• Java Development Kit (JDK) 17 or higher

• Maven (optional, if building via terminal)



#### How to Run



1.Clone the repository:



git clone https://github.com/your-username/your-repo-name.git

cd your-repo-name



2.Run via Maven:



mvn compile exec:java -Dexec.mainClass="com.atm.

Or open Main.java in your IDE (VS Code / IntelliJ) and click Run.







### Demo Login Credentials



• Account 1: User ID 1001 | PIN 1234

• Account 2: User ID 1002 | PIN 4321



**Author**
---



• **Olinda Neves** — [GitHub Profile](https://github.com/Linda-neves)



