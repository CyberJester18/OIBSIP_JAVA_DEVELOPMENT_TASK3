# OIBSIP Java Task 3 – ATM Interface

## Objective
To develop a console-based ATM Interface using Java that simulates basic banking operations such as login authentication, balance inquiry, deposit, withdrawal, transfer, and transaction history.

---

## Tools & Technologies Used
- Java (JDK 11+)
- VS Code
- Java Extension Pack
- Git & GitHub

---

## Project Description
- The user logs in using a User ID and PIN.
- After successful authentication, ATM functionalities are unlocked.
- The system allows the user to:
  - Check balance
  - Deposit money
  - Withdraw money
  - Transfer money
  - View transaction history
  - Quit the application
- Transaction history is maintained during the session.

---

## Project Structure
- **ATMInterface.java** – Main class (login, menu, program flow)
- **User.java** – Stores user details and balance
- **ATMOperations.java** – Handles deposit, withdrawal, transfer, and balance check
- **Transaction.java** – Maintains transaction history

---

## How to Run the Project
1. Open the project folder in VS Code.
2. Navigate to the `src` folder.
3. Run `ATMInterface.java` using:
   - VS Code Run button  
   **OR**
   - Terminal:
     ```bash
     javac *.java
     java ATMInterface
     ```

---

## Login Credentials (for demo)
- **User ID:** harshita123  
- **PIN:** 1234  
- **Initial Balance:** ₹10,000

---

## Outcome
- A fully functional console-based ATM simulation.
- Demonstrates core Java concepts such as classes, objects, conditionals, loops, and collections.
- Suitable for internship evaluation and learning purposes.

---

## Author
**Harshita Thaiphule**  
BE IT – Third Year
