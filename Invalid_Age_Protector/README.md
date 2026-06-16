# Invalid Age Protector

## Scenario

A voting system allows only people who are 18 years or older to vote.

If the age is less than 18, an exception should be thrown.

## Concepts Used

* Custom Exception
* Throw
* Try-Catch
* Exception Handling

## Program Flow

1. Check the user's age.
2. If age is below 18, throw InvalidAgeException.
3. Catch the exception in main().
4. Display the error message.

## Expected Output

Not eligible to vote
