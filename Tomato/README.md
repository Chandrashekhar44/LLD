# Tomato – Low-Level Design in Java

A hands-on Low-Level Design (LLD) project based on a Food Ordering System, built using Java.

The focus of this project is on understanding class structure, object relationships, component interactions, and applying object-oriented design principles.

## Concepts Covered

- **Abstraction and Inheritance** – Defining common structures and specialised classes.
- **Encapsulation and Polymorphism** – Organising data and behaviour within classes.
- **Strategy Pattern** – Structuring different payment methods through a common interface.
- **Factory Pattern** – Separating the creation of different order types.
- **Separation of Concerns** – Organising components based on their responsibilities.

## UML Diagrams

UML class diagrams were created to understand the system structure and relationships before implementation.

![Tomato UML Class Diagram](tomato__uml.png)

## Project Structure

```text
Tomato/
├── factories/
├── managers/
├── models/
├── services/
├── strategies/
├── utils/
├── Main.java
├── TomatoOrchestrator.java
├── tomato__uml.png
├── run.bat
└── README.md
```

## Technologies

- Java
- Object-Oriented Programming
- UML Class Diagrams

## Run Locally

### Prerequisites

- JDK installed
- Windows (for the provided batch file)

Verify Java installation:

```bash
java -version
javac -version
```

### Clone the Repository

```bash
git clone https://github.com/Chandrashekhar44/LLD.git
cd LLD/Tomato
```

### Run the Application

```powershell
.\run.bat
```

No Maven or external dependencies required.