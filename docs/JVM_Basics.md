# JVM Basics

## JDK, JRE and JVM

Think of them as three boxes, each one inside the next:

```
┌──────────────────────── JDK ────────────────────────┐
│  Developer tools: javac (compiler), jar, javadoc... │
│  ┌──────────────────── JRE ──────────────────────┐  │
│  │  Standard libraries (java.util, java.time...) │  │
│  │  ┌──────────────── JVM ────────────────────┐  │  │
│  │  │  Loads and runs bytecode (.class files) │  │  │
│  │  └─────────────────────────────────────────┘  │  │
│  └───────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────┘
```

- **JVM (Java Virtual Machine):** the program that actually *runs* Java code. It reads `.class` files, checks them, and turns the bytecode into machine instructions for the computer it's on. It also manages memory for us (garbage collection).
- **JRE (Java Runtime Environment):** the JVM plus the standard class libraries (`ArrayList`, `Scanner`, `LocalDate`...). It's everything needed to *run* a Java program, but not to build one.
- **JDK (Java Development Kit):** the JRE plus developer tools, most importantly `javac`, the compiler. You need the JDK to *write and compile* Java. Since Java 11 there's no separate JRE download; you just install the JDK.

**In short:** JDK = build and run · JRE = run only · JVM = the engine that does the running.

## What is Bytecode?

When we run `javac Main.java`, the compiler doesn't produce code for Windows or Mac directly. It produces a `Main.class` file containing **bytecode**: a set of simple instructions meant for the JVM, not for any real CPU.

Bytecode sits halfway between our readable Java source and the raw machine code a processor understands. At runtime the JVM interprets it, and uses the JIT (Just-In-Time) compiler to turn frequently used parts into fast native machine code.

```
Main.java  --javac-->  Main.class (bytecode)  --JVM-->  machine code for this computer
```

## "Write Once, Run Anywhere"

Because Java compiles to bytecode instead of machine code, the same `.class` file can run on any computer that has a JVM, whether that's Windows, macOS or Linux. Each operating system has its own JVM that knows how to translate bytecode for that system. So we write and compile the program once, and it runs anywhere a JVM is installed, without changing or recompiling it.

Compare this with a language like C, where the compiled program is tied to one OS and CPU type and has to be rebuilt for each platform. In Java, the platform-specific work is done by the JVM, not by us.
