# 📦 Inventory Management System

A sleek, lightweight, and robust console-based **Inventory Management System** built using **Java**. This project was developed as part of a Java Internship to demonstrate Core Java capabilities, object-oriented design, array manipulation, and memory/capacity-efficient CLI design.

---

## 🚀 Features

The system offers a full-fledged Command Line Interface (CLI) supporting critical inventory operations:

| Feature | Description | Key Validations |
| :--- | :--- | :--- |
| **➕ Add New Product** | Register a new product item with ID, Name, Price, and Quantity. | Capacity limit checks (max 50 items), ID uniqueness validation. |
| **📋 Display All Products** | List all registered items inside the system with detailed view. | Detects empty inventory, displays summary and item details. |
| **🔍 Search Products** | Retrieve specific item details instantly by entering the Product ID. | Notifies if ID doesn't exist. |
| **✏️ Modify Product Stock** | Update the quantities of existing stock within the warehouse. | Validates item existence before modifying. |
| **❌ Delete Product Record** | Remove a product completely. Restructures the array dynamically to prevent gaps. | Real-time shifting of subsequent items. |
| **🚪 Clean Exit** | Safely exits the CLI loop with a user-friendly parting message. | Programmatic shutdown. |

---

## 🛠️ Tech Stack & Concepts Used

- **Language:** Java 8+
- **Paradigm:** Object-Oriented Programming (OOP)
  - **Encapsulation:** Private fields in `Item` with public-package getter/setter methods.
  - **Data Modeling:** Modular class design cleanly separating data, service, and presenter layers.
- **Data Structures:** Fixed-size Arrays with manual shift-based deletion algorithms to simulate custom collections.

---

## 📂 Project Structure

```bash
InventoryManagement/
├── Item.java       # Represents a single product entity (ID, name, price, quantity)
├── Inventory.java  # Business logic layer for operations (CRUD actions & array storage)
└── Main.java       # CLI presentation loop and user input scanner
```

---

## ⚙️ Components Explained

### 1. `Item.java`
The core model of the application. It encapsulates the data properties of a product item, including:
- `itemId` (Integer)
- `name` (String)
- `price` (Double)
- `quantity` (Integer)
- Provides full encapsulation via accessors and mutators.

### 2. `Inventory.java`
The engine of the system. Manages a fixed array storage of `Item[]` with a capacity of `50`. Includes logic for:
- Preventing duplicate `itemId` insertions.
- Handling out-of-bounds capacity errors gracefully.
- Shifting array elements on deletion to maintain a compact, contiguous memory layout:
  ```java
  for (int i = index; i < itemCount - 1; i++) {
      items[i] = items[i + 1];
  }
  items[itemCount - 1] = null;
  itemCount--;
  ```

### 3. `Main.java`
The interaction layer. Runs a standard interactive execution loop `while (true)` using a switch-case statement and reads user inputs via `java.util.Scanner`.

---

## 💻 How to Compile and Run

To run this application locally, ensure you have the **Java Development Kit (JDK)** installed on your machine.

### 1. Clone the project and navigate to the directory:
```bash
cd "Projects/InventoryManagement"
```

### 2. Compile the Java Source Files:
```bash
javac Item.java Inventory.java Main.java
```

### 3. Launch the Application:
Depending on how your package directory structure is configured, run from the root of the source directory:
```bash
# From the parent directory (src/):
java Projects.InventoryManagement.Main
```

---

## 👤 Developer Details

* **Developer:** **Prashant Jain**
* **Email:** [prashantjain.code@gmail.com](mailto:prashantjain.code@gmail.com)
* **Role:** Java Intern

---

> [!NOTE]
> This project is designed as an educational model to demonstrate fundamental Java data structures, clean CLI design, and modular application layering.
