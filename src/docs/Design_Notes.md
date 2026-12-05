
# Design Notes

## 1. Why ArrayList instead of Array?

Arrays have a fixed size once created.

ArrayList is dynamically resizable, allowing us to add and
retrieve students, courses, and enrollments without manually
managing the collection size.

It also provides useful methods such as add(), get(), and size().

## 2. Where are static members used?

The IdGenerator class uses static counters and static methods.

These counters are shared across the application and generate
unique IDs for students, courses, and enrollments.

Static methods allow us to access the ID generation functionality
without creating an IdGenerator object.

AppConstants also uses static final constants because
application-wide values do not need individual object instances.

## 3. Where is inheritance used?

Student extends Person.

Person contains common attributes such as ID, first name,
last name, and email.

Student inherits these fields and adds its own attributes,
such as batch and active status.

This avoids duplicating common properties.

## 4. Where is polymorphism used?

Student overrides the getDisplayName() method from Person.

The overridden implementation provides student-specific
display information.

## 5. Separation of Concerns

The application is divided into multiple layers.

Entity classes represent application data.

Repository classes manage in-memory storage.

Service classes implement business logic.

The UI layer handles menus and user input.

Utility classes provide reusable functionality.

This makes the application easier to understand,
maintain, and extend.
