# Student Management System in Java

A beginner-friendly console application for managing student records. Each record has a unique positive ID, a name, and a course. Records are stored in memory and reset when you exit the program.

## Run the project

1. Install JDK 8 or later and check that `java -version` and `javac -version` both work.
2. Extract the ZIP and open PowerShell, Command Prompt, or a terminal inside the `Student-Management-System-Java` folder.
3. Compile and run these commands from that folder.

```sh
javac -d out src/Main.java src/Student.java src/StudentManager.java
java -cp out Main
```

The first command compiles the three source files into the `out` folder. The second opens the console menu. The project uses the Java standard library.

## Try the menu

| Option | What it does |
| --- | --- |
| 1 | Add a student with a unique ID, name, and course |
| 2 | List all students |
| 3 | Search for a student by ID |
| 4 | Change a student's name and course while keeping their ID |
| 5 | Delete a student by ID |
| 0 | Exit |

For a quick walkthrough, add ID `101` with the name `Maya Sen` and course `Computer Science`. List and search for the record, update its course to `Data Science`, then delete it and list the records again. To see the validation in action, try adding the same ID twice before deleting it, or type `abc` at a number prompt.

## Java concepts demonstrated

| Concept | Where to look |
| --- | --- |
| Classes, objects, and encapsulation | `Student.java` models a student with private fields, a constructor, and an overridden `toString()` method. |
| `ArrayList` and CRUD | `StudentManager.java` stores students, searches by ID using a loop, and adds, replaces, or removes records. |
| `Scanner` and exception handling | `Main.java` reads whole lines, catches invalid numeric input, and displays validation errors so the menu stays usable. |

## Publish to GitHub

Create a public repository called `Student-Management-System-Java` and upload the `src` folder, this README, and `.gitignore`. Keep `APPLICATION-WRITEUP.txt` for the application form. Open your published repository and copy its URL into the Java solution link field.
