
# CSC6301 – Project 05

## WhatsApp Notification Extension (Composition Demonstration)

---

## Overview

This project extends the Flexible Notification System developed in Project 04 by introducing a new notification medium: **WhatsAppService**.

The system is designed using the **Composition design pattern**, where notification behavior is delegated to interchangeable implementations of a common interface (`NotificationMedium`).

This approach follows SOLID principles, particularly:

* **Open/Closed Principle** – New notification types can be added without modifying the core system logic.
* **Single Responsibility Principle** – Each notification service handles only its own delivery behavior.
* **Dependency Inversion Principle** – High-level modules depend on abstractions, not concrete implementations.

Project 05 demonstrates how new functionality can be added to an existing system without altering previously written code.

---

## Architecture Overview

The system consists of:

* `NotificationMedium` – Interface defining the notification contract.
* `EmailService` – Sends email notifications.
* `SMSService` – Sends SMS notifications.
* `WhatsAppService` – Newly added service for WhatsApp messaging.
* `AlertSystem` – Composition container that delegates notification behavior to a selected implementation.

The `AlertSystem` does not know how messages are delivered. It simply relies on the `NotificationMedium` abstraction. This ensures that adding new services requires no modification to the core system logic.

---

## Project Structure

```
AlertSystem.java
NotificationMedium.java
EmailService.java
SMSService.java
WhatsAppService.java
project05Writeup.pdf
```

---

## Requirements

* Java JDK 17+ (or compatible version)
* Command line or IDE capable of compiling Java source files

No external libraries are required.

---

## Build & Run Instructions

From the project root directory:

### Compile

```
javac *.java
```

### Run

```
java AlertSystem
```

If test classes are included and assertions are used:

```
java -ea TestClassName
```

The `-ea` flag enables assertions during execution.

---

### Testing & Verification

This project demonstrates:

Delegation of notification behavior.

Interchangeability of notification services.

No modification required to core logic when extending the system.

To verify functionality:

Instantiate AlertSystem with different implementations of NotificationMedium.

Confirm correct output behavior for each notification type.

