
# 💊 Medicine Inventory Management System

<p align="center">
  <strong>A Java Swing Desktop Application</strong>
  <br>
  <em>Smarter medicine inventory, stock monitoring & supplier management.</em>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Java%20Swing-DB7093?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Architecture-MVC-C084A5?style=for-the-badge" />
</p>

---

## 🌸 About the Project

The **Medicine Inventory Management System** is a desktop application developed using Java Swing. It is designed to simplify pharmaceutical inventory management, monitor medicine stock, organize suppliers, and identify medicines approaching their expiration dates.

The application features a user-friendly graphical interface with a soft pink design, providing an organized environment for managing essential pharmacy operations.

## ✨ Main Features

- 💊 **Medicine Inventory:** View and manage medicine records.
- ➕ **Add New Medicines:** Register medicines with their details.
- 🏥 **Supplier Management:** Add, remove, and organize suppliers.
- 📦 **Stock Monitoring:** Track available medicine quantities.
- ⏳ **Expiration Monitoring:** Identify expired medicines and medicines approaching their expiration dates.
- 📊 **Reports & Statistics:** View expired medicines, low-stock products, and inventory statistics.
- 🔍 **Search Functionality:** Find medicines in the inventory.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Graphical User Interface |
| MVC Architecture | Application organization |
| Eclipse IDE | Development environment |

## 📂 Project Structure

The application follows the **Model-View-Controller (MVC)** architectural pattern.

```text
Medicine-Inventory-Management-System/
│
├── README.md
│
├── screenshots/
│   ├── inventory.png
│   ├── add-medicine.png
│   ├── reports.png
│   └── suppliers.png
│
└── src/
    ├── Main.java
    │
    ├── controller/
    │   └── MainController.java
    │
    ├── model/
    │   ├── Barna.java
    │   └── BarnaManager.java
    │
    └── view/
        ├── MainFrame.java
        ├── InventariPanel.java
        ├── FurnizuesitPanel.java
        ├── RaportePanel.java
        └── ShtoBarnaPanel.java
```

### 🧩 MVC Architecture

- **Model:** Manages medicine data and inventory operations.
- **View:** Contains the graphical interface and application panels.
- **Controller:** Coordinates application logic and user interactions.

---

## 🖥️ Application Screenshots

### 💊 Medicine Inventory

View medicine records, available quantities, prices, suppliers, expiration dates, and stock status.

<p align="center">
  <img src="screenshots/inventory.png" width="100%" alt="Medicine Inventory"/>
</p>

### 🌸 Add New Medicine

Register new medicines by entering their name, category, expiration date, supplier, quantity, price, and description.

<p align="center">
  <img src="screenshots/add-medicine.png" width="100%" alt="Add New Medicine"/>
</p>

### 📊 Reports & Statistics

Monitor expired medicines, products approaching expiration, low-stock products, and inventory statistics.

<p align="center">
  <img src="screenshots/reports.png" width="100%" alt="Reports and Statistics"/>
</p>

### 🏥 Supplier Management

Manage pharmacy suppliers and view the number of medicines associated with each supplier.

<p align="center">
  <img src="screenshots/suppliers.png" width="100%" alt="Supplier Management"/>
</p>

---

## ▶️ How to Run

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project as an existing Java project.
4. Locate `Main.java` inside the `src` folder.
5. Run `Main.java` as a Java Application.

## 🎓 Project Information

| Detail | Description |
|---|---|
| Project Name | Medicine Inventory Management System |
| Programming Language | Java |
| GUI Framework | Java Swing |
| Architecture | MVC |
| Development Environment | Eclipse IDE |
| Project Type | Desktop Application |

---

<p align="center">
  <strong>Medicine Inventory Management System</strong>
  <br>
  <em>Developed as a university software development project.</em>
  <br><br>
  💗
</p>
