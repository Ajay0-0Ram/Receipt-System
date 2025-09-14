import java.lang.reflect.Array;
import java.util.ArrayList;

public class Customer implements User {
    private String name;
    private ArrayList<Receipt> receipts = new ArrayList<Receipt>();

    //default initializer
    public Customer(){
        this.name = "";
    }

    //custom initializer
    public Customer(String name){
        this.name = name;
    }

    //getter
    public String getName(){
        return name;
    }
    public ArrayList<Receipt> getReceipts(){
        return receipts;
    }
    //setters
    public void setName(String name){
        this.name = name;
    }
    public void setReceipts(ArrayList<Receipt> receipts){
        this.receipts = receipts;
    }

    //give the customer a receipt
    public void addReceipt(Receipt receipt){
        receipts.add(receipt);
    }

    //remove a receipt from the customer
    public void removeReceipt(Receipt receipt){
        //don't need to ensure the customer has the receipt, handled by arraylist
        receipts.remove(receipt);
    }

    //loops through each receipt and prints it to the console
    public void viewReceipts(){
        for(Receipt r : receipts){
            r.print();
            System.out.println();
        }
    }

}

