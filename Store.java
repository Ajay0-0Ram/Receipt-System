import java.util.ArrayList;
import java.util.Scanner;

public class Store implements User {
    private String name;
    private ArrayList<Receipt> receipts = new ArrayList<Receipt>();
    //for reports
    private String type;

    //default initializer
    public Store(){
        this.name = "";
        this.type = "";
    }

    //custom initializer
    public Store(String name, String type){
        this.name = name;
        this.type = type;
    }

    //getters
    public String getName(){
        return name;
    }
    public ArrayList<Receipt> getReceipts() {
        return receipts;
    }
    public String getType(){
        return type;
    }

    //setters
    public void setName(String name){
        this.name = name;
    }
    public void setType(String type){
        this.type = type;
    }
    public void setReceipts(ArrayList<Receipt> receipts){
        this.receipts = receipts;
    }

    //add receipt to store
    public void addReceipt(Receipt receipt){
        receipts.add(receipt);
    }

    //remove receipt from store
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
