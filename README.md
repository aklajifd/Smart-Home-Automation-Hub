# Smart Home Automation Hub

A centralized, high-fidelity Java application designed to coordinate disparate IoT hardware through a unified, responsive dashboard. This project emphasizes robust software architecture, utilizing the **Model-View-Controller (MVC)** pattern and several industry-standard **Design Patterns** to ensure scalability and real-time state synchronization.

## 🚀 Key Features
* **Glassmorphism UI**: A modern, translucent interface built with **JavaFX and CSS**, featuring dynamic icon glowing and smooth transitions.
* **Real-Time Device Monitoring**: Instant updates for Lights, Thermostats, Door Locks, and Security Cameras using a push-notification architecture.
* **System Modes (Facade)**: One-click "Mission" presets like *Away*, *Welcome Home*, and *Good Night* that orchestrate multiple device states simultaneously.
* **Dynamic Inventory Management**: A side-panel interface to add or remove devices, with automatic UI state handling for detached hardware.

## 🏗 Architecture & Design Patterns
This project serves as a demonstration of clean code principles and architectural rigor:

* **Model-View-Controller (MVC)**: Decouples hardware logic from the user interface, allowing for independent testing and modularity.
* **Singleton (SmartHomeHub)**: Ensures a single, globally accessible "source of truth" for the entire home state, preventing data collision.
* **Observer (Real-Time Sync)**: Implements a one-to-many dependency where the Hub (Subject) notifies the Dashboard and Devices (Observers) of any state changes without expensive polling.
* **Facade (Simplification)**: Encapsulates complex subsystem interactions into a simple interface for the controller to execute system-wide modes.

## 🛠 Technical Challenges & Solutions
* **State Synchronization**: Resolved logic discrepancies between the UI header and hardware models to ensure the "Security Armed" status perfectly mirrors the "Door Lock" states upon system initialization.
* **Persistence Logic**: Engineered a recording timer for the Security Camera that maintains accurate elapsed time across UI lifecycle events (opening/closing modals).
* **Thread Safety**: Utilized `Platform.runLater` to safely synchronize asynchronous model updates with the JavaFX Application Thread, preventing UI stalling during preset changes.

## 💻 Tech Stack
* **Language**: Java
* **UI Framework**: JavaFX with custom CSS
* **Design & UML**: Visual Paradigm
* **Version Control**: Git
