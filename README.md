# 💎 FinanceFlow Pro

A comprehensive personal finance management application built with Spring Boot, featuring user authentication, expense tracking, income management, budget planning, and detailed financial reports.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [Usage Guide](#usage-guide)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Security Features](#security-features)
- [API Endpoints](#api-endpoints)
- [Troubleshooting](#troubleshooting)
- [Future Enhancements](#future-enhancements)

---

## ✨ Features

### 🔐 User Authentication & Authorization
- **User Registration**: Create new accounts with username, email, password, full name, and phone
- **Secure Login**: BCrypt password encryption with Spring Security
- **Session Management**: Secure session handling with logout functionality
- **User Profiles**: View and edit personal information with financial statistics

### 💰 Expense Management
- **Add Expenses**: Record expenses with amount, date, category, and description
- **Categorization**: 8 predefined categories (Food, Transport, Entertainment, Utilities, Shopping, Healthcare, Education, Other)
- **View Expenses**: List all expenses with filtering by category
- **Delete Expenses**: Remove unwanted expense records
- **User-Specific Data**: Each user sees only their own expenses

### 📈 Income Tracking
- **Add Income**: Record income with amount, date, and source
- **View Income**: List all income records
- **Delete Income**: Remove income entries
- **Monthly Totals**: Calculate total income for any month

### 🎯 Budget Planning
- **Set Budgets**: Define monthly spending limits for each category
- **Budget Tracking**: Real-time tracking of spending vs. budget
- **Progress Indicators**: Visual progress bars showing budget utilization
- **Budget Alerts**: See remaining budget and percentage used

### 📊 Dashboard & Reports
- **Financial Overview**: Current month's income, expenses, and balance
- **Category-wise Analysis**: Spending breakdown by category
- **Budget Performance**: Track budget utilization across categories
- **Visual Reports**: Color-coded cards and progress indicators

### 👤 User Profile
- **Profile Management**: Update email, full name, and phone number
- **Financial Statistics**: View total expenses, incomes, and budgets
- **Monthly Summary**: Current month's financial performance with balance
- **Account Information**: View account creation date and user stats

---

## 🛠️ Technologies Used

### Backend
- **Java 17**: Core programming language
- **Spring Boot 3.1.5**: Application framework
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database access and ORM
- **Hibernate 6.2.13**: JPA implementation
- **H2 Database**: In-memory database (can be switched to MySQL/PostgreSQL)
- **Maven**: Dependency management and build tool

### Frontend
- **Thymeleaf**: Server-side template engine
- **HTML5**: Structure and content
- **CSS3**: Styling with gradients, animations, and responsive design
- **Modern UI**: Split-screen auth pages with gradient backgrounds

### Security
- **BCrypt**: Password hashing algorithm
- **CSRF Protection**: Cross-Site Request Forgery prevention
- **Session Management**: Secure session handling with logout

---

## 📦 Prerequisites

Before running the application, ensure you have:

1. **Java Development Kit (JDK) 17** or higher
   - Download from: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
   - Verify installation: `java -version`

2. **Spring Tool Suite (STS)** or any Java IDE
   - Recommended: [Spring Tool Suite](https://spring.io/tools)
   - Alternatives: IntelliJ IDEA, Eclipse, VS Code with Java extensions

3. **Maven** (Usually bundled with STS/IDE)
   - Verify installation: `mvn -version`

---

## 🚀 Installation & Setup

### 1. Clone or Download the Project

```bash
cd C:\Users\msant\OneDrive\Desktop\myproj
```

### 2. Import Project in STS/IDE

**Using Spring Tool Suite (STS):**
1. Open STS
2. File → Import → Maven → Existing Maven Projects
3. Browse to the project directory: `C:\Users\msant\OneDrive\Desktop\myproj`
4. Select the `pom.xml` file
5. Click Finish

### 3. Maven Dependencies

The project will automatically download dependencies. If not, right-click on the project:
- Maven → Update Project (Alt + F5)

### 4. Database Configuration

The application uses **H2 in-memory database** by default. No setup required!

**Configuration file:** `src/main/resources/application.properties`

```properties
# Server Configuration
server.port=8081

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:expensetracker
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
logging.level.org.hibernate.SQL=DEBUG

# H2 Console (for debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

**Note:** Data is stored in-memory and will be cleared on application restart.

---

## ▶️ Running the Application

### Method 1: Using STS/IDE

1. Open the project in STS
2. Navigate to: `src/main/java/com/expensetracker/ExpenseTrackerApplication.java`
3. Right-click → Run As → Spring Boot App
4. Wait for the application to start (look for "Started ExpenseTrackerApplication" in console)

### Method 2: Using Maven Command

```bash
cd C:\Users\msant\OneDrive\Desktop\myproj
mvn spring-boot:run
```

### Method 3: Using JAR file

```bash
# Build the project
mvn clean package

# Run the JAR
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

### Access the Application

Once started, open your browser and navigate to:

```
http://localhost:8081
```

**Default Port:** 8081 (configurable in `application.properties`)

---

## 📖 Usage Guide

### First Time Setup

#### 1. Register a New Account

1. Navigate to: **http://localhost:8081/register**
2. Fill in the registration form:
   - **Username**: Choose a unique username (required)
   - **Email**: Your email address (required)
   - **Password**: Choose a strong password (required)
   - **Full Name**: Your full name (optional)
   - **Phone**: Your phone number (optional)
3. Click **"Create Account"**

#### 2. Login

1. After registration, you'll be redirected to the login page
2. Enter your username and password
3. Click **"Sign In"**
4. You'll be redirected to the Dashboard

### Using the Application

#### 📊 Dashboard

- **Overview**: See your monthly income, expenses, and balance
- **Category Breakdown**: View spending by category with budgets
- **Recent Expenses**: Quick view of your latest 10 transactions
- **Budget Progress**: Monitor budget utilization with progress bars

#### 💰 Managing Expenses

1. Click **"Expenses"** in the navigation menu
2. **Add New Expense**:
   - Enter amount (e.g., 500)
   - Select category from dropdown (Food, Transport, etc.)
   - Choose date (defaults to today)
   - Add description (optional)
   - Click **"Add Expense"**
3. **View Expenses**: All your expenses are listed in a table
4. **Delete Expense**: Click the delete button (🗑️) next to any expense
5. **Filter by Category**: Click category links to filter expenses

#### 📈 Managing Income

1. Click **"Income"** in the navigation menu
2. **Add New Income**:
   - Enter amount (e.g., 50000)
   - Enter source (e.g., "Salary", "Freelance", "Investment")
   - Choose date (defaults to today)
   - Click **"Add Income"**
3. **View Incomes**: All your income records are listed
4. **Delete Income**: Click the delete button next to any income

#### 🎯 Setting Budgets

1. Click **"Budgets"** in the navigation menu
2. **Create Budget**:
   - Select category from dropdown
   - Enter monthly limit (e.g., 10000)
   - Click **"Set Budget"**
3. **View Budgets**: See all category budgets with:
   - Monthly limit
   - Amount spent this month
   - Remaining amount
   - Progress bar showing percentage used
4. **Update Budget**: Modify the monthly limit for any category
5. **Delete Budget**: Remove a budget if no longer needed

**Note:** Each user can set only ONE budget per category.

#### 📊 Viewing Reports

1. Click **"Reports"** in the navigation menu
2. View comprehensive financial analysis:
   - **Monthly Summary**: Income vs. Expenses with balance
   - **Category-wise Spending**: Detailed breakdown by category
   - **Budget Performance**: Track all budgets and their utilization
   - **Recent Transactions**: Latest expenses with dates

#### 👤 User Profile

1. Click **"👤 Profile"** in the navigation menu
2. **View Information**:
   - Profile avatar with your initials
   - Username and email
   - Account creation date
   - **Statistics Cards**:
     - Total Expenses count
     - Total Income records count
     - Active Budgets count
   - **Monthly Financial Summary**:
     - Current month's expenses (red card)
     - Current month's income (green card)
     - Current month's balance (purple/orange card)
3. **Edit Profile**:
   - Update email address
   - Update full name
   - Update phone number
   - Click **"Update Profile"**
4. **Logout**: Click the **"Logout"** button in the navbar

---

## 📁 Project Structure

```
myproj/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── expensetracker/
│   │   │           ├── ExpenseTrackerApplication.java       # Main Spring Boot application
│   │   │           ├── config/
│   │   │           │   └── SecurityConfig.java              # Spring Security configuration
│   │   │           ├── controller/
│   │   │           │   ├── DashboardController.java         # Dashboard with user context
│   │   │           │   ├── ExpenseController.java           # Expense CRUD operations
│   │   │           │   ├── IncomeController.java            # Income CRUD operations
│   │   │           │   ├── BudgetController.java            # Budget management
│   │   │           │   ├── ReportController.java            # Financial reports
│   │   │           │   ├── LoginController.java             # Login page handler
│   │   │           │   ├── RegistrationController.java      # User registration
│   │   │           │   └── ProfileController.java           # User profile & stats
│   │   │           ├── model/
│   │   │           │   ├── User.java                        # User entity with relationships
│   │   │           │   ├── Expense.java                     # Expense entity (user-linked)
│   │   │           │   ├── Income.java                      # Income entity (user-linked)
│   │   │           │   ├── Budget.java                      # Budget entity (user-linked)
│   │   │           │   └── Category.java                    # Category enum (8 categories)
│   │   │           ├── repository/
│   │   │           │   ├── UserRepository.java              # User JPA repository
│   │   │           │   ├── ExpenseRepository.java           # Expense queries with user filter
│   │   │           │   ├── IncomeRepository.java            # Income queries with user filter
│   │   │           │   └── BudgetRepository.java            # Budget queries with user filter
│   │   │           └── service/
│   │   │               ├── UserService.java                 # User management & auth
│   │   │               ├── ExpenseService.java              # Expense business logic
│   │   │               ├── IncomeService.java               # Income business logic
│   │   │               ├── BudgetService.java               # Budget business logic
│   │   │               └── DashboardService.java            # Dashboard calculations
│   │   └── resources/
│   │       ├── application.properties                       # App config (port, database)
│   │       ├── static/
│   │       │   └── css/
│   │       │       ├── style.css                            # Main application styles
│   │       │       └── auth.css                             # Login/register page styles
│   │       └── templates/                                   # Thymeleaf HTML templates
│   │           ├── dashboard.html                           # Dashboard with stats
│   │           ├── expenses.html                            # Expense management
│   │           ├── incomes.html                             # Income management
│   │           ├── budgets.html                             # Budget management
│   │           ├── reports.html                             # Financial reports
│   │           ├── login.html                               # Modern login page
│   │           ├── register.html                            # Modern registration page
│   │           └── profile.html                             # User profile with stats
│   └── test/
│       └── java/                                            # Test files
├── pom.xml                                                  # Maven dependencies & config
└── README.md                                                # This documentation file
```

---

## 🗄️ Database Schema

### Tables

#### 1. **users** - User Account Information
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| username | VARCHAR(255) | NOT NULL, UNIQUE |
| email | VARCHAR(255) | NOT NULL, UNIQUE |
| password | VARCHAR(255) | NOT NULL (BCrypt encrypted) |
| full_name | VARCHAR(255) | NULLABLE |
| phone | VARCHAR(255) | NULLABLE |
| created_at | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP |

#### 2. **expenses** - Expense Records
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| amount | DOUBLE | NOT NULL |
| category | VARCHAR(255) | NOT NULL (ENUM) |
| date | DATE | NOT NULL |
| description | VARCHAR(500) | NULLABLE |
| user_id | BIGINT | NOT NULL, FOREIGN KEY → users(id) |

#### 3. **incomes** - Income Records
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| amount | DOUBLE | NOT NULL |
| source | VARCHAR(255) | NOT NULL |
| date | DATE | NOT NULL |
| user_id | BIGINT | NOT NULL, FOREIGN KEY → users(id) |

#### 4. **budgets** - Budget Limits
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| category | VARCHAR(255) | NOT NULL (ENUM) |
| monthly_limit | DOUBLE | NOT NULL |
| user_id | BIGINT | NOT NULL, FOREIGN KEY → users(id) |
| | | UNIQUE CONSTRAINT(user_id, category) |

### Relationships

- **User → Expenses**: One-to-Many (One user has many expenses)
- **User → Incomes**: One-to-Many (One user has many incomes)
- **User → Budgets**: One-to-Many (One user has many budgets)
- **Data Isolation**: Each user can only access their own data

### Category Enum Values

```java
FOOD, TRANSPORT, ENTERTAINMENT, UTILITIES, SHOPPING, HEALTHCARE, EDUCATION, OTHER
```

---

## 🔒 Security Features

### Authentication & Authorization
- **BCrypt Password Encoding**: Passwords are hashed with BCrypt (strength 10) before storage
- **Spring Security Framework**: Complete authentication and authorization
- **Session Management**: Secure HTTP sessions with automatic timeout
- **User Isolation**: Users can only access and modify their own data
- **Login Required**: All pages except login/register require authentication

### Data Protection
- **CSRF Protection**: Cross-Site Request Forgery tokens on all forms
- **SQL Injection Prevention**: Parameterized queries via Spring Data JPA
- **XSS Prevention**: Thymeleaf auto-escapes user input
- **Password Storage**: Never stored in plain text, always BCrypt hashed

### Secure Logout
- **Session Invalidation**: Completely destroys session on logout
- **Cookie Deletion**: Removes JSESSIONID cookie
- **GET/POST Support**: Logout works via both methods for flexibility

---

## 🌐 API Endpoints

### Authentication Endpoints

| Method | Endpoint | Description | Access | Response |
|--------|----------|-------------|--------|----------|
| GET | `/login` | Display login page | Public | HTML |
| POST | `/login` | Process login credentials | Public | Redirect to dashboard |
| GET | `/logout` | Logout and end session | Authenticated | Redirect to login |
| GET | `/register` | Display registration form | Public | HTML |
| POST | `/register` | Create new user account | Public | Redirect to login |

### Application Endpoints

| Method | Endpoint | Description | Access | Response |
|--------|----------|-------------|--------|----------|
| GET | `/` | Dashboard overview | Authenticated | HTML with user stats |
| GET | `/expenses` | List user's expenses | Authenticated | HTML |
| POST | `/expenses/add` | Add new expense | Authenticated | Redirect |
| GET | `/expenses/delete/{id}` | Delete expense by ID | Authenticated | Redirect |
| GET | `/expenses/category/{category}` | Filter by category | Authenticated | HTML |
| GET | `/incomes` | List user's incomes | Authenticated | HTML |
| POST | `/incomes/add` | Add new income | Authenticated | Redirect |
| GET | `/incomes/delete/{id}` | Delete income by ID | Authenticated | Redirect |
| GET | `/budgets` | List user's budgets | Authenticated | HTML |
| POST | `/budgets/add` | Create new budget | Authenticated | Redirect |
| POST | `/budgets/update/{id}` | Update budget limit | Authenticated | Redirect |
| GET | `/budgets/delete/{id}` | Delete budget by ID | Authenticated | Redirect |
| GET | `/reports` | View financial reports | Authenticated | HTML |
| GET | `/profile` | View user profile | Authenticated | HTML with stats |
| POST | `/profile/update` | Update profile info | Authenticated | Redirect |

### Development Endpoints

| Method | Endpoint | Description | Access | Response |
|--------|----------|-------------|--------|----------|
| GET | `/h2-console` | H2 Database Console | Public (Dev) | Web Interface |

**H2 Console Access:**
- JDBC URL: `jdbc:h2:mem:expensetracker`
- Username: `sa`
- Password: (empty)

---

## 🔧 Troubleshooting

### Common Issues & Solutions

#### 1. Application Won't Start

**Problem**: Port 8081 already in use

**Error Message**: 
```
Web server failed to start. Port 8081 was already in use.
```

**Solution**:
```properties
# Change port in src/main/resources/application.properties
server.port=8082
```

---

#### 2. Login Fails After Registration

**Problem**: User not found in database

**Error Message**: 
```
User not found: username
```

**Solution**:
1. Remember: H2 is in-memory, data clears on restart
2. Re-register after every application restart
3. Go to `/logout`, then `/register` to create fresh account

---

#### 3. "Cannot invoke getExpenses() because user is null"

**Problem**: Logged in but no User record exists

**Solution**:
1. Visit: http://localhost:8081/logout
2. Register new account: http://localhost:8081/register
3. Login with new credentials
4. The profile page now requires proper user registration

---

#### 4. Logout Not Working (404 Error)

**Problem**: Logout endpoint returns 404

**Solution**:
- Logout button on profile page should work (uses GET method)
- Direct URL: http://localhost:8081/logout
- If still failing, restart application (SecurityConfig was updated)

---

#### 5. Duplicate Budget Error

**Problem**: Cannot create second budget for same category

**Error Message**: 
```
Unique constraint violation on (user_id, category)
```

**Solution**:
- This is by design - one budget per category per user
- Update existing budget instead of creating new one
- Delete old budget first if you want to recreate

---

#### 6. Maven Dependencies Not Downloading

**Problem**: Build fails, dependencies missing

**Solution**:
```bash
# Method 1: Force Maven update
mvn clean install -U

# Method 2: In STS/Eclipse
Right-click project → Maven → Update Project → Check "Force Update"

# Method 3: Clear Maven cache
mvn dependency:purge-local-repository
mvn clean install
```

---

#### 7. H2 Console Not Accessible

**Problem**: Cannot access /h2-console

**Solution**:
1. Ensure application is running
2. Check `application.properties`:
   ```properties
   spring.h2.console.enabled=true
   ```
3. Visit: http://localhost:8081/h2-console
4. Use credentials: JDBC URL `jdbc:h2:mem:expensetracker`, Username `sa`, Password (empty)

---

#### 8. "User account not found" on Profile Page

**Problem**: Profile page redirects to register with error

**Solution**:
- This means you're authenticated by Spring Security but User record doesn't exist
- This happens when database restarts but session remains
- Fix: Logout → Register → Login

---

#### 9. Data Lost After Restart

**Problem**: All expenses/incomes disappeared

**Solution**:
- This is expected behavior with H2 in-memory database
- Data is not persisted between restarts
- To persist data, switch to MySQL/PostgreSQL:
  ```properties
  spring.datasource.url=jdbc:mysql://localhost:3306/expensetracker
  spring.datasource.username=root
  spring.datasource.password=yourpassword
  ```

---

#### 10. CSRF Token Error (403 Forbidden)

**Problem**: Form submission fails with 403

**Solution**:
- Ensure all forms use Thymeleaf `th:action`
- Check SecurityConfig has proper CSRF configuration
- Forms automatically include CSRF token with Thymeleaf

---

## 🚀 Future Enhancements

### Planned Features

#### 1. **Persistent Database Integration**
- Switch from H2 to MySQL/PostgreSQL for production
- Data persistence across application restarts
- Database migrations with Flyway or Liquibase

#### 2. **Advanced Reporting & Analytics**
- Interactive charts (Pie, Bar, Line graphs)
- Year-over-year comparison
- Monthly trends analysis
- Category spending patterns
- Export reports to PDF/Excel

#### 3. **Recurring Transactions**
- Set up recurring expenses (rent, subscriptions)
- Set up recurring income (salary, pension)
- Automatic transaction creation on schedule
- Edit/cancel recurring transactions

#### 4. **Multi-Currency Support**
- Support for multiple currencies (USD, EUR, GBP, INR, etc.)
- Real-time currency conversion
- Set default currency per user
- Historical exchange rates

#### 5. **Email Notifications**
- Budget alert emails (80%, 100% thresholds)
- Monthly summary reports via email
- Weekly spending recap
- Email verification on registration

#### 6. **Mobile-First Responsive Design**
- Enhanced mobile UI optimization
- Touch-friendly controls
- Progressive Web App (PWA) capabilities
- Mobile app using React Native

#### 7. **Custom Categories**
- User-defined expense categories
- Custom category icons and colors
- Unlimited categories per user
- Merge/split categories

#### 8. **Advanced Budget Features**
- Budget rollover (carry unused budget to next month)
- Savings goals with progress tracking
- Budget templates for quick setup
- Budget forecasting

#### 9. **Data Import/Export**
- CSV/Excel import for bulk transactions
- Export all data to CSV/Excel
- Backup and restore functionality
- Transaction templates

#### 10. **Social Features**
- Share budget templates with friends
- Family accounts with shared budgets
- Split expenses between users
- Expense comments and notes

#### 11. **Password Management**
- Forgot password functionality
- Email-based password reset
- Change password from profile
- Two-factor authentication (2FA)

#### 12. **Receipt Management**
- Upload receipt images
- OCR to extract expense details
- Receipt archive and search
- Attach receipts to transactions

#### 13. **Tax Planning**
- Tax deduction categories
- Generate tax reports
- Financial year summaries
- Export for tax filing

#### 14. **API for Third-party Integration**
- RESTful API for external access
- Mobile app integration
- Bank account sync
- Accounting software export

#### 15. **Dashboard Enhancements**
- Customizable dashboard widgets
- Drag-and-drop layout
- More visualization options
- Real-time updates

---

## 📄 License

This project is created for educational purposes and portfolio demonstration.

Feel free to:
- ✅ Use for learning
- ✅ Modify and extend
- ✅ Use in personal projects
- ✅ Share with others

---

## 👨‍💻 Project Information

**Project Name**: FinanceFlow Pro  
**Version**: 1.0.0  
**Framework**: Spring Boot 3.1.5  
**Java Version**: 17  
**Build Tool**: Maven  
**Database**: H2 (In-Memory) / MySQL (Production-ready)  
**Frontend**: Thymeleaf + HTML5 + CSS3  
**Security**: Spring Security with BCrypt  

### Key Technologies & Versions

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
        <version>3.1.5</version>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
        <version>3.1.5</version>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
        <version>3.1.5</version>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

---

## 🙏 Acknowledgments

Special thanks to:
- **Spring Framework Team** - For the amazing Spring Boot framework
- **Spring Security Team** - For robust security features
- **Thymeleaf Team** - For powerful template engine
- **H2 Database** - For lightweight in-memory database
- **Hibernate Team** - For excellent ORM implementation
- **Maven Team** - For dependency management

---

## 📞 Support & Contact

### Getting Help

1. **Check Documentation**: Review this README thoroughly
2. **Troubleshooting Section**: Common issues and solutions
3. **Console Logs**: Check application logs for detailed errors
4. **H2 Console**: Inspect database state during debugging

### Reporting Issues

When reporting issues, please include:
- Application version
- Java version (`java -version`)
- Error message from console
- Steps to reproduce
- Expected vs. actual behavior

---

## 🎯 Quick Start Cheat Sheet

```bash
# Clone/Navigate to Project
cd C:\Users\msant\OneDrive\Desktop\myproj

# Run Application
mvn spring-boot:run

# Open Browser
http://localhost:8081

# First Time Setup
1. Register → http://localhost:8081/register
2. Login → http://localhost:8081/login
3. Start Tracking!

# Key URLs
- Dashboard: http://localhost:8081/
- Expenses: http://localhost:8081/expenses
- Income: http://localhost:8081/incomes
- Budgets: http://localhost:8081/budgets
- Reports: http://localhost:8081/reports
- Profile: http://localhost:8081/profile
- Logout: http://localhost:8081/logout
- H2 Console: http://localhost:8081/h2-console
```

---

## 📊 Application Statistics

- **Lines of Code**: ~3,500+ lines (Java + HTML + CSS)
- **Controllers**: 8 controllers
- **Entities**: 4 JPA entities
- **Repositories**: 4 JPA repositories
- **Services**: 5 service classes
- **Templates**: 8 HTML pages
- **CSS Files**: 2 stylesheets
- **API Endpoints**: 20+ endpoints
- **Database Tables**: 4 tables with relationships

---

## 🌟 Key Features Highlights

### Security First ✅
- BCrypt password hashing
- Spring Security integration
- CSRF protection
- Session management
- User data isolation

### User Experience 🎨
- Modern gradient UI design
- Split-screen authentication pages
- Responsive navigation
- Color-coded financial cards
- Progress bars for budgets
- Real-time calculations

### Data Management 📊
- Category-based expense tracking
- Monthly budget limits
- Income source tracking
- Financial reports
- User profile with statistics
- Dashboard with summaries

### Developer Friendly 💻
- Clean MVC architecture
- RESTful endpoint design
- JPA repository pattern
- Service layer separation
- Reusable components
- Well-documented code

---

**Made with ❤️ using Spring Boot**

**FinanceFlow Pro - Empowering Your Financial Journey** 💎

---

*Last Updated: October 23, 2025*
