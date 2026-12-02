# SpendWise – Java Swing project (frontend + backend integrated)

## Requirements
- JDK 17 or newer (a JDK, not just a JRE - you need `javac`).
- VS Code with the "Extension Pack for Java" (for the VS Code route).

## Run in VS Code
1. File > Open Folder... and choose this folder (the one containing `src` and `transactions.csv`).
2. Wait for the Java extension to finish loading (bottom-right status bar).
3. Open `src/main/Main.java` and click **Run** above `main`, or press F5 (uses `.vscode/launch.json`).
4. Login: **admin** / **1234**.

## Run without VS Code
- Windows: double-click `run.bat`
- Mac/Linux: `./run.sh`

## What is connected to the backend
| Screen | Data source |
|---|---|
| Dashboard | Totals, monthly chart, category chart, recent transactions, budget bar - all live from the backend |
| Add Transaction | Validates, adds to the backend, appends to `transactions.csv`; every open window refreshes |
| Transaction History | Real transactions; search, filter, **Edit** and **Delete** (saved to CSV) |
| Analytics | Real income/expense totals, category pie chart, savings % |
| Budget | Per-category budgets saved to `budgets.csv`; "spent" = this calendar month's expenses |

## Data files (keep next to `src`)
- `transactions.csv` - `S.No, Date, Mode, Category, Amount, Income/Expense, Currency, Description`.
  Your teammate's 7-column file still loads; the Description column is added when you save.
  `Transfer-Out` rows are kept in the file but not counted (backend only models Income/Expense).
- `budgets.csv` - created automatically when you add a budget.
- Back up `transactions.csv` before experimenting.

## Layout
- `src/backend` - Transaction, Income, Expense, TransactionManager, AnalyticsManager, SpendingInsights, BudgetManager
- `src/data` - dashboard interface + backend adapter
- `src/gui` - Swing screens
- `src/app` - AppContext (shared state, refresh events), CsvStorage, BudgetStorage
- `src/main/Main.java` - app entry point
- `src/demo/ConsoleDemo.java` - the old console test (not part of the app)

## Known limits
- Login is hard-coded (admin/1234); Register doesn't create real accounts.
- Amounts are in INR.
