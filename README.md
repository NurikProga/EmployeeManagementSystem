# Employee Management System — Practical Work 2

The solution creates an array of three employees. The first and third use the default constructor and setters; the second uses the parameterized constructor. A shared static counter assigns IDs starting at 1. A `for` loop prints each employee through `toString()`.

## Run

In IntelliJ IDEA, open the project and run `src/Main.java`.

From a terminal with Java installed:

```sh
javac -d out src/Employee.java src/Main.java
java -cp out Main
```

Expected output:

```text
1 Emma Wilson 350000.0
2 Daniel Brown 420000.0
3 Olivia Taylor 390000.0
```

## Why the initial example fails

`new Employee[3]` creates three null references, not three Employee objects. Calling `employees[0].getFirstName()` before assigning an object throws `NullPointerException`. Initialize the element with `new Employee()` before calling its methods. The final solution initializes every element before use.

## Verification

- Compiled and ran the saved project sources successfully.
- Ran `Main` in IntelliJ IDEA; output matched the assignment and the process exited with code 0.
- Ran the uninitialized-array example separately and observed the expected `NullPointerException`.

The existing `src/Main/String.java` is retained from the original project; the assignment solution uses Java's standard `String` class in the default package.
