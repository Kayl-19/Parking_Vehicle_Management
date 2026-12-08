# Parking Vehicle Management System

A Java desktop application for managing parked vehicles, built as a NetBeans project for IT20 (Data Structures and Algorithms) and IT24 (GUI programming).

## IT20: data structure

- `CustomDoublyLinkedList` is a doubly linked list written from scratch, without `java.util` collections.
- Records are found with a manual linear search by plate number, spot ID, owner name or vehicle type.
- `Vehicle` is an abstract class with `Car`, `Motorcycle` and `CustomVehicle` subclasses.

## Project layout

- `parkingApp/src/parkingapp/ParkingData.java`: vehicle classes, the linked list, fees, the slot limit and CSV storage
- `parkingApp/src/parkingapp/UserAccounts.java`: login accounts with salted SHA-256 password hashes
- `parkingApp/src/parkingapp/LoginFrame.java` and `.form`: the login window (editable in NetBeans Design view)

## Checking the linked list

The linked list can be tested without the GUI:

```
javac -d out parkingApp/src/parkingapp/ParkingData.java parkingApp/test/parkingapp/LinkedListCheck.java
java -cp out parkingapp.LinkedListCheck
```

Storage, the slot limit and the spot search have their own check:

```
javac -d out parkingApp/src/parkingapp/ParkingData.java parkingApp/test/parkingapp/StorageCheck.java
java -cp out parkingapp.StorageCheck
```

## IT24: GUI

`ParkingApp` is a Swing `JFrame` with a NetBeans form (`ParkingApp.form`), so its layout can be edited in the Design view.

- Park a vehicle with plate number, owner, spot ID, type and notes.
- Record an exit by selecting a row in the table or typing a plate number. The fee is calculated and shown on an exit receipt, and the vehicle leaves the parked list.
- View the exit history and total fees collected with the Exit History & Revenue button.
- Search by plate number (or spot, owner or type), and use Show All to restore the full table.
- Each parked vehicle shows its entry time in the table. Registering a plate that is already parked is rejected.
- Add new vehicle types at runtime from the type combo box or the Manage/Add button.
- Required fields and invalid choices show validation dialogs, and the status label reports the last action.

- The lot holds 10 vehicles. Registering when it is full is refused, and the window title shows the slots used, for example `Slots used: 3/10`.
- A spot that is already taken cannot be given to another vehicle.
- Data is saved to `parking_data.csv` (in the folder the program is started from) after every register and exit, and loaded again on the next start. Delete that file to go back to the sample vehicles.

## Login

The program starts at a login window. The first time it runs it creates `users.csv` with one account:

| Username | Password |
| --- | --- |
| `admin` | `admin123` |

- Passwords are stored as salted SHA-256 hashes, never as plain text.
- After 3 wrong passwords the form is locked for 30 seconds.
- The Show password box reveals what you typed. The username is not case sensitive, the password is.
- To add another account, call `UserAccounts.addUser(name, password)` (an account screen can be added later). Delete `users.csv` to reset to the default admin.
- The accounts have their own check:

```
javac -d out parkingApp/src/parkingapp/UserAccounts.java parkingApp/test/parkingapp/AuthCheck.java
java -cp out parkingapp.AuthCheck
```

## Running

Open the `parkingApp` folder as a project in NetBeans and run it. The main class is `parkingapp.ParkingApp`, which opens the login window first.

## Parking fees

Fees are charged per hour, and every started hour is billed with a minimum of one hour.

| Vehicle type | Rate per hour |
| --- | --- |
| Car | PHP 50 |
| Motorcycle | PHP 30 |
| Other types (Truck and custom types) | PHP 70 |

For example, a car parked for 2 hours 10 minutes is billed 3 hours, which is PHP 150. The rates are defined in `ParkingFee` in `ParkingData.java`.
