# Spring Core Fundamentals

A set of small, focused Spring projects built while learning Spring Core — dependency injection (constructor and setter), bean autowiring, bean lifecycle callbacks, and annotation-based configuration.

## Projects

| # | Project | Concept |
|---|---------|---------|
| 01 | [01-Welcome-App](./01-Welcome-App) | Basic Spring bean setup with XML configuration |
| 02 | [02-CONSTRUCTOR-INJECTION-PRIMITIVE-TYPE](./02-CONSTRUCTOR-INJECTION-PRIMITIVE-TYPE) | Constructor injection with primitive-type dependencies |
| 03 | [03-CONSTRUCTOR-INJECTION-REFERENCE-TYPE](./03-CONSTRUCTOR-INJECTION-REFERENCE-TYPE) | Constructor injection with reference-type (object) dependencies |
| 04 | [04-SETTER-INJECTION-PRIMITIVE-TYPE](./04-SETTER-INJECTION-PRIMITIVE-TYPE) | Setter injection with primitive-type dependencies |
| 05 | [05-SETTER-INJECTION-REFERENCE-TYPE](./05-SETTER-INJECTION-REFERENCE-TYPE) | Setter injection with reference-type (object) dependencies |
| 07 | [07-BEAN-AUTOWIRING-APP](./07-BEAN-AUTOWIRING-APP) | Bean autowiring *(work in progress)* |
| 09 | [09-MessageSender-Initialize-Dispose-App](./09-MessageSender-Initialize-Dispose-App) | Bean lifecycle — init and destroy callbacks |
| 11 | [11-Annotation-App](./11-Annotation-App) | Annotation-based configuration (`@Component`, `@Autowired`, etc.) |

## Tech stack
- Java
- Spring Framework (Core, Context)
- Maven

## How to run

Each project is a standalone Maven project. From inside any project folder:

```bash
mvn clean install
mvn exec:java
```
