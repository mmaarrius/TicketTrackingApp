# Bug Tracker Pro

## Introduction

For this project, I built a ticket tracking system that simulates how software teams manage bugs, feature requests, and UI feedback. The main goal was to apply various design patterns I learned in class and create a well-structured, maintainable codebase.

## What the Application Does

The system simulates a complete bug tracking workflow:
- Reporters submit tickets for bugs, feature requests, or UI improvements
- Developers get assigned to tickets based on their expertise and experience level
- Managers create milestones and oversee the team's progress
- The system tracks everything and can generate various reports and metrics

I tried to make it as realistic as possible, with proper validation, undo operations, and a notification system that keeps everyone in the loop.

---

## Project Structure

I organized the code into several packages, each with a clear responsibility:

- **commands** - All the operations users can perform (report ticket, assign, comment, etc.)
- **factories** - Classes that create objects (tickets, users, commands)
- **fileio** - Handles reading input and writing output
- **reports** - Generates various metrics and reports
- **search** - Search functionality with filters
- **simulation** - The core logic that ties everything together
- **tickets** - The ticket domain (Bug, FeatureRequest, UIFeedback)
- **users** - User types (Developer, Reporter, Manager)

---

## Design Patterns Used

### Factory Pattern

I used factories throughout the project to handle object creation. Instead of using `new` everywhere, I have dedicated factory classes that know how to create tickets, users, commands, and search filters. This makes the code cleaner and easier to extend - if I need a new ticket type, I just update the factory.

### Command Pattern

Every user action (like reporting a ticket, assigning it to someone, or adding a comment) is wrapped in a command object. This was really useful because:
- Each command knows how to validate itself
- Commands can be easily extended
- Undo operations become straightforward - I just create an "undo" version of each command

### Chain of Responsibility Pattern

For validation, I built a chain of validators. Each validator checks one specific thing (does the user exist? do they have permission? is the ticket valid?) and passes the request to the next validator if everything is okay. This way I can mix and match validators for different commands without duplicating code.

### Builder Pattern

Tickets have a lot of optional fields, so I used the Builder pattern to construct them. This makes ticket creation much more readable and lets me set only the fields I need without having constructors with 15 parameters.

### Strategy Pattern

**User behaviors** - Developers, Reporters, and Managers see different things in the system. Instead of using lots of if-else statements, each user type has its own strategy that defines what tickets and milestones they can see.

### Observer Pattern

Milestones notify all assigned developers when something changes. Developers "subscribe" to milestones they're working on, and when the milestone status updates, everyone gets notified automatically. This keeps the notification logic separate from the milestone logic.

### Template Method Pattern

For generating reports, I created an abstract class that defines the general structure of how reports are generated. Specific reports (like customer impact or ticket risk) just override the parts that are different. This avoids duplicating the common logic.

## Implementation Notes

The core of the application is the simulation class that manages everything - users, tickets, milestones, and the current date. Commands interact with this simulation to perform operations.

For error handling, I made sure to validate everything before executing commands and return meaningful error messages when something goes wrong.

---

## What I Learned

This project helped me understand when and why to use different design patterns. It's not about using patterns for the sake of it - each one solved a real problem:
- Factory made object creation consistent
- Command made actions reversible
- Chain of Responsibility kept validation modular
- Strategy eliminated lots of conditional logic
- Observer decoupled notifications from business logic
- Template Method reduced code duplication in reports

The codebase ended up being pretty easy to extend and maintain, which I think shows that the patterns were applied correctly.
