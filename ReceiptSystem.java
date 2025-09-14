import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ReceiptSystem {
    public static double tax = 0.13;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //create a list to store receipts
        ArrayList<Receipt> receipts = new ArrayList<>();

        //create a list to store customers
        ArrayList<Customer> customers = new ArrayList<>();

        //create a list to store stores
        ArrayList<Store> stores = new ArrayList<>();

        //create a list to store payments
        ArrayList<Payment> payments = new ArrayList<>();

        //main loop to interact with the user
        while (true) {
            System.out.println("1. Add Receipt");
            System.out.println("2. View Receipts");
            System.out.println("3. Generate Report");
            System.out.println("4. Set Tax (default 13%)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = validateInputInt(1, 2, 3, 4, 5);

            switch (choice) {
                case 1:
                    //add a receipt
                    Receipt receipt = new Receipt();
                    System.out.println("Enter store name: ");
                    String storeName = scanner.nextLine();

                    //check if the store exists before adding it
                    Store store = findStoreByName(stores, storeName);
                    if (store == null) {
                        //allow user to set up the store type (only required the first time)
                        System.out.println("Enter store type (grocery, electronic, clothing, furniture, restaurant, or miscellaneous): ");
                        String storeType = validateInputString("grocery", "electronic", "clothing", "furniture", "restaurant", "miscellaneous");
                        store = new Store(storeName, storeType);
                        stores.add(store);
                    }
                    receipt.setStore(store);

                    System.out.println("Enter customer name: ");
                    String customerName = scanner.nextLine();

                    //check if the customer exists before adding it
                    Customer customer = findCustomerByName(customers, customerName);
                    if (customer == null) {
                        customer = new Customer(customerName);
                        customers.add(customer);
                    }
                    receipt.setCustomer(customer);

                    //add items to the receipt
                    while (true) {
                        System.out.println("Enter item name (or 'done' to finish): ");
                        String itemName = scanner.nextLine();
                        if (itemName.equals("done")) {
                            break;
                        }
                        System.out.println("Enter item price: ");
                        double price = validateInputDouble();
                        System.out.println("Enter item quantity: ");
                        int quantity = validateInputInt();
                        Item item = new Item(itemName, price, quantity);
                        receipt.addItem(item);
                    }
                    //calculate total
                    receipt.calculateTotal();

                    //record payment using polymorphism
                    System.out.println("Enter Payment method (cash, credit card, debit card): ");
                    String paymentType = validateInputString("cash", "credit card", "debit card");

                    //set amount as receipt total amount
                    double amount = receipt.getTotalAmount();

                    //allows user to set up cash, credit, or debit payments
                    Payment payment = null;
                    switch (paymentType.toLowerCase()) {
                        case "cash":
                            payment = new CashPayment(amount);
                            break;
                        case "credit card":
                            System.out.println("Enter card number: ");
                            String creditCardNumber = scanner.nextLine();
                            payment = new CreditPayment(amount, creditCardNumber);
                            break;
                        case "debit card":
                            System.out.println("Enter card number: ");
                            String debitCardNumber = scanner.nextLine();
                            payment = new DebitPayment(amount, debitCardNumber);
                            break;
                    }
                    //add payment to receipt
                    receipt.setPaymentMethod(payment);

                    //add receipt to lists
                    receipts.add(receipt);
                    store.addReceipt(receipt);
                    customer.addReceipt(receipt);

                    break;

                case 2:
                    //view receipts
                    System.out.println("View receipts by:");
                    System.out.println("1. Customer");
                    System.out.println("2. Store");
                    System.out.print("Enter your choice: ");
                    int viewChoiceReceipt = validateInputInt(1, 2);

                    if (viewChoiceReceipt == 1) {
                        System.out.print("Enter customer name: ");
                        String customerNameToView = scanner.nextLine();
                        Customer customerToView = findCustomerByName(customers, customerNameToView);
                        if (customerToView != null) {
                            customerToView.viewReceipts();
                        } else {
                            System.out.println("Customer not found.");
                        }
                    } else if (viewChoiceReceipt == 2) {
                        System.out.print("Enter store name: ");
                        String storeNameToView = scanner.nextLine();
                        Store storeToView = findStoreByName(stores, storeNameToView);
                        if (storeToView != null) {
                            storeToView.viewReceipts();
                        } else {
                            System.out.println("Store not found.");
                        }
                    }

                    break;

                case 3:
                    //generate reports
                    Report report;
                    System.out.println("Generate report by:");
                    System.out.println("1. Customer");
                    System.out.println("2. Store");
                    System.out.println("3. Item");
                    System.out.print("Enter your choice: ");
                    int viewChoiceReport = validateInputInt(1, 2, 3);

                    switch (viewChoiceReport) {
                        case 1:
                            String customerNameForReport;
                            //validate the customer, by ensuring they exist
                            System.out.println("Enter customer name: ");
                            customerNameForReport = scanner.nextLine();
                            if (findCustomerByName(customers, customerNameForReport) == null) {
                                System.out.println("Customer does not exist.");
                                break;
                            }
                            //generate and display the report
                            report = new Report(findCustomerByName(customers, customerNameForReport));
                            report.print();
                            break;
                        case 2:
                            String storeNameForReport;
                            //validate the store, by ensuring it exists
                            System.out.println("Enter store name: ");
                            storeNameForReport = scanner.nextLine();
                            if (findStoreByName(stores, storeNameForReport) == null) {
                                System.out.println("Store does not exist.");
                                break;
                            }
                            //generate and display the report
                            report = new Report(findStoreByName(stores, storeNameForReport));
                            report.print();
                            break;

                        case 3:
                            System.out.println("Enter item name: ");
                            String ItemNameForReport = scanner.nextLine();

                            //generate and display the report
                            report = new Report(receipts, ItemNameForReport);
                            report.print();
                            break;
                    }
                    break;

                case 4:
                    System.out.println("What % is the tax in your area: ");
                    tax = (validateInputDouble()) / 100;
                    System.out.println("Tax has been set to " + (tax * 100) + "%");
                    break;

                case 5:
                    //exit
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }

    //Helper methods
    //loop through Customer arraylist and returns the customer with the same name
    private static Customer findCustomerByName(ArrayList<Customer> customers, String name) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    //loop through Store arraylist and returns the Store with the same name
    private static Store findStoreByName(ArrayList<Store> stores, String name) {
        for (Store s : stores) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    //error handling for doubles
    private static double validateInputDouble() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                double input = sc.nextDouble();
                sc.nextLine();//get rid of "\n"
                return input;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a double.");//catch non-numeric values and prompts user to try again
                sc.next(); //clear the invalid input
            }
        }
    }

    //error handling for ints
    private static int validateInputInt(int... validInput) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                int input = sc.nextInt();
                sc.nextLine(); //get rid of "\n"

                //check input against valid values
                for (int i : validInput) {
                    if (i == input) {
                        return input;
                    }
                }
                System.out.println("Invalid choice. Please enter one of the following: " + Arrays.toString(validInput));
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");//catch non-numeric values and prompts user to try again
                sc.next(); //clear the invalid input
            }
        }
    }
    //overloaded to handle just int input mismatch exceptions
    private static int validateInputInt() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                int input = sc.nextInt();
                return input;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");//catch non-int values and prompts user to try again
                sc.next(); //clear the invalid input
            }
        }
    }

    //error handling for Strings
    private static String validateInputString(String... validInput) {
        while (true) {
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();

            //check input against valid inputs
            for (String s : validInput) {
                if (s.equalsIgnoreCase(input)) {
                    return input;
                }
            }
            System.out.println("Please enter one of the following values:\n" + Arrays.toString(validInput) + ": ");
        }
    }
}
