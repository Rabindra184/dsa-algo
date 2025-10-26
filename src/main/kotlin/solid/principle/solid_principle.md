---
title: SOLID Principles
slug: solid-principles
sidebar_position: 1
date: 2024-06-21
authors:
  - name: Rabindra Biswal
    title: Software Engineer
    url: https://github.com/Rabindra184.png
tags: [design-principles]
description: An overview of the SOLID principles in software development.
image: /solid-principles/solid-principles-cover.png
layout: blog-post
hide_table_of_contents: false
---

import Tabs from '@theme/Tabs';
import TabItem from '@theme/TabItem';

# SOLID Principles in Kotlin

> **SOLID** is an acronym for five design principles intended to make software designs more understandable, flexible, and maintainable. Introduced by Michael Feathers and promoted by Robert C. Martin ("Uncle Bob"), these principles are foundational for object-oriented programming.

## What does SOLID stand for?

| Letter | Principle                       | Description                                      |
|--------|----------------------------------|--------------------------------------------------|
| S      | Single Responsibility Principle | A class should have only one reason to change.    |
| O      | Open/Closed Principle           | Open for extension, closed for modification.      |
| L      | Liskov Substitution Principle   | Subtypes must be substitutable for their base.    |
| I      | Interface Segregation Principle | Many client-specific interfaces are better.       |
| D      | Dependency Inversion Principle  | Depend on abstractions, not concretions.          |

---

## 1. Single Responsibility Principle (SRP)

:::tip Definition
A class should have only one reason to change.
:::

A class should do one thing and do it well. If you can't describe what a class does without using "and", it probably has more than one responsibility.

<Tabs>
  <TabItem value="violation" label="Violation" default>

```kotlin
class User(
  val id: Int,
  val name: String,
  val email: String,
  val phoneNumber: String
)

class AdminDashboardService {
  fun sendNotification(user: User) {
    println("Preparing email content")
    println("Sending email to ${user.email}")
  }

  fun deleteUser(user: User) {
    println("Deleting user with id ${user.id} from the database")
  }
}
```

**What's wrong?**
- `AdminDashboardService` is responsible for both notifications and user deletion.
- Changes in email logic or deletion logic affect unrelated functionality.

  </TabItem>
  <TabItem value="solution" label="Solution">

```kotlin
class UserAccountService {
  fun deleteUser(user: User) {
    println("Deleting user with id ${user.id} from the database")
  }
}

class EmailContentProvider {
  fun prepareContent() {
    println("Preparing email content")
  }
}

class EmailNotificationService {
  fun sendNotification(user: User) {
    println("Sending email to ${user.email}")
  }
}
```

**Benefits:**
- Bugs are isolated.
- Fewer merge conflicts.
- Improved readability.

  </TabItem>
</Tabs>

---

## 2. Open/Closed Principle (OCP)

:::tip Definition
Software entities should be open for extension, but closed for modification.
:::

Design your code so you can add new functionality without changing existing code.

<Tabs>
  <TabItem value="violation" label="Violation" default>

```kotlin
data class Header(
  val name: String,
  val value: String
)

class HeadersLogger {
  companion object {
    private val forbiddenHeaders = setOf("header-one", "header-two")
  }

  fun log(header: Header) {
    if (!forbiddenHeaders.contains(header.name))
      println(header.value)
  }
}
```

**Problem:**
- To exclude more headers, you must modify `HeadersLogger`.

  </TabItem>
  <TabItem value="solution" label="Solution">

```kotlin
class HeadersLogger(val additionalForbiddenHeaders: Set<String> = setOf()) {
  companion object {
    private val forbiddenHeaders = setOf("header-one", "header-two")
  }

  fun log(header: Header) {
    val headerName = header.name
    if (!forbiddenHeaders.contains(headerName)
      && !additionalForbiddenHeaders.contains(headerName)
    )
      println(header.value)
  }
}
```

**Benefits:**
- Reusable and flexible.
- Reduces risk of introducing bugs when requirements change.

  </TabItem>
</Tabs>

---

## 3. Liskov Substitution Principle (LSP)

:::tip Definition
Subtypes must be substitutable for their base types without altering the correctness of the program.
:::

If a class `S` is a subtype of class `T`, then objects of type `T` may be replaced with objects of type `S` without breaking the program.

<Tabs>
  <TabItem value="violation" label="Violation" default>

```kotlin
interface Managable{
  fun create()
  fun delete()
}

class StandardUser : Managable{
  override fun create() {
    println("Creating Standard User account")
  }

  override fun delete() {
    println("Deleting Standard User account")
  }
}

class AdminUser : Managable{
  override fun create() {
    println("Creating Admin User account")
  }

  override fun delete() {
    throw RuntimeException("Admin Account can not be deleted!")
  }
}
```

**Problem:**
- `AdminUser` breaks the contract by throwing an exception in `delete()`.

  </TabItem>
  <TabItem value="solution" label="Solution">

```kotlin
interface Creatable {
  fun create()
}

interface Deletable {
  fun delete()
}

class StandardUser : Creatable, Deletable {
  override fun create() {
    println("Creating Standard User account")
  }

  override fun delete() {
    println("Deleting Standard User account")
  }
}

class AdminUser : Creatable {
  override fun create() {
    println("Creating Admin User account")
  }
}
```

**Benefits:**
- Clean code hierarchy.
- No unexpected behavior for consumers of the abstraction.

  </TabItem>
</Tabs>

---

## 4. Interface Segregation Principle (ISP)

:::tip Definition
Many client-specific interfaces are better than one general-purpose interface.
:::

Prefer small, specific interfaces over large, general-purpose ones.

<Tabs>
  <TabItem value="violation" label="Violation" default>

```kotlin
interface Managable{
  fun create()
  fun delete()
}
```

**Problem:**
- Not all implementers need all methods.
- Unclear boundaries.

  </TabItem>
  <TabItem value="solution" label="Solution">

```kotlin
interface Creatable {
  fun create()
}

interface Deletable {
  fun delete()
}
```

**Benefits:**
- Easier to follow other principles.
- Less error-prone and more readable.

  </TabItem>
</Tabs>

---

## 5. Dependency Inversion Principle (DIP)

:::tip Definition
Depend upon abstractions, not concretions.
:::

High-level modules should not depend on low-level modules. Both should depend on abstractions.

<Tabs>
  <TabItem value="violation" label="Violation" default>

```kotlin
class EmailNotificationService {
  fun sendEmail(message: String) {
    val formattedMessage = message.uppercase()
    println("Sending formatted message: $formattedMessage")
  }
}
```

**Problem:**
- `EmailNotificationService` depends on a specific formatting implementation.

  </TabItem>
  <TabItem value="solution" label="Solution">

```kotlin
class EmailNotificationService {
  fun sendEmail(message: String, formatter: (String) -> String) {
    val formattedMessage = formatter.invoke(message)
    println("Sending formatted message: $formattedMessage")
  }
}
```

**Benefits:**
- Easily extensible and reusable.
- High-level logic is decoupled from low-level details.

  </TabItem>
</Tabs>

---

## Summary

The SOLID principles are essential for building robust, maintainable, and scalable software. By applying them, you make your codebase easier to understand, extend, and test.

> _“The only way to go fast, is to go well.”_ — Robert C. Martin
