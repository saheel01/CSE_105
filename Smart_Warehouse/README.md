# Smart Warehouse

## Scenario

A warehouse stores different storage units.

Every storage unit has:

* ID
* Capacity

Some storage units are refrigerated and must maintain a temperature.

## Concepts Used

* Abstract Class
* Interface
* Inheritance
* Method Implementation

## Classes Used

### StorageUnit

Abstract class that stores common information:

* id
* capacity

### Refrigerated

Interface containing:

* adjustTemp()

### ColdBox

Extends StorageUnit and implements Refrigerated.

## Program Flow

1. Create a ColdBox object.
2. Set its temperature.
3. Display the updated temperature.

## Expected Output

Temperature set to 4°C
