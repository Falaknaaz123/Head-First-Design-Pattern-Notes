# Strategy Pattern

## Overview
The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. The pattern lets the algorithm vary independently from clients that use it.

## Key Principles

### 1. Encapsulation of Behavior
Instead of implementing behavior directly in a class, define a set of behaviors (algorithms) and encapsulate them in separate classes (strategies).

### 2. Composition over Inheritance
Rather than using inheritance to change behavior, use composition. The context class holds a reference to a strategy object and delegates the behavior to it.

### 3. Interchangeability
You can change the strategy at runtime, allowing the object to behave differently without modifying its code.

### 4. Decoupling
The context class is decoupled from the implementation of the behavior, making the code more flexible and easier to maintain.

## Classic Example: Duck Simulator

In Head First Design Patterns, the Duck Simulator demonstrates the Strategy Pattern:

- Ducks have behaviors like flying and quacking
- Not all ducks fly or quack the same way
- Instead of hardcoding behaviors or using inheritance, the Strategy Pattern is used

### Implementation Structure

- **Interfaces**: `FlyBehavior` and `QuackBehavior`
- **Concrete Strategies**:
  - `FlyWithWings`, `FlyNoWay` (implement `FlyBehavior`)
  - `Quack`, `Squeak` (implement `QuackBehavior`)
- **Context**: `Duck` class has references to behavior interfaces and delegates to them
- **Runtime Flexibility**: You can change a duck's flying or quacking behavior at runtime

## Pattern Components

| Pattern Element | Description |
|----------------|-------------|
| **Strategy** | Interface for a family of algorithms |
| **ConcreteStrategy** | Implements a specific algorithm |
| **Context** | Uses a Strategy; delegates behavior to it |

## Benefits

1. **Code Reuse and Flexibility**: Promotes reusable and flexible code structure
2. **Easy Extension**: Makes it easy to add new behaviors without changing existing code
3. **Open/Closed Principle**: Classes are open for extension but closed for modification
4. **Runtime Behavior Change**: Allows changing behavior dynamically
5. **Separation of Concerns**: Separates the implementation of algorithms from their usage

## When to Use

- When you have multiple ways to perform a task
- When you want to choose algorithms at runtime
- When you want to avoid conditional statements for selecting behavior
- When you need to make algorithms interchangeable

## Summary

The Strategy Pattern is a powerful way to manage changing behaviors and is a core principle in object-oriented design. It emphasizes composition over inheritance and provides a clean way to implement varying algorithms while maintaining flexibility and extensibility.