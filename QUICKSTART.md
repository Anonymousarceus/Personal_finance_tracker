# Quick Start Guide

## Prerequisites Check
- [ ] JDK 17 installed
- [ ] Maven installed
- [ ] MySQL installed and running
- [ ] Node.js 18+ installed

## Step 1: Database Setup (5 minutes)

1. Open MySQL Workbench or MySQL CLI
2. Run:
```sql
CREATE DATABASE finance_tracker;
```

3. Update credentials in `backend/src/main/resources/application.properties`

## Step 2: Backend Setup (5 minutes)

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Wait for "Started FinanceTrackerApplication" message.
Backend runs on: http://localhost:8080

## Step 3: Frontend Setup (5 minutes)

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on: http://localhost:3000

## Step 4: First Time Usage

1. Open browser: http://localhost:3000
2. Click "Sign up" to create account
3. Fill registration form
4. Login with credentials
5. Explore the dashboard!

## API Documentation

Visit: http://localhost:8080/swagger-ui.html

## Common Issues

### MySQL Connection Error
- Check MySQL is running
- Verify credentials in application.properties
- Ensure database exists

### Port Already in Use
- Backend: Change port in application.properties
- Frontend: Change port in vite.config.js

### Build Errors
- Run `mvn clean install -U` for backend
- Delete `node_modules` and run `npm install` again for frontend

## Default Categories to Create

Use these category IDs when creating transactions:
1. Food & Dining
2. Transportation
3. Shopping
4. Entertainment
5. Bills & Utilities
6. Healthcare
7. Education
8. Salary
9. Business Income
10. Investments

## Testing Credentials

After signup, use your credentials to login. There's no default admin account.

## Need Help?

Check README.md for detailed documentation or raise an issue on GitHub.
