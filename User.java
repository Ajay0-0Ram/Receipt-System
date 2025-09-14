import java.lang.reflect.Array;
import java.util.ArrayList;

 public interface User {
    //getters
     public String getName();
     public ArrayList<Receipt> getReceipts();

    //setters
    abstract public void setName(String name);
    abstract void setReceipts(ArrayList<Receipt> receipts);

    //other
    abstract public void addReceipt(Receipt receipt);
    abstract public void removeReceipt(Receipt receipt);
     abstract public void viewReceipts();
}
