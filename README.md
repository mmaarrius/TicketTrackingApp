# Bug Tracker Pro

A ticket tracking system designed for managing software bugs, feature requests
and UI feedback. This Java-based application demonstrates the use of multiple
design patterns and robust environment for tracking and managing development tickets.

## Overview

Bug Tracker Pro simulates a complete ticket tracking workflow where:
- **Reporters** can submit tickets (bugs, feature requests, UI feedback)
- **Developers** work on assigned tickets based on expertise and seniority
- **Managers** oversee milestones and team performance
- The system generates comprehensive reports and metrics

---

## Project Structure

```
src/main/java/
├── commands/           # Command implementations (Command Pattern)
│   └── validators/     # Validation chain (Chain of Responsibility)
├── factories/          # Object creation (Factory Pattern)
├── fileio/             # Input/Output handling
├── main/               # Application entry point
├── reports/            # Report generation (Template Method)
├── search/
│   └── engine/         # Search functionality
│       └── filters/    # Search filters (Strategy Pattern)
├── simulation/         # Core simulation logic
│   └── functionalities/
│       └── notify/     # Notification system (Observer Pattern)
├── tickets/            # Ticket domain models
│   ├── actions/        # Ticket history actions
│   └── attributes/     # Ticket enums and attributes
└── users/              # User domain models
    └── behaviors/      # User behavior strategies (Strategy Pattern)
```

---

## Design Patterns

### 1. **Factory Pattern**

Used for creating objects without exposing instantiation logic.

**Implementation:**
- `Factory<I, O>` - Generic factory interface
- `CommandFactory` - Creates Command objects based on command name
- `TicketFactory` - Creates different ticket types (Bug, FeatureRequest, UIFeedback)
- `UserFactory` - Creates different user types (Developer, Reporter, Manager)
- `FilterFactory` - Creates search filter instances

```java
public interface Factory<I, O> {
    O create(I input);
}
```

---

### 2. **Command Pattern**

Encapsulates requests as objects, allowing parameterization and queuing.

**Implementation:**
- `Command` - Abstract base class for all commands
- Concrete commands: `ReportTicketCmd`, `AssignTicketCmd`, `ChangeStatusCommand`, etc.
- Undo support: `UndoAssignTicketCmd`, `UndoAddCommentCmd`, `UndoChangeStatusCmd`

```java
public abstract class Command {
    protected abstract void setAllowedUsers();
    protected abstract void setValidationChain();
    public abstract ObjectNode execute(TicketTrackingSim simulation, CommandInput input);
}
```

---

### 3. **Chain of Responsibility Pattern**

Passes requests along a chain of handlers for validation.

**Implementation:**
- `CommandValidator` - Abstract validator base class
- Multiple validators that can be chained together

```java
public abstract class CommandValidator {
    protected CommandValidator nextValidator;
    
    public CommandValidator setNextValidator(final CommandValidator next) {
        this.nextValidator = next;
        return nextValidator;
    }
    
    public abstract String validate(TicketTrackingSim simulation, CommandInput input);
}
```

**Validators:**
- `InvalidUserValidation` - Checks if user exists
- `UserRoleValidation` - Validates user role permissions
- `TestingPhaseValidator` - Ensures correct project phase
- `TicketExistsValidation` - Verifies ticket existence
- `SeniorityCompatibilityValidation` - Checks developer seniority level
- `ExpertiseCompatibilityValidation` - Validates expertise match
- `AnonymousReportValidation` - Handles anonymous ticket rules
- And many more...

---

### 4. **Builder Pattern**

Separates construction of complex objects from their representation.

**Implementation:**
- `TicketBuilder<T, B>` - Generic abstract builder
- `Bug.BugBuilder` - Builds Bug tickets
- `FeatureRequest.FeatureRequestBuilder` - Builds feature requests
- `UIFeedback.UIFeedbackBuilder` - Builds UI feedback tickets

**Usage:**
```java
new Bug.BugBuilder(id, type, title, priority, expertiseArea, reportedBy, date,
        expectedBehavior, actualBehavior, frequency, severity)
    .description(input.getDescription())
    .environment(input.getEnvironment())
    .errorCode(input.getErrorCode())
    .build();
```

---

### 5. **Strategy Pattern**

