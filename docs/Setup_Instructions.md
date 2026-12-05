# Setup Instructions

## JDK Version Used

```

C:\Users\raghu>java -version
openjdk version "17.0.18" 2026-01-20
OpenJDK Runtime Environment Temurin-17.0.18+8 (build 17.0.18+8)
OpenJDK 64-Bit Server VM Temurin-17.0.18+8 (build 17.0.18+8, mixed mode, sharing)

```

Check yours with:

```bash
java -version
javac -version
```

## Installing the JDK

1. Download a JDK (17 or newer), for example from [Adoptium Temurin](https://adoptium.net/) or Oracle.
2. Run the installer.
3. Set `JAVA_HOME` to the JDK install folder and add `%JAVA_HOME%\bin` (Windows) or `$JAVA_HOME/bin` (Mac/Linux) to `PATH`.
4. Open a new terminal and run `java -version` to confirm.

## Hello World Run

The program is in [`HelloWorld.java`](HelloWorld.java):

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World! LearnTrack setup is working.");
    }
}
```

Steps I ran from the `docs` folder:

```bash
javac HelloWorld.java   # compiles the source code into HelloWorld.class (bytecode)
java HelloWorld         # the JVM loads HelloWorld.class and runs main()
```

Output:

```
Hello, World! LearnTrack setup is working.
```

What happened:
- `javac` (the compiler, part of the JDK) turned `HelloWorld.java` into `HelloWorld.class`, which holds bytecode.
- `java` started the JVM, which loaded the class, found `main` and ran it.


<!-- ![Hello World run](images/hello_world.png) -->

## Running LearnTrack

See the [README](../README.md#how-to-compile-and-run).
