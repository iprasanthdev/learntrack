# Design Notes

## Why `ArrayList` instead of Array
`ArrayList` was selected instead of a primary Array (`[]`) because the management system needs dynamic resizing. Standard arrays are fixed in length once initialized, meaning we would have to implement complex resizing logic manually every time a new student or course is added. `ArrayList` manages its underlying array automatically and provides simple APIs like `.add()` and `.remove()`.

## Usage of `static`
Static variables and methods were used primarily in the `IdGenerator` utility. We use a `private static int` to store a counter because that counter belongs to the class itself, maintaining state globally across all instances. Static methods (`getNextStudentId()`) provide a secure, object-independent way for the rest of the application to access a unique, incrementing identifier without needing an instance context.

## Usage of Inheritance
Inheritance was utilized to establish an 'is-a' relationship via the `Person` base class. Since `Student` shares fields like `id`, `firstName`, `lastName`, and `email` with anyone considered a person, placing these fields in `Person` promotes code reuse and encapsulation. In the future, this allows adding models like `Trainer` without redefining those core fields.
