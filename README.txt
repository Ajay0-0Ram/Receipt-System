ReceiptSystem: The main Java file that provides an excellent user interface, compiling all other files.


User <<Interface>>: An interface that is implemented by both customers and stores, as they are considered the “users” of this program.


Customer: Identifiable by name. Every customer has an ArrayList of associated receipts.


Store: Identifiable by name. Every store has an ArrayList of associated receipts.


Receipt: Uses an ArrayList of items to compile a visually pleasant display of user-entered receipts and calculate subtotal and total. Every receipt has a customer, store and payment method associated with it.


Report: Generates an ArrayList of items by customer, store or item name. Sorts them by category and compiles a visually pleasant and organized display of spending.


Item: Represents a store item, with a name, price and quantity.


Payment: abstract class for payment, includes an amount.


CashPayment: subclass of payment, specifies payment type.


CreditPayment: subclass of payment, specifies payment type, and credit card number.


DebitPayment: subclass of payment, specifies payment type, and debit card number.