# Employee Management System (Java)

A menu-driven Java console application for managing employee records. It was prepared for the **Git-Based Employee Management System – Version Control and Team Collaboration** practical project.

## Features

- Register employees with an automatically assigned ID.
- List all employees.
- Find an employee by ID.
- Update employee details.
- Delete an employee after confirmation.
- Validate required fields, email format, non-negative salary, and duplicate email addresses.
- Persist records locally in `data/employees.db`, so records remain after restarting the program.

## Requirements

- JDK 17 or newer
- Git (for the version-control part)
- Windows Command Prompt / PowerShell, macOS Terminal, or Linux shell

No external Java libraries or database server are required.

## Run on Windows

1. Extract the ZIP file.
2. Open the extracted `Employee-Management-System-Java` folder.
3. Open Command Prompt in that folder.
4. Check Java: `java -version` and `javac -version`.
5. Compile and run:

```bat
run.bat
```

Or manually:

```bat
if not exist out mkdir out
javac -d out src\main\java\com\example\ems\*.java
java -cp out com.example.ems.Main
```

## Run on macOS / Linux

```bash
chmod +x run.sh
./run.sh
```

Or manually:

```bash
mkdir -p out
javac -d out src/main/java/com/example/ems/*.java
java -cp out com.example.ems.Main
```

## Data storage

The application creates `data/employees.db` the first time a record is saved. This file contains local project data and is ignored by Git. Back up this file if you want to preserve sample records.

## Project structure

```text
Employee-Management-System-Java/
├── src/main/java/com/example/ems/
│   ├── Employee.java
│   ├── EmployeeManager.java
│   └── Main.java
├── docs/
│   ├── GIT_WORKFLOW.md
│   └── TEST_CHECKLIST.md
├── .gitignore
├── README.md
├── run.bat
└── run.sh
```

## Basic manual test

See `docs/TEST_CHECKLIST.md`. Try each operation with sample data before submitting.

## Version control

Follow `docs/GIT_WORKFLOW.md` to initialize a local repository, create feature branches, commit changes, push to GitHub, open a Pull Request, and merge it. The ZIP contains source files and instructions; it does **not** contain a pre-created GitHub repository, remote URL, or a real Pull Request. Those must be created using your own GitHub account.

## Limitations

- This is a single-user console application, not a web application.
- Data is stored in a local text file; it does not include database users, authentication, or multi-user access.
- A malformed data row is skipped during loading. Keep a backup of the data file.

## gitvVersion Control Workflow

This project uses Git for version control and team collaboration.

- The "main" branch contains the stable project version.
- Feature branches are used to develop improvements.
- Changes are committed with meaningful commit messages.
- Completed feature branches can be merged into "main" through a Pull Request.
