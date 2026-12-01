# PennyPath — Personal Finance Budget Planner

A ready-to-run mini project built with **HTML, Bootstrap 5, Tailwind CSS, JavaScript, and Java**. It contains 12 app screens (slides) and eight working finance tools.

## Run in 2 minutes

### Fastest: front-end only

Double-click `index.html`. The app works entirely in the browser and saves data with LocalStorage.

### Java server option

Use JDK 17+ in the project folder:

```powershell
javac java\BudgetServer.java
java -cp java BudgetServer .
```

Open `http://localhost:8080` in a browser.

## 8 implemented functions

1. Add income records
2. Add expense records
3. Create per-category budgets
4. Track savings goals
5. Bill/reminder checklist
6. Spending and budget reports
7. CSV transaction export
8. Backup and restore finance data

## 12 screens

Welcome, Dashboard, Income, Expenses, Budgets, Savings Goals, Bills & Reminders, Reports, Insights, Data & Settings, Help, and About.

## Notes

Bootstrap and Tailwind are loaded via CDN, so an internet connection is needed for their styling when you open the page. The budgeting functions themselves work offline after the page is loaded.
