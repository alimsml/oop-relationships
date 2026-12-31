# Inheritance, Composition, and Aggregation

| Relationship | Meaning | Ownership and lifetime | Typical Java implementation | Example |
|---|---|---|---|---|
| Inheritance | A subclass is a specialized kind of its superclass (an “is-a” relationship). | The subclass inherits accessible state and behavior; its instance is a distinct object. | `extends` (or `implements` for an interface contract). | `Dog extends Animal` |
| Composition | A whole is made from parts it owns (a strong “has-a” relationship). | The part is created/owned by the whole and is not intended to be shared independently; its lifetime is tied to the whole. | Store a part as a field and construct it inside the whole. | `Car` creates and owns its `Engine`. |
| Aggregation | A whole refers to a part that can exist independently (a weaker “has-a” relationship). | The part is supplied from outside and may outlive the whole or be shared. | Store a reference passed through a constructor or setter. | `Team` refers to independently created `Player` objects. |

## Code example

The Java source file `src/Main.java` demonstrates all three relationships. Run it with Java 17 or later:

```text
javac -d out src/Main.java
java -cp out Main
```

Expected output:

```text
Inheritance: Buddy says woof
Composition: Engine started
Aggregation: Ada plays for Blue Jays
```
