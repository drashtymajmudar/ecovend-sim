# EcoVend-Sim (`ecoRe`)

A Java desktop simulation of an automated Recycling Center Machine (**RCM**) and Recycling Monitoring System (**RMOS**). EcoVend-Sim models user recycling transactions, automated payout processing, bin capacity management, and centralized administrative monitoring backed by a relational database.

![Language](https://shields.io)
![Architecture](https://shields.io)
![Database](https://shields.io)

---

## Table of Contents
- [Overview](#overview)
- [Screenshots](#screenshots)
- [Key Features](#key-features)
- [Software Architecture & Design Patterns](#software-architecture--design-patterns)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Installation & Running](#installation--running)
- [Author](#author)
- [License](#license)

---

## Overview

**EcoVend-Sim** provides an end-to-end simulation of a smart recycling ecosystem consisting of two primary subsystems launched via `ApplicationDriver`:
1. **RCM (Recycling Center Machine):** The customer-facing kiosk interface where users deposit recyclable materials, view real-time weight and payout calculations, and receive cash or coupon rewards.
2. **RMOS (Recycling Monitoring System):** The administrative dashboard used by operators to register new machines, monitor bin levels and machine statuses, and analyze recycling weight statistics.

---

## Screenshots

| Screen / View | Preview |
| :--- | :---: |
| **Login** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185008.png) |
| **Recycling Monitoring System** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185126.png) |
| **Add a Recycling Centre Machine** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185251.png) |
| **Recycling transaction** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185356.png) |
| **Configure an RCM** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185529.png) |
| **View Statistics** | ![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185645.png) |

---

## Demonstration Video

[![EcoVend-Sim Demo](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185008.png)](https://youtu.be/G2m8e4UyNNs?si=Ed3wRZbN6E8zZAk0)

## Key Features

### Recycling Center Machine (`RCM`)
- **Material & Weight Processing:** Evaluates deposited items against `RecyclableMaterialsDatabase` and calculates monetary value based on `MaterialWeight`.
- **Flexible Payout Options:** Supports both **Cash** (`CashPayment`) and **Coupon** (`CouponPayment`) disbursements.
- **Itemized Billing & Logs:** Generates detailed transaction receipts (`Bill`, `BillDetail`) and maintains historical transaction records (`BillLog`).
- **Bin Management:** Tracks internal storage capacity (`MachineBin`) and supports operator bin-emptying workflows.

### Recycling Monitoring System (`RMOS`)
- **Operator Authentication:** Secure login validation backed by database credentials (`DatabaseLoginValidator`) and session management.
- **Machine Provisioning & Selection:** Add new RCM units (`AddMachine`) and switch between active machines (`SelectMachine`).
- **Real-Time Machine Monitoring:** Track operational status, capacity alerts, and machine health (`MonitorMachine`).
- **Analytics & Reporting:** Inspect recycling volume and weight metrics through both graphical charts (`ViewStatistics` via JFreeChart) and tabular views (`ViewStatisticsTable`).

---

## Software Architecture & Design Patterns

The codebase is organized cleanly using the **Model-View-Presenter (MVP)** architectural pattern alongside several classic object-oriented design patterns:

- **Model-View-Presenter (MVP):** Separates UI logic (`*View`) from business and state logic (`*Presenter`) across both `RCM` and `RMOS` modules.
- **Builder Pattern:** `BillBuilder` and `StandardBillBuilder` construct complex, itemized transaction receipts step-by-step.
- **Template Method Pattern:** `PaymentProcessTemplate` defines the standard skeleton for payment execution while delegating payout specifics to `CashPayment` and `CouponPayment`.
- **Command Pattern:** `EmptyBinCommand` encapsulates bin-reset actions as standalone command objects.
- **Memento Pattern:** `SessionOriginator`, `SessionCaretaker`, `SessionMemento`, and `BillLogMemento` preserve and restore session and billing states.
- **Factory Pattern:** `RMOSGuiFactory` centralizes the instantiation of administrative views.
- **State Pattern:** `RCMState` manages operational state transitions for recycling machines.

---

## Project Structure

```text
ecovend-sim/
├── assets/
│   └── screenshots/                # UI screenshots for documentation
├── database/
│   └── ecovend-sim_db.sql          # Database schema and initial seed data
├── src/
│   ├── ecoRe/
│   │   └── ApplicationDriver.java  # Main application entry point
│   ├── RCM/                        # Recycling Center Machine module
│   │   ├── Billing/                # Receipt builders, bill models, and logs
│   │   ├── EmptyBin/               # Machine bin state and empty-bin commands
│   │   ├── RCM.java                # Core machine domain model
│   │   ├── RCMPresenter.java       # RCM presentation logic
│   │   ├── RCMView.java            # RCM graphical user interface
│   │   └── ...                     # Payments, weights, materials, and states
│   └── RMOS/                       # Recycling Monitoring System module
│       ├── AddMachine/             # New machine registration MVP
│       ├── Home/                   # Admin dashboard home MVP
│       ├── Login/                  # Authentication and validation MVP
│       ├── MonitorMachine/         # Live machine status monitoring MVP
│       ├── SelectMachine/          # Machine selection MVP
│       ├── ViewStatistics/         # Graphical/chart statistics MVP
│       ├── ViewStatisticsTable/    # Tabular statistics MVP
│       ├── DatabaseConfig.java     # Database connection settings
│       └── RMOSGuiFactory.java     # GUI component factory
└── README.md
```

---

## Prerequisites

- **Java Development Kit (JDK):** JDK 8 or higher
- **SQL Database:** MySQL / MariaDB + MySQL Connector/J (JDBC Driver)
- **Libraries:** JFreeChart (for statistical visualization in `ViewStatistics`)
- **IDE (Optional):** Eclipse IDE (project includes `.project` and `.classpath` metadata) or IntelliJ IDEA

---

## Database Setup

1. Start your local MySQL server.
2. Import the provided SQL script to create the required tables and initial records:
   ```bash
   mysql -u <your-username> -p < database/ecovend-sim_db.sql
   ```
3. Configure your local database credentials inside `src/RMOS/DatabaseConfig.java`. *(Tip: Avoid committing real database passwords to version control.)*

---

## Installation & Running

### Option 1: Using Eclipse IDE
1. Open Eclipse and select **File > Import > General > Existing Projects into Workspace**.
2. Browse to the `ecovend-sim` root directory and click **Finish**.
3. Ensure the **MySQL JDBC driver** and **JFreeChart** JARs are linked in **Project Properties > Java Build Path**.
4. Locate `src/ecoRe/ApplicationDriver.java`, right-click, and select **Run As > Java Application**.

### Option 2: Using the Command Line
1. Clone the repository and navigate into the project folder:
   ```bash
   git clone https://github.com
   cd ecovend-sim
   ```
2. Compile the source files (include your JDBC and JFreeChart JARs in the classpath):
   ```bash
   javac -d bin -cp "lib/*" src/ecoRe/*.java src/RCM/*.java src/RCM/Billing/*.java src/RCM/EmptyBin/*.java src/RMOS/*.java src/RMOS/*/*.java
   ```
3. Run the application:
   ```bash
   java -cp "bin:lib/*" ecoRe.ApplicationDriver
   ```
   *(On Windows, replace `:` with `;` in the classpath.)*

---

## Author

**Drashty Majmudar**  
- GitHub: [@drashtymajmudar](https://github.com)

---

## License

This project is open-source and available for educational and portfolio purposes.
