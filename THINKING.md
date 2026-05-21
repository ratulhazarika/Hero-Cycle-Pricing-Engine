# Problem Breakdown

## 1. Who is using this?

The primary user is a salesperson at a cycle showroom.
The user needs a simple and fast way to configure bicycles
and instantly calculate prices.

The system should be easy to use and should not require
technical knowledge.

Possible frustrations:
- Slow pricing calculation
- Wrong prices for old dates
- Complex user interface
- Invalid part combinations

---

## 2. What makes this problem tricky?

1. Part prices change over time.
2. Some parts may not have pricing for a selected date.
3. Overlapping price ranges may cause incorrect calculations.

---

## 3. What is the plan?
Each part will store:
- component type
- price history
- validity dates

The system will:
1. Read selected parts
2. Read pricing date
3. Find valid prices
4. Group prices by component
5. Calculate total price
6. Display breakdown clearly