Defines a family of algorithms, encapsulates each one, and makes them interchangeable.

**Implementation for User Behaviors:**
- `Strategy` - Interface defining user-specific operations
- `DeveloperStrategy` - Developer-specific visibility rules
- `ReporterStrategy` - Reporter-specific visibility rules
- `ManagerStrategy` - Manager-specific visibility rules

```java
public interface Strategy {
    List<Ticket> getVisibleTickets(TicketTrackingSim sim, CommandInput input);
    List<Developer> getVisibleDevs(TicketTrackingSim sim, CommandInput input);
    List<Milestone> getVisibleMilestones(TicketTrackingSim sim, User user);
    Map<Ticket, List<Action>> viewTicketHistory(TicketTrackingSim sim, User user);
}
```

**Implementation for Search Filters:**
- `Filter<SoughtObj>` - Generic filter interface
- Various filter implementations in `search/engine/filters/impl/`

```java
public interface Filter<SoughtObj> {
    boolean check(SoughtObj obj, CommandInput input, SearchContext context);
    boolean isUserAllowed(final Role userRole);
}
```

**Available Filters:**
- `BusinessPriorityFilter`, `TypeFilter`, `ExpertiseAreaFilter`
- `CreatedAtFilter`, `CreatedBeforeFilter`, `CreatedAfterFilter`
- `KeywordsFilter`, `SeniorityFilter`
- `PerformanceScoreAboveFilter`, `PerformanceScoreBelowFilter`
- `AvailableForAssignmentFilter`

---

### 6. **Observer Pattern**

Defines a one-to-many dependency between objects for event notification.

**Implementation:**
- `Subject` - Interface for observable objects
- `Observer` - Interface for observers
- `Milestone` implements `Subject` - Notifies assigned developers
- `User` implements `Observer` - Receives notifications

```java
public interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notify(String status);
}

public interface Observer {
    void update(String status);
    void clearNotifications();
}
```

---

### 7. **Template Method Pattern**

Defines the skeleton of an algorithm, deferring some steps to subclasses.

**Implementation:**
- `MetricReport` - Abstract class with template method `generate()`
- Concrete reports implement specific calculation logic

```java
public abstract class MetricReport implements Report {
    public void generate(final TicketTrackingSim simulation) {
        // Common algorithm structure
        for (Ticket ticket : tickets) {
            if (!checkTicket(ticket)) continue;
            // Process ticket based on type
            calculateScore(ticket);
        }
    }
    
    protected abstract boolean checkTicket(Ticket ticket);
    protected abstract double calculateScore(Ticket ticket);
}
```

---

## Features

1. **Ticket Management**
   - Create, assign, and track tickets
   - Comment system with undo support
   - Status management with history tracking

2. **Milestone Tracking**
   - Create milestones with due dates
   - Track completion percentage
   - Blocking milestone support

3. **Notification System**
   - Real-time notifications for developers
   - Milestone updates and assignments

4. **Advanced Search**
   - Multi-filter support
   - Role-based filter access
   - Keyword search in titles and descriptions

5. **Reporting & Metrics**
   - Customer impact analysis
   - Ticket risk assessment
   - Resolution efficiency tracking
   - App stability monitoring

6. **Undo Operations**
   - Undo ticket assignment
   - Undo comments
   - Undo status changes

---

## Class Diagram Summary

```
┌─────────────────────────────────────────────────────────────────┐
│                        TicketTrackingSim                         │
│  (Central simulation managing users, tickets, milestones)        │
└─────────────────────────────────────────────────────────────────┘
        │                    │                    │
        ▼                    ▼                    ▼
┌───────────────┐   ┌───────────────┐   ┌───────────────┐
│    Factory    │   │    Command    │   │ SearchEngine  │
│   (creates)   │   │  (executes)   │   │  (filters)    │
└───────────────┘   └───────────────┘   └───────────────┘
        │                    │                    │
        ▼                    ▼                    ▼
┌───────────────┐   ┌───────────────┐   ┌───────────────┐
│ Ticket/User   │   │  Validator    │   │    Filter     │
│   (domain)    │   │   (chain)     │   │  (strategy)   │
└───────────────┘   └───────────────┘   └───────────────┘
```

---


