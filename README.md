# Advanced Task To-Do List — DSA Project

**Third-semester Data Structures and Algorithms project by Saqib Anwar**

A console-based Java task manager built as an academic project to practise implementing and combining core data structures in a practical workflow.

## Features

- Add tasks with an ID, title, description, due date, and priority.
- Mark a task as completed.
- Undo the most recently completed task.
- Display pending tasks.
- Search, update, and delete tasks through the menu.
- Load initial tasks from a CSV file.

## Data structures used

| Data structure | Role in the application |
|---|---|
| Custom HashMap | Stores tasks by task ID for lookup |
| Custom Queue | Maintains the pending-task collection |
| Custom Stack | Supports undoing the most recently completed task |
| Linked list | Maintains a linked representation of pending tasks |

The project combines these structures to demonstrate how different operations can be supported by different data-organization approaches.

## Requirements

- Java Development Kit (JDK 8 or later)
- Terminal / command prompt

## Run locally

Open a terminal in the `DSA` folder:

```bash
javac *.java
java Main
```

The application reads its starter data from `Tasks.csv` in the same folder. If the file is unavailable, it starts with an empty task collection.

When entering a due date, use ISO format:

```text
YYYY-MM-DD
```

## Project files

- `Main.java` — interactive menu and task workflows.
- `Task.java` — task model and accessors.
- `HashMap.java`, `Queue.java`, `Stack.java`, `Node.java` — custom data-structure implementations.
- `Tasks.csv` — sample task data.

## Author

**Saqib Anwar** · Software Engineering Student, MUET Jamshoro

[Portfolio](https://saqib-anwar-portfolio.vercel.app/) · [GitHub](https://github.com/SaqibAnwar56)
