# Account Management (Java Console App)

Simple console-based account management application implemented in Java. It supports creating accounts, deposits, withdrawals, viewing transaction history, and listing accounts. This repository includes the following core classes:

- Account.java — represents a user account (username, account number, balance, password, transaction history).
- AccountNumberGenerator.java — generates unique 6-digit account numbers (0–999999). It's synchronized to avoid duplicates in a single JVM.
- Transaction.java — records deposit/withdraw transactions with date.
- Main.java — console UI and main program loop.

## Prerequisites

- Java Development Kit (JDK) 8 or newer installed and on PATH.

## Build

- From the project root (where the .java files are located), compile:
  ```
  javac Account_Management/*.java
  ```

## Run

- Run the main class:
  ```
  java Account_Management.Main
  ```
- The program runs a console menu to create accounts and perform operations.

## Usage notes

- When creating an account you provide a username, initial balance, and password.
- Deposits do not require a password; withdrawals and viewing sensitive info require the account password.
- Account numbers are generated as integers in range 0–999999. They may print without leading zeros (e.g., 42).
- Transaction history records type, amount, and date (LocalDate).

## Project structure (files of interest)

- `l:\elevate lab internship\Account_Management\Account.java`
- `l:\elevate lab internship\Account_Management\AccountNumberGenerator.java`
- `l:\elevate lab internship\Account_Management\Transaction.java`
- `l:\elevate lab internship\Account_Management\Main.java`

## Limitations and recommendations

- Passwords are stored in plain text in memory. Replace with hashed passwords (e.g., BCrypt) for any real use.
- No persistence: accounts exist only in memory. Add a database or simple file serialization for persistence.
- Account list is not thread-safe. For concurrent access, use a thread-safe collection or add synchronization.
- Account numbers are unique only during a single JVM run (based on in-memory HashSet). To guarantee uniqueness across restarts, persist used numbers or use a database sequence.
- Input parsing in Main assumes well-formed numbers; consider more robust validation and error handling.
- Consider using LocalDateTime in Transaction for timestamps if time-of-day is needed.

## Testing

- Manual: run the program and exercise menu options.
- Add unit tests (e.g., JUnit) for Account logic, generator, and Transaction formatting.

## Contributing

- Fork, create a branch, add tests for new features, and open a pull request.

## License

- Add a LICENSE file (e.g., MIT) and update this section accordingly.
- Follow the existing coding style and lint rules (run ESLint or the configured linter)
- Write small, focused commits and include tests for new functionality
- Use feature branches and open pull requests for review

## Contributing

- Fork the repo, create a branch, implement changes, add tests, and open a pull request.
- Keep changes minimal and document any breaking changes in the PR description.

## Troubleshooting

- Check logs for stack traces and error messages.
- Verify .env values and DB connectivity.
- Ensure migrations (if any) have been run.

## License

Specify the project license in a LICENSE file (e.g., MIT) and update this section.

## Contact

For questions, open issues in the repository or contact the maintainers listed in the project metadata.
