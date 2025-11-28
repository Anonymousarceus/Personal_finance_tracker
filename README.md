# Personal Finance Tracker 💰

A comprehensive Personal Finance Management System built with Spring Boot (backend) and React (frontend). This application helps users track income, expenses, manage budgets, set financial goals, and generate detailed reports.

## 🌟 Features

### Backend (Spring Boot)
- **User Authentication & Authorization**: JWT-based secure authentication
- **Transaction Management**: Track income and expenses with detailed categorization
- **Budget Management**: Create and monitor budgets with alerts
- **Goal Setting**: Set and track financial goals
- **Analytics Dashboard**: Comprehensive financial insights
- **Report Export**: Generate CSV and PDF reports
- **RESTful API**: Well-documented APIs with Swagger/OpenAPI
- **Database**: MySQL with Spring Data JPA

### Frontend (React)
- **Modern UI/UX**: Clean and intuitive interface with responsive design
- **Dashboard**: Visual analytics with charts and graphs
- **Transaction Management**: Easy-to-use forms for tracking finances
- **Budget Monitoring**: Real-time budget tracking with progress bars
- **Goal Tracking**: Visual progress indicators for financial goals
- **Export Functionality**: Download reports in CSV/PDF format
- **Toast Notifications**: User-friendly feedback system

## 🛠️ Tech Stack

### Backend
- Java 17
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- MySQL Database
- Maven
- Swagger/OpenAPI 3.0
- iText (PDF generation)
- OpenCSV (CSV generation)
- Lombok

### Frontend
- React 18
- React Router DOM
- Axios
- Recharts (Data visualization)
- Lucide React (Icons)
- Vite (Build tool)
- React Hot Toast (Notifications)

## 📋 Prerequisites

- JDK 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Node.js 18+ and npm/yarn

## 🚀 Getting Started

### Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE finance_tracker;
```

2. Update database credentials in `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_tracker
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

## 📚 API Documentation

Once the backend is running, access Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## 🎯 Key API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration

### Transactions
- `GET /api/transactions` - Get all transactions
- `POST /api/transactions` - Create transaction
- `PUT /api/transactions/{id}` - Update transaction
- `DELETE /api/transactions/{id}` - Delete transaction

### Budgets
- `GET /api/budgets` - Get all budgets
- `POST /api/budgets` - Create budget
- `PUT /api/budgets/{id}` - Update budget

### Goals
- `GET /api/goals` - Get all goals
- `POST /api/goals` - Create goal
- `POST /api/goals/{id}/contribute` - Add contribution to goal

### Dashboard
- `GET /api/dashboard` - Get dashboard analytics

### Reports
- `GET /api/reports/export/csv` - Export to CSV
- `GET /api/reports/export/pdf` - Export to PDF

## 🎨 UI Features

- **Responsive Design**: Works seamlessly on desktop, tablet, and mobile
- **Dark Mode Support**: Easy on the eyes
- **Interactive Charts**: Visual representation of financial data
- **Intuitive Forms**: User-friendly input forms with validation
- **Progress Indicators**: Visual feedback for budgets and goals
- **Export Options**: Download reports with a single click

## 📂 Project Structure

```
finance-tracker/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/bajaj/finance/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── controller/      # REST controllers
│   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── model/           # Entity models
│   │   │   │   ├── repository/      # JPA repositories
│   │   │   │   ├── security/        # Security & JWT
│   │   │   │   └── service/         # Business logic
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
└── frontend/
    ├── src/
    │   ├── components/          # Reusable components
    │   ├── pages/               # Page components
    │   ├── services/            # API services
    │   ├── App.jsx              # Main app component
    │   └── main.jsx             # Entry point
    ├── package.json
    └── vite.config.js
```

## 🔒 Security

- JWT-based authentication
- Password encryption with BCrypt
- Protected API endpoints
- CORS configuration
- SQL injection prevention through JPA

## 🎓 Learning Outcomes

This project demonstrates:
- Full-stack application development
- RESTful API design and implementation
- Database design and management
- Authentication and authorization
- Data aggregation and reporting
- Modern UI/UX practices
- State management in React
- API integration

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License.

## 👥 Contact

For any queries, please reach out to the development team.

## 🙏 Acknowledgments

- Spring Boot Documentation
- React Documentation
- Bajaj Finserv for domain inspiration
- Open source community

---

**Built with ❤️ for Bajaj Finance Domain**
