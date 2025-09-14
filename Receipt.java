import java.text.NumberFormat;
import java.util.ArrayList;

public class Receipt {
    private String id;
    private Store store;
    private Customer customer;
    private ArrayList<Item> items = new ArrayList<Item>();
    private double totalAmount;
    private Payment paymentMethod;

    //default initializer
    public Receipt (){
        this.id = "";
        this.store = new Store();
        this.customer = new Customer();
        this.totalAmount = 0.0;
        this.paymentMethod = null;
    }
    //custom initializer
    public Receipt(String id, Store store, Customer customer, double totalAmount, Payment paymentMethod){
        this.id = id;
        this.store = store;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
    }
    //getters
    public String getId(){
        return id;
    }
    public Store getStore(){
        return store;
    }
    public Customer getCustomer(){
        return customer;
    }
    public ArrayList<Item> getItems(){
        return items;
    }
    public double getTotalAmount(){
        return totalAmount;
    }
    public Payment getPaymentMethod(){
        return this.paymentMethod;
    }

    //setters
    public void setId(String id){
        this.id = id;
    }
    public void setStore(Store store){
        this.store = store;
    }
    public void setCustomer(Customer customer){
        this.customer = customer;
    }
    public void setTotalAmount (double totalAmount){
        this.totalAmount = totalAmount;
    }
    public void setPaymentMethod (Payment paymentMethod){
        this.paymentMethod = paymentMethod;
    }

    //add item to receipt
    public void addItem(Item item){
        items.add(item);
    }

    //remove item from receipt
    public void removeItem(Item item){
        //ensure the item is in the receipt
        if(items.contains(item)) {
            items.remove(item);
        }
    }

    //calculate the receipt total and set the totalAmount
    public void calculateTotal(){
        for (Item i: items){;
           totalAmount += (i.getPrice() * i.getQuantity()) ;
        }
    }

    //nicely formatted layout for receipt
    public void print(){
        //currency formatting
        NumberFormat cF = NumberFormat.getCurrencyInstance();
        //layout
        System.out.println("-----"+ store.getName() + "-----");
        System.out.println("Customer: "+ customer.getName());
        System.out.println("\n\tItem\tQuantity\tUnit Price");

        //outputting all the items
        for(Item i:items){
            System.out.println("\t" + i.getName()+" \tx"+i.getQuantity()+"\t\t\t"+cF.format(i.getPrice()));
        }

        //Totals
        System.out.println("\t-------------------------");
        System.out.println("\tSubtotal\t\t\t" + cF.format(totalAmount));
        System.out.println("\tTotal\t\t\t" + cF.format(totalAmount*(1+ ReceiptSystem.tax)));
        System.out.println("\n\tPayment Details: "+paymentMethod.getType());
    }


}


