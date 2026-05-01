# JVM Basics

## What is JDK, JRE, JVM
- **JVM (Java Virtual Machine):** The abstract machine that executes Java program bytecode. It is platform-dependent (different for Windows, Mac, Linux) but interprets bytecode the same way.
- **JRE (Java Runtime Environment):** A package that includes the JVM, core libraries, and other components required to **run** applications written in Java.
- **JDK (Java Development Kit):** A complete development kit that includes the JRE, plus compilation tools (like `javac`) and debuggers necessary to **write and compile** Java programs.

## What is bytecode
When you compile a `.java` file, the compiler (`javac`) doesn't convert it directly into machine code tied to a specific processor. Instead, it converts it into a generalized format called **bytecode** (`.class` files). The JVM then takes this bytecode and translates it into native machine code at runtime.

## What does "write once, run anywhere" mean
"Write once, run anywhere" (WORA) highlights Java's cross-platform capabilities. Because Java source code is compiled into universal bytecode rather than platform-specific machine code, that same bytecode can be executed on any operating system as long as it has a compatible JVM installed. You write the code once, and the JVM handles making it run everywhere.
