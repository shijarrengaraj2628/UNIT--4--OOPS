import java.util.*; 
 
public class Contact { 
 
    static class Person<T> { 
        String name; 
        T phone; 
 
        Person(String name, T phone) {             this.name = name;             this.phone = phone; 
        } 
 
        void display() { 
            System.out.println("Name: " + name + " Phone: " + phone); 
        } 
    } 
 
    static class ContactNotFoundException extends Exception {         ContactNotFoundException(String msg) {             super(msg); 
        } 
    } 
 
    public static void main(String[] args) { 
 
        Scanner sc = new Scanner(System.in); 
        ArrayList<Person<String>> contacts = new ArrayList<>(); 
         while (true) { 
 
            System.out.println("\n1.Add Contact"); 
            System.out.println("2.View Contacts"); 
            System.out.println("3.Search Contact"); 
            System.out.println("4.Exit"); 
 
            int choice = sc.nextInt();             sc.nextLine(); 
             try {                 if (choice == 1) { 
 
                    System.out.print("Enter Name: "); 
                    String name = sc.nextLine(); 
 
                    System.out.print("Enter Phone: "); 
                    String phone = sc.nextLine(); 
 
                    contacts.add(new Person<>(name, phone)); 
                    System.out.println("Contact Added Successfully"); 
 
                } 
 
                else if (choice == 2) { 
 
                    for (Person<String> c : contacts) {                         c.display(); 
                    } 
 
                } 
 
                else if (choice == 3) { 
 
                    System.out.print("Enter name to search: "); 
                    String search = sc.nextLine(); 
 
                    boolean found = false; 
 
                    for (Person<String> c : contacts) {                         if (c.name.equalsIgnoreCase(search)) {                             c.display();                             found = true; 
                        } 
                    } 
                     if (!found) { 
                        throw new ContactNotFoundException("Contact Not Found"); 
                    } 
 
                } 
 
                else if (choice == 4) {                     break; 
                } 
 
                else { 
                    System.out.println("Invalid Choice"); 
                } 
 
            } 
 
            catch (ContactNotFoundException e) {                 System.out.println(e.getMessage()); 
            } 
        } 
    } 
} 
 
