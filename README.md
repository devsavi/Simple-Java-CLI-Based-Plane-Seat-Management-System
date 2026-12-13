# Plane Seat Management System

A Java command-line application for booking and cancelling plane seats, viewing the seating plan, searching tickets, and displaying ticket sales.

## Requirements

- JDK 8 or newer

## Compile and run

Run these commands from the project root.

### Windows PowerShell

```powershell
New-Item -ItemType Directory -Force target\classes
javac -d target\classes src\main\java\Person.java src\main\java\Ticket.java src\main\java\PlaneManagement.java
java -cp target\classes PlaneManagement
```

### macOS or Linux

```sh
mkdir -p target/classes
javac -d target/classes src/main/java/Person.java src/main/java/Ticket.java src/main/java/PlaneManagement.java
java -cp target/classes PlaneManagement
```

## Menu options

- Buy or cancel a seat
- Find the first available seat
- View the seating plan
- Print ticket information and total sales
- Search for a ticket by seat

## Screenshots

Booking a seat and viewing the seating plan:

![Booking a seat and viewing the seat plan](image1.png)

Searching for a seat:

![Searching for a seat](image2.png)
