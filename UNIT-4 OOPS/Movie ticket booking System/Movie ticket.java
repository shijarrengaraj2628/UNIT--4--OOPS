import java.util.*; 
 
public class MovieTicket { 
 
    static class Show {         String movie;         int seats; 
 
        Show(String movie,int seats){             this.movie=movie;             this.seats=seats; 
        } 
 
        void display(){ 
            System.out.println("Movie:"+movie+" | Seats:"+seats); 
        } 
    } 
 
    static ArrayList<Show> shows=new ArrayList<>(); 
 
    public static void addShow(String movie,int seats){         shows.add(new Show(movie,seats)); 
        System.out.println("Show Added"); 
    } 
 
    public static void viewShows(){         if(shows.isEmpty()) 
            System.out.println("No Shows Available");         else             for(Show s:shows)                 s.display(); 
    } 
 
    public static void bookTicket(String movie) throws Exception{         boolean found=false; 
 
        for(Show s:shows){             if(s.movie.equalsIgnoreCase(movie)){                 found=true; 
                 if(s.seats>0){                     s.seats--; 
                    System.out.println("Ticket Booked"); 
                }                 else{ 
                    System.out.println("Seats Full"); 
                } 
            } 
        }          if(!found) 
            throw new Exception("Show Not Found"); 
    } 
 
    public static void main(String[] args){ 
 
        Scanner sc=new Scanner(System.in); 
 
        while(true){ 
 
            System.out.println("\n1.Add Show"); 
            System.out.println("2.View Shows"); 
            System.out.println("3.Book Ticket"); 
            System.out.println("4.Exit"); 
 
            int choice=sc.nextInt();             sc.nextLine(); 
 
            try{ 
                 if(choice==1){ 
 
                    System.out.print("Enter Movie Name:"); 
                    String movie=sc.nextLine();                     System.out.print("Enter Seats:");                     int seats=sc.nextInt(); 
 
                    addShow(movie,seats); 
                } 
 
                else if(choice==2){                     viewShows(); 
                } 
 
                else if(choice==3){ 
 
                    System.out.print("Enter Movie Name:"); 
                    String movie=sc.nextLine(); 
 
                    bookTicket(movie); 
                } 
 
                else if(choice==4){                     break; 
                } 
 
                else{ 
                    System.out.println("Invalid Choice"); 
                } 
 
            } 
 
            catch(Exception e){ 
                System.out.println(e.getMessage()); 
            } 
 
        } 
    } 
} 
 
