# The Smart Vending Machine

## Design Notes
- All currency is stored in cents to avoid floating-point errors
- Make change by using division in descending coin order
- Bank inventory is updated when coins are inserted, refunded, and when change is dispensed
- Guards: out-of-stock, insufficient funds, and exact-change-availability checked before dispensing

## How to Use (Demo Script)
1. Start the app and choose 2 to Insert Coins
   - Insert some coins (e.g., quarters and dimes)
   - Option 6 refunds the currently inserted coins (shows coin breakdown)
2. Choose 1 to Display Items
   - See current inserted total and item list
   - Select an item number to purchase
   - If sufficient funds and change are available: item dispenses, change breakdown prints
3. Choose 4 to View Machine Inventory
   - See counts for each denomination and the total value in the machine
4. Choose 3 to End

## Example
```text
Welcome to The Smart Vending Machine
1. Display Items
2. Insert Coins
3. End
4. View Machine Inventory
Please enter a number: 2
=== Insert Coins ===
Current total: $0.00
1. Insert Penny (1¢)
2. Insert Nickel (5¢)
3. Insert Dime (10¢)
4. Insert Quarter (25¢)
5. Return to main menu
6. Return coins
Select coin to insert (1-6): 4
...
```