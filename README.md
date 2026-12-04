# PIZZA-licious

A console-based point of sale (POS) application for PIZZA-licious, a custom pizza shop. Customers can build their own pizzas, order signature pizzas, add drinks and garlic knots, review their order, and check out. Every confirmed order is saved as a receipt file.

Built in Java with Maven as a Pluralsight capstone project, using Object Oriented Analysis and Design.

---

## Features

- **Home screen** with New Order and Exit, running until the user exits
- **Order screen** to add pizzas, drinks, and garlic knots, then check out or cancel
- **Custom pizzas**
  - 3 sizes: Personal 8", Medium 12", Large 16"
  - 4 crusts: thin, regular, thick, cauliflower, with an optional stuffed crust
  - Unlimited toppings per category: meats, cheeses, regular toppings, sauces, and sides
  - Extra meat and extra cheese at an additional cost
- **Signature pizzas** (bonus): preset templates the customer can customize by adding or removing toppings
  - Margherita
  - Veggie
  - The Works (everything on it)
- **Drinks** in 3 sizes with a choice of flavor
- **Garlic knots** with a quantity
- **Checkout** shows every item with its toppings and the total, then Confirm or Cancel
- **Receipts** saved to the `receipts` folder, named by date and time (`yyyyMMdd-HHmmss.txt`)

---

## Pricing

| Pizza size | Base price |
|---|---|
| Personal 8" | $8.50 |
| Medium 12" | $12.00 |
| Large 16" | $16.50 |

| Topping | 8" | 12" | 16" |
|---|---|---|---|
| Meat (pepperoni, sausage, ham, bacon, chicken, meatball) | $1.00 | $2.00 | $3.00 |
| Extra meat | $0.50 | $1.00 | $1.50 |
| Cheese (mozzarella, parmesan, ricotta, goat cheese, feta) | $0.75 | $1.50 | $2.25 |
| Extra cheese | $0.30 | $0.60 | $0.90 |
| Regular toppings, sauces, sides | Included | Included | Included |

| Other products | Price |
|---|---|
| Drink (Small / Medium / Large) | $2.00 / $2.50 / $3.00 |
| Garlic knots | $1.50 |

Stuffed crust has no extra charge.

---

## Getting Started

### Requirements

- Java JDK 17 or newer
- Maven
- IntelliJ IDEA (recommended)

### Run the app

1. Clone the repo:
   ```
   git clone https://github.com/habate1/PIZZA-licious
   ```
2. Open the project in IntelliJ and let Maven load.
3. Run the `main` method in `PizzaApp.java` (`src/main/java/com/pluralsight`).

### Where receipts go

Confirmed orders are written to a `receipts` folder at the project root (next to `pom.xml`). The folder is created automatically the first time an order is confirmed.

---

## How to Use

1. **Home screen:** enter `1` for a new order or `0` to exit.
2. **Order screen:** choose what to add:
   ```
   1) Add Pizza
   2) Add Drink
   3) Add Garlic Knots
   4) Checkout
   5) Add Signature Pizza
   0) Cancel Order
   ```
3. **Add Pizza:** pick a size, crust, and stuffed crust, then toppings by category. Each category repeats until you enter `0`. Meats and cheeses ask whether you want extra.
4. **Add Signature Pizza:** pick a template, then add toppings, remove toppings, or finish.
5. **Checkout:** review the order and total. Enter `1` to confirm (saves the receipt) or `0` to cancel (discards the order).

An empty order cannot be checked out. An order with no pizzas is allowed as long as it has garlic knots or a drink.

### Sample receipt

```
PIZZA-licious Receipt
2026-12-03 21:28:04

MEDIUM pizza, thin crust
   - bacon
   - pepperoni
   - ricotta
   - anchovies
   - olives
   - spinach
   - alfredo
   - red pepper - $17.50
MEDIUM pizza, thin crust
   - bacon
   - pepperoni
   - ricotta
   - anchovies
   - olives
   - spinach
   - alfredo
   - red pepper - $17.50
Large water - $3.00
Garlic Knots - $1.50
Total: $39.50

---
```

## Design Highlights

- **Interface and polymorphism:** `Pizza`, `Drink`, and `GarlicKnots` all implement `MenuItem`. `Order` holds a `List<MenuItem>` and totals it by calling `getPrice()` on each item, so it never needs to know what kind of item it has.
- **Abstract class:** `Topping` is the parent of `Meat`, `Cheese`, `RegularTopping`, `Sauce`, and `Side`. Each child decides its own price from the pizza size and whether it is extra.
- **Inheritance:** signature pizzas extend `Pizza` and only set a preset size, crust, and toppings.
- **Calculated prices:** prices are computed when asked, not stored, so customizing a pizza always updates the total correctly.
- **Separation of concerns:** screens handle input and output, models handle pricing and data, and `ReceiptWriter` handles file saving.

### Class diagram

<img width="5228" height="6032" alt="mermaid-diagram" src="https://github.com/user-attachments/assets/b4476922-6371-4b48-9377-22c58a18b663" />
