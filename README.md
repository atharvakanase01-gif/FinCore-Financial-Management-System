
# 💳 FinCore — Financial Management & Analytics System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![SQL](https://img.shields.io/badge/SQL-003B57?style=for-the-badge)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## 📖 About the Project

FinCore is a full-stack financial management and analytics application built using Java, Python and SQL.

The platform allows users to manage income and expenses, monitor financial balances, analyze spending patterns and generate financial reports.

**Smart Finance. Smarter Decisions.**

---

## ✨ Key Features

- 💰 Income and expense management
- 📊 Interactive financial dashboard
- 💳 Transaction history and management
- 📈 Real-time balance calculation
- 🥧 Category-wise spending analysis
- 🐍 Python-based financial reporting
- 🚨 Rule-based large transaction alerts
- 🗄️ Persistent H2 SQL database
- 🔗 REST API integration
- ✅ Input validation
- 📱 Responsive user interface
- 🎨 Modern financial dashboard design

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | REST API and business logic |
| Python | Financial analytics and reporting |
| SQL | Database operations and queries |
| H2 Database | Persistent relational database |
| JDBC | Java database connectivity |
| HTML5 | Frontend structure |
| CSS3 | Responsive dashboard styling |
| JavaScript | Dynamic frontend functionality |
| Apache Maven | Dependency and build management |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

```mermaid
graph TD
    A[User Browser] --> B[HTML CSS JavaScript]
    B --> C[Java Spring Boot REST API]
    C --> D[JDBC]
    D --> E[H2 SQL Database]
    F[Python Analytics Engine] --> C
    F --> G[Financial Reports]
    F --> H[Large Expense Alerts]
```

Java handles the application backend and transaction
management. SQL manages persistent financial records,
while Python retrieves transaction data through REST
APIs to generate financial reports.

---

## 📂 Project Structure

```text
FinCore/
├── analytics/
│   └── report.py
├── src/
│   └── main/
│       ├── java/
│       │   └── com/fincore/fincore/
│       │       ├── FincoreApplication.java
│       │       └── TransactionController.java
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   ├── style.css
│           │   └── app.js
│           ├── application.properties
│           └── schema.sql
├── pom.xml
├── .gitignore
└── README.md
```

---

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK 21 or compatible newer version
- Python 3
- Apache Maven
- Git
- Web browser

### 1. Clone the Repository

```bash
git clone https://github.com/atharvakanase01-gif/FinCore-Financial-Management-System.git
cd FinCore-Financial-Management-System
```

### 2. Start the Java Backend

```bash
mvn spring-boot:run
```

### 3. Open the Application

Visit the local dashboard:

http://127.0.0.1:8081

The SQL database is initialized automatically.

### 4. Run Python Analytics

Keep the Java server running and open another terminal.

```bash
python analytics/report.py
```

Ensure that the Python API URL uses port 8081.

---

## 🔌 REST API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/transactions | Retrieve transactions |
| POST | /api/transactions | Create a transaction |
| DELETE | /api/transactions/{id} | Delete a transaction |
| GET | /api/transactions/summary | Financial summary |

### Sample Transaction

```json
{
    "title": "Monthly Salary",
    "amount": 50000,
    "category": "Salary",
    "type": "income"
}
```

---

## 🐍 Python Analytics

The Python reporting module communicates with the
Java backend using REST APIs.

Analytics include:

- Total income
- Total expenses
- Net financial balance
- Category-wise spending
- Expense percentages
- Rule-based large expense alerts

The alerts are educational threshold-based checks,
not machine learning fraud detection.

---

## 🗄️ SQL Database

FinCore uses H2, a lightweight relational SQL database.

The database demonstrates:

- Table creation
- Primary keys
- Data validation constraints
- SQL aggregation functions
- Parameterized queries
- Transaction insertion and deletion
- Persistent database storage

---

## 📊 Development Status

- [x] Java Spring Boot backend
- [x] SQL database integration
- [x] REST API implementation
- [x] Frontend dashboard
- [x] Python analytics module
- [x] Successful local server startup
- [ ] Complete functional testing
- [ ] Cloud deployment

---

## 🚀 Future Enhancements

- [ ] User authentication and registration
- [ ] AI-powered financial insights
- [ ] Budget planning and management
- [ ] Machine learning anomaly detection
- [ ] Monthly financial reports
- [ ] Downloadable PDF statements
- [ ] PostgreSQL integration
- [ ] Advanced financial charts
- [ ] Dark and light mode
- [ ] Docker containerization
- [ ] Automated testing and CI/CD
- [ ] Public live application deployment

---

## 📚 Learning Outcomes

This project demonstrates practical experience in:

- Java backend development
- Spring Boot application architecture
- Python programming and analytics
- SQL database management
- REST API development
- Cross-language application integration
- Full-stack software development
- Maven dependency management
- Git and GitHub workflows

---

## ⚠️ Disclaimer

FinCore is an educational portfolio project.

It is not a real banking application, payment
processing service or financial advisory platform.

The current version does not include user
authentication. Do not enter confidential financial
information or expose the application publicly
without additional security improvements.

---

## 👨‍💻 Developer

**Atharva Kanase**

Aspiring Software Developer | Java | Python | SQL |
Full Stack Development | Generative AI

[GitHub Profile](https://github.com/atharvakanase01-gif)

---

⭐ If you find this project useful, consider
giving the repository a star.

**FinCore — Smart Finance. Smarter Decisions.**
