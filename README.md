# Introduction

Composite Design pattern is applicable well on hierarchical structures in a way that an operation can be directly executed on a leaf node,
higher level nodes can delegate the operation on their children nodes.

# The domain

In this exercise you can practice the composite design pattern.
The selected domain is the Bible book which is interestingly well-structured in a hierarchy:

- Testaments: old and new; testaments contain book
- Books contain numbered parts
- Parts contain verses (also numbered)
- Verses

Having the structure above, we can define classes for each layer. Objects of the layer represent the concrete Bible elements that can contain lower level elements.

Note: in this exercise for simplicity we ignore the testaments layer.

# Composite Pattern

The benefit of the hierarchical structure of the Bible is that when we would like to perform some operation on the whole book, it can be performed on the sub-elements, and the result aggregated.

Example: to get the number of characters of the whole Bible, calculation can be performed on each book, the book can delegate the operation on the parts, etc.

The composite pattern defines a *component interface*, which is the `Text` in our example. It defined the following operations:

- `getNumberOfLetters()`: calculates the number of letters in the Bible
- `getNumberOfOccurrences(String word)`:  calculates the number of occurrences of the given word.

# The Task

The project contains the domain classes: `AllBooks`, `Book`, `Part` and `Verse`

Each of these classes must implement the `Text` interface.

- `Verse` directly implement the operations
- `AllBooks`, `Book`, `Part` delegate the operation on the lower-level elements
