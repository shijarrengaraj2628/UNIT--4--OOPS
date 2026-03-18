import java.util.*; 
 
public class Item { 
 
    static class Product {         String name;         int quantity; 
 
        Product(String name,int quantity) {             this.name=name;             this.quantity=quantity; 
        } 
 
        void display() { 
            System.out.println("Item:"+name+" | Quantity:"+quantity); 
        } 
    } 
 
    static HashMap<String,Product> inventory=new HashMap<>(); 
 
    public static void addItem(String name,int qty) {         Product p=new Product(name,qty);         inventory.put(name,p); 
        System.out.println("Item Added"); 
    } 
 
    public static void viewItems() {         if(inventory.isEmpty()) 
            System.out.println("Inventory Empty");         else             for(Product p:inventory.values())                 p.display(); 
    } 
 
    public static void searchItem(String name) throws Exception {         if(!inventory.containsKey(name)) 
            throw new Exception("Item Not Found"); 
 
        inventory.get(name).display(); 
    } 
 
    public static void main(String[] args) { 
 
        Scanner sc=new Scanner(System.in); 
 
        while(true) { 
 
            System.out.println("\n1.Add Item"); 
            System.out.println("2.View Items"); 
            System.out.println("3.Search Item"); 
            System.out.println("4.Exit"); 
 
            int choice=sc.nextInt();             sc.nextLine(); 
             try { 
 
                if(choice==1) { 
 
                    System.out.print("Enter Item Name:"); 
                    String name=sc.nextLine(); 
 
                    System.out.print("Enter Quantity:");                     int qty=sc.nextInt(); 
 
                    addItem(name,qty); 
                } 
 
                else if(choice==2) {                     viewItems(); 
                } 
 
                else if(choice==3) { 
 
                    System.out.print("Enter item to search:"); 
                    String name=sc.nextLine(); 
 
                    searchItem(name); 
                } 
 
                else if(choice==4) {                     break; 
                }                  else {                     System.out.println("Invalid Choice"); 
                } 
 
            } 
 
            catch(Exception e) { 
                System.out.println(e.getMessage()); 
            } 
 
        } 
    } 
} 
