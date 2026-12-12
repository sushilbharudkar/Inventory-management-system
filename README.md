# 📦 Inventory Management System

A console-based **Inventory Management System** built with **Java**, **JDBC**, and **MySQL**. It lets you add, view, update, and delete products stored in a MySQL database, using the **DAO (Data Access Object)** pattern for clean separation between the UI, data access, and model layers.

---

## ✨ Features

- ➕ **Add Product**: insert a new product with ID, name, price, and quantity
- 📋 **View Products**: list every product in the inventory
- ✏️ **Update Product**: change the price and quantity of an existing product
- 🗑️ **Delete Product**: remove a product by its ID
- 🛡️ Uses `PreparedStatement` for all queries (protects against SQL injection)
- ♻️ Uses try-with-resources so connections are always closed
- 🚫 Product names are `UNIQUE`, so duplicates are rejected by the database

---

## 🛠️ Tech Stack

| Component        | Technology                              |
|------------------|-----------------------------------------|
| Language         | Java 20                                 |
| Build Tool       | Apache Maven                            |
| Database         | MySQL                                   |
| DB Connectivity  | JDBC (`mysql-connector-j`)              |
| Testing          | JUnit 4.11                              |
| Design Pattern   | DAO (Data Access Object)                |

---

## 📁 Project Structure

```
inventory-ex/
├── pom.xml                         # Maven configuration & dependencies
├── inventory.sql                   # Database & table creation script
├── README.md
└── src/
    ├── main/java/com/inventory/
    │   ├── Main.java               # Entry point – menu-driven console UI
    │   ├── dao/
    │   │   └── ProductDAO.java     # CRUD operations on the products table
    │   ├── model/
    │   │   └── Product.java        # Product entity (id, name, price, quantity)
    │   └── util/
    │       └── JDBC_Connection.java# Creates the MySQL connection
    └── test/java/com/inventory/
        └── AppTest.java            # JUnit test (placeholder)
```

### Layer overview

| Layer   | Package              | Responsibility                                      |
|---------|----------------------|-----------------------------------------------------|
| UI      | `com.inventory`      | `Main` shows the menu and reads user input          |
| DAO     | `com.inventory.dao`  | `ProductDAO` runs SQL (insert/select/update/delete) |
| Model   | `com.inventory.model`| `Product` holds product data                        |
| Util    | `com.inventory.util` | `JDBC_Connection` provides database connections     |

---

## 🗄️ Database Schema

Database: `inventory_db`

```sql
CREATE DATABASE IF NOT EXISTS inventory_db;

USE inventory_db;

CREATE TABLE IF NOT EXISTS products (
    id INT PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL
);
```

| Column     | Type          | Constraints          |
|------------|---------------|----------------------|
| `id`       | INT           | PRIMARY KEY          |
| `name`     | VARCHAR(100)  | UNIQUE, NOT NULL     |
| `price`    | DOUBLE        | NOT NULL             |
| `quantity` | INT           | NOT NULL             |

---

## ✅ Prerequisites

- [JDK 20](https://www.oracle.com/java/technologies/downloads/) or higher
- [Apache Maven](https://maven.apache.org/download.cgi)
- [MySQL Server](https://dev.mysql.com/downloads/mysql/) running on `localhost:3306`

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/sushilbharudkar/inventory-ex.git
cd inventory-ex
```

### 2. Set up the database

Run the SQL script in MySQL:

```bash
mysql -u root -p < inventory.sql
```

### 3. Configure the database connection

Open `src/main/java/com/inventory/util/JDBC_Connection.java` and update the credentials to match your MySQL setup:

```java
String url = "jdbc:mysql://localhost:3306/inventory_db";
String username = "your_mysql_username";
String password = "your_mysql_password";
```

> ⚠️ **Never commit your real password to GitHub.** See the [Security Note](#-security-note) below.

### 4. Build the project

```bash
mvn clean compile
```

### 5. Run the application

**Option A: from your IDE (easiest):** open the project in IntelliJ IDEA, Eclipse, or VS Code and run `Main.java`.

**Option B: from the terminal with Maven:**

```bash
mvn compile org.codehaus.mojo:exec-maven-plugin:3.1.0:java -Dexec.mainClass="com.inventory.Main"
```

---

## 💻 Usage

When the app starts you will see this menu:

```
===== INVENTORY MANAGEMENT SYSTEM =====
1. Add Product
2. View Products
3. Update Product
4. Delete Product
5. Exit

Enter your choice:
```

### Example session

```
Enter your choice: 1
Enter Id: 101
Enter product name: Wireless Mouse
Enter price: 799.50
Enter quantity: 25
Product added successfully!

Enter your choice: 2

Products in Inventory:
ID: 101
Name: Wireless Mouse
Price: 799.5
Quantity: 25
----------------------
```

---

## 🧪 Running Tests

```bash
mvn test
```

---

## 🔒 Security Note

Database credentials are currently hard-coded in `JDBC_Connection.java`. Before pushing to GitHub:

1. **Remove your real password** from the file and replace it with a placeholder.
2. If a real password was ever committed, **change it** (it stays in Git history).
3. Recommended: load credentials from environment variables instead:

```java
String username = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");
```

4. Add a `.gitignore` so compiled files are not uploaded:

```
target/
*.class
.idea/
.vscode/
*.iml
```

---

## 🔮 Future Improvements

- Input validation (handle non-numeric input without crashing)
- Search products by name
- Low-stock alerts
- Real unit tests for `ProductDAO`
- Connection pooling (e.g., HikariCP)
- GUI (JavaFX / Swing) or REST API (Spring Boot)

---

## 📄 License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details.

---

## 👤 Author

GitHub: [@sushilbharudkar](https://github.com/susilbharudkar)
