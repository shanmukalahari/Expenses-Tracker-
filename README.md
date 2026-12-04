# SpendWise

A personal finance tracker built with **Java Swing**. It lets you record income and expenses, view and manage your transaction history, set category budgets, and see spending analytics. The GUI is connected to a Java backend and stores its data in CSV files.

## Features
- Login screen (demo credentials below)
- Dashboard with balance, income, expenses, monthly spending chart, category chart, budget progress and recent transactions
- Add income and expense transactions (validated, saved to CSV)
- Transaction history with search, type filter, edit and delete
- Analytics: income vs expenses, category-wise pie chart, savings percentage
- Category budgets, saved between sessions
- All open windows refresh automatically when data changes

## Tech Stack
- Java (JDK 17+)
- Java Swing (GUI)
- CSV file storage (no database needed)

## Project Structure
- `src/main/Main.java` – application entry point
- `src/gui/` – Swing screens (Login, Dashboard, Add Transaction, History, Analytics, Budget)
- `src/backend/` – Transaction, Income, Expense, TransactionManager, AnalyticsManager, BudgetManager
- `src/data/` – dashboard data interface and backend adapter
- `src/app/` – AppContext (shared state and refresh events), CSV storage
- `src/demo/ConsoleDemo.java` – console test of the backend (not part of the app)
- `transactions.csv` – transaction data
- `budgets.csv` – created automatically when you add a budget

## OOP Concepts Used
- **Abstraction and inheritance:** `Transaction` is extended by `Income` and `Expense`
- **Interface:** `DashboardData` is implemented by `BackendDashboardData`
- **Polymorphism:** transactions are handled through the `Transaction` type
- **Encapsulation:** private fields with getters in the backend classes

## How to Run

### Requirements
- JDK 17 or newer (check with `javac -version`)
- VS Code with the **Extension Pack for Java** (Microsoft)

### In VS Code
1. Clone or download this repository.
2. Open the project folder in VS Code (**File > Open Folder**).
3. Wait for the Java extension to finish loading.
4. Open `src/main/Main.java` and click **Run**, or press **F5**.

### Without VS Code
- Windows: double-click `run.bat`
- Mac/Linux: run `./run.sh`

### Demo Login
- Username: `admin`
- Password: `1234`

## Data File Format
`transactions.csv` columns: `S.No, Date (dd-MM-yyyy), Mode, Category, Amount, Income/Expense, Currency, Description`

## Known Limitations
- Login is hard-coded and Register does not create real accounts
- Amounts are in INR
- `Transfer-Out` rows in the CSV are kept but not counted in totals
