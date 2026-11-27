# Java 8 and Above

A hands-on Java learning repository covering modern Java features, including imperative versus declarative programming, lambdas, functional interfaces, method references, streams, and core Java examples.

## Topics Covered

- Imperative and declarative programming
- Lambda expressions
- Functional interfaces
- `Consumer`, `Supplier`, `Predicate`, `Function`, `BiConsumer`, `BiFunction`, `BiPredicate`, `UnaryOperator`, and `BinaryOperator`
- Custom functional interfaces
- Method and constructor references
- Local variables used inside lambdas
- Stream operations: `map`, `flatMap`, `filter`, `distinct`, `sorted`, `reduce`, and collection
- Custom stream sorting
- Core Java examples such as `ArrayList`, strings, and finding the second-largest number

## Project Structure

```text
src/main/java/org/example/
├── Lesson1_ImpVsDec/
├── Lesson2_Lambdas/
├── Lesson3_FunctionalInterface/
├── Lesson4_MethodReference/
├── Lesson5_ConstructorReference/
├── Lesson6_LocalVariablesInLambda/
├── Lesson7_Streams/
├── Model/
├── core/
└── Main.java
```

## Requirements

- JDK 27
- Maven

The Maven compiler configuration in `pom.xml` targets Java 27:

```xml
<maven.compiler.source>27</maven.compiler.source>
<maven.compiler.target>27</maven.compiler.target>
```

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Ramya07/Java8AndAbove.git
cd Java8AndAbove
```

Compile the project:

```bash
mvn clean compile
```

Run an individual example through an IDE or by using Java's class execution support from the Maven output directory.

## Example Lessons

### Lambdas

Compares an anonymous `Runnable` implementation with an equivalent lambda expression:

```java
Runnable runnable = () -> System.out.println("lambda example");
new Thread(runnable).start();
```

### Functional Interfaces

Demonstrates a custom functional interface for calculating insurance premiums:

```java
PremiumCalculator auto = amount -> amount * 0.05;
PremiumCalculator home = amount -> amount * 0.03;
PremiumCalculator life = amount -> amount * 0.02;
```

### Streams

Maps and transforms student data, flattens nested activity lists, removes duplicates, sorts values, and counts results:

```java
students.stream()
        .map(Student::getActivities)
        .flatMap(List::stream)
        .distinct()
        .sorted()
        .count();
```

## Contributing

Contributions are welcome. Feel free to open an issue or submit a pull request with an additional example or improvement.

## License

No license has been specified for this repository.
