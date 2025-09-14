import java.text.NumberFormat;
import java.util.ArrayList;

public class Report {
    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<String> types = new ArrayList<>();
    private double subTotal = 0;
    private double total = 0;

    //initializes an arraylist of items for the specified customer
    public Report(Customer customer){
        //loops through every receipt, and adds every item to items,
        // and each item type to types
        for(Receipt r : customer.getReceipts()){
            for(Item i : r.getItems()){
                items.add(i);
                //add the item type to the linked types arraylist
                addType(r);
            }
        }
        calculateTotals();
    }

    //initializes an arraylist of items for the specified store
    public Report(Store store){
        //loops through every receipt, and adds every item to items,
        // and each item type to types
        for(Receipt r : store.getReceipts()){
            for(Item i : r.getItems()) {
                items.add(i);
                //add the item type to the linked types arraylist
                addType(r);
            }
        }
        calculateTotals();
    }

    //initializes an arraylist of items for the specified item
    public Report(ArrayList<Receipt> receipts, String name){
        //loop through all receipts to inspect each item for a match to the name
        for(Receipt r : receipts){
            for(Item i : r.getItems()) {
                //if the name of the item matches the specified name, add it to the arraylist
                if(i.getName().equalsIgnoreCase(name)) {
                    items.add(i);
                    //add the item type to the linked types arraylist
                    addType(r);
                }
            }
        }
        calculateTotals();
    }
    //uses the item arraylist to initialize the subTotal and Total
    private void calculateTotals(){
        for (Item i: items){
            subTotal += i.getPrice()*i.getQuantity();
        }
        total = subTotal * (1+ReceiptSystem.tax);
    }

    //uses the receipt to access the store type and create a linked list of types
    // (grocery, electronic, clothing, furniture, restaurant, miscellaneous)
    private void addType(Receipt r){
        types.add(r.getStore().getType());
    }

    //getter
    public ArrayList<Item> getItems(){
        return items;
    }

    //outputs a nicely formatted view of the report
    public void print(){
        //currency formatting
        NumberFormat cF = NumberFormat.getCurrencyInstance();

        //prints all grocery items
        printByType("Grocery");

        //prints all electronic items
        printByType("Electronic");

        //prints all clothing items
        printByType("Clothing");

        //prints all furniture items
        printByType("Furniture");

        //prints all restaurant items
        printByType("Restaurant");

        //prints all miscellaneous items
        printByType("Miscellaneous");

        //prints final total
        System.out.println("----------------------------------------------");
        System.out.println("\t\tSubtotal: "+cF.format(subTotal));
        System.out.println("\t\tTotal:    "+cF.format(total));

    }

    //helper class, simply to print all items of the specified type
    private void printByType(String type) {
        System.out.println(type + ": ");
        System.out.println("\tName\tPrice\tQuantity");

        //types and items are linked, meaning items(n) has the type types(n)
        //loop through types to find any corresponding to the key type
        //then print the corresponding item
        for (int i = 0; i < types.size(); i++) {
            String t = types.get(i);

            if (t.equalsIgnoreCase(type)) {
                Item item = items.get(i);

                //formatted printing
                System.out.println("\t" + item.getName() + "\t" + item.getPrice() + "\t" + item.getQuantity());
            }
        }
    }

}
