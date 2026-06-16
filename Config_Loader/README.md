# Config Loader

## Concepts Used

* File Handling
* Exception Handling
* File Creation

## Scenario

The application requires a config.txt file.

If the file does not exist, create it automatically with default values.

## Program Flow

1. Try to open config.txt.
2. If file is missing, catch FileNotFoundException.
3. Create a new default config file.

## Expected Output

Default file created
