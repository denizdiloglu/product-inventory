# 🛒 E-Commerce Inventory System

A Java application that simulates a product inventory system for an e-commerce platform. It models a class hierarchy of products, supports sorting and discount operations, and validates item uniqueness.

---

## Features

- **Product Hierarchy** — A base `Product` class with two specialized subclasses: `Electronics` and `Clothing`
- **Inventory Management** — Store and display products using an `ArrayList`
- **Sorting by Price** — Products sort low-to-high via the `Comparable` interface
- **Discount System** — Apply percentage-based discounts across all inventory items
- **Duplicate Detection** — Validates product uniqueness by ID using an overridden `equals()` method
- **Subclass-Specific Logic**
  - `Electronics` — Flags items over $500 with less than 12 months warranty as needing a protection plan
  - `Clothing` — Identifies premium materials (Silk, Cashmere)

---

## How to Run

**Requirements:** Java JDK 8+

```bash
# Compile all files
javac Product.java Clothing.java Electronics.java Tester.java

# Run the tester
java Tester
```

---

## Example Output

```
--- Initial Inventory ---
[C101] Summer Tee - $25.00 (Stock: 100) [Size: M, Material: Cotton]
[E202] Pro Laptop - $1200.00 (Stock: 5) [Warranty: 6 months]
[B303] Java Guide - $50.00 (Stock: 0)

 All Items in the Inventory are on clearance! 20% discount applied...

--- Inventory Sorted by Price (Low to High) ---
[C101] Summer Tee - $20.00 (Stock: 100) [Size: M, Material: Cotton]
[B303] Java Guide - $40.00 (Stock: 0)
[E202] Pro Laptop - $960.00 (Stock: 5) [Warranty: 6 months]

Is ID C101 already in system? true
Laptop needs protection plan? true
```

---

## Project Structure

```
ecommerce-inventory/
│
├── Product.java       # Base class — implements Comparable, equals(), toString()
├── Clothing.java      # Subclass — adds size, material, isPremiumMaterial()
├── Electronics.java   # Subclass — adds warranty, needsProtectionPlan()
└── Tester.java        # Main driver — demonstrates all functionality
```

---

## OOP Concepts Demonstrated

- **Inheritance** — `Clothing` and `Electronics` extend `Product`
- **Method Overriding** — `toString()` and `equals()` overridden in subclasses
- **Method Overloading** — Two `Product` constructors (with and without quantity)
- **Interfaces** — `Comparable<Product>` implemented for price-based sorting
- **Encapsulation** — Private fields with getters/setters
- **Polymorphism** — Products stored as base type in a shared `ArrayList`

---

## Author

**Deniz Diloglu**  
[GitHub](https://github.com/denizdiloglu)
