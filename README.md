# Secret Agent Database (JavaBasics_Task_167_V0.1)

## 📖 Description
This project demonstrates one of the most common runtime errors in Java: the `NullPointerException`. It occurs when the application attempts to use an object reference that has not been initialized (contains `null`). This simulation helps understand why null-checks are essential in production code.

## 📋 Requirements Compliance
- **Task**: Attempt to call a method on a `null` string variable.
- **Variable**: `String secretAgentName = null`.
- **Method**: `length()`.
- **Goal**: Observe the JVM's reaction to "measuring nothingness."

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
In Java, `null` is a special literal that represents the absence of a value or an uninitialized reference. Since `null` is not an object, it has no methods or fields. Calling `.length()` on it is a logical contradiction that causes the Java Virtual Machine to halt the thread immediately.

## 📋 Expected result
```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "secretAgentName" is null
	at com.yurii.pavlenko.Solution.main(Solution.java:13)
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        String secretAgentName = null;

        int nameLength = secretAgentName.length();

        // This line will never be reached
        System.out.println("Agent name length: " + nameLength);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
