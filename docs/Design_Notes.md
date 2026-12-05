# Design Notes

## 1. Why ArrayList instead of an array?

An array has a **fixed size** that must be chosen when it's created (`new Student[10]`). In LearnTrack we don't know how many students, courses or enrollments the admin will add, so an array would either run out of space or waste memory.

`ArrayList` solves this:
- It **grows automatically** when we call `add()`, so there's no size to guess.
- It has ready-made methods (`add`, `remove`, `size`, `isEmpty`, `contains`), so we don't write index bookkeeping ourselves.
- Removing an item shifts the rest automatically. With an array we'd have to move elements by hand or leave `null` gaps.
- It works with the enhanced for-loop and with generics (`List<Student>`), so the compiler stops us from putting a `Course` into a student list.

Each service keeps its data in a `private final List<...> = new ArrayList<>()`. The `listXxx()` methods return a **copy** (`new ArrayList<>(students)`), so code outside the service can't add or remove items directly and skip the validation.

## 2. Where static members are used and why

| Where | What | Why static |
|---|---|---|
| `IdGenerator` | `private static int studentIdCounter` (plus course, enrollment and trainer counters) | The counter must be **shared by the whole program**. With an instance field, every new object would restart at 1 and IDs would repeat. |
| `IdGenerator` | `public static int getNextStudentId()` etc. | Called as `IdGenerator.getNextStudentId()` with no object needed. The constructor is `private` so nobody creates one. |
| `InputValidator` | `static parseInt`, `requireNonBlank`, `isValidEmail` | Pure helper methods: they don't use any object state, they only check their input. Static makes them easy to call from anywhere. |
| `Main` | `static` `Scanner` and service fields, and `static` menu methods | `main()` is static (the JVM calls it without creating a `Main` object), so whatever it uses directly must also be static. Having one shared set of services means all menus work on the same data. |

## 3. Where inheritance is used and what we gained

```
        Person  (id, firstName, lastName, email, getDisplayName())
        /    \
   Student   Trainer
 (batch,     (expertise)
  active)
```

- `Person` holds the fields every human in the system has.
- `Student extends Person` adds `batch` and `active`. `Trainer extends Person` adds `expertise`.
- Both subclasses call `super(id, firstName, lastName, email)` in their constructors, so `Person` sets up the shared part.
- Both **override** `getDisplayName()`. A student shows `Aarav Sharma (Batch: Nov-2026)` and a trainer shows `Trainer Neha Verma [Java]`.

What we gained:
1. **No duplicated code:** id, names, email and their getters/setters are written once.
2. **Polymorphism:** in `Main.showAllPeople()`, students and trainers are stored in a single `List<Person>`. The loop just calls `p.getDisplayName()`, and Java runs the right version for each real object. If we add a new subclass later (for example `Admin`), that loop keeps working without changes.
3. **Easier to extend:** a change to the shared fields (such as adding a phone number) only happens in one place.

Custom exceptions also use inheritance: `EntityNotFoundException` and `InvalidInputException` extend `Exception`, so they work with `try-catch` and `getMessage()`.

## 4. Other design choices

- **Separation of concerns:** `Main` only shows menus and reads input. All rules (validation, duplicate checks, "can't enroll an inactive student") live in the services, and entities only hold data.
- **Encapsulation:** every entity field is `private` with public getters/setters.
- **Access modifiers:** `public` for the service API, `private` for fields and internal helpers, and **default (package-private)** for `StudentService.isEmailTaken()`. That helper is visible inside the `service` package but hidden from `ui`.
- **Overloading:** `addStudent` (with or without email), `addCourse` (with or without description), `listStudents()` / `listStudents(boolean activeOnly)`, `InputValidator.parseInt(input)` / `parseInt(input, min, max)`, and constructor overloading in `Student`, `Course`, `Enrollment` and `EntityNotFoundException`.
- **Soft delete:** students are deactivated instead of removed, so old enrollments still point to a valid student.
- **Checked exceptions:** both custom exceptions extend `Exception`, so the compiler forces every caller to deal with "not found" and "invalid input" cases.
- **Typecasting:** `(double) durationInWeeks / 4` in `Course` and `(double) completed / total * 100` in `EnrollmentService` avoid integer division.
- **Enum for status:** `EnrollmentStatus` prevents typos that a plain String would allow.
