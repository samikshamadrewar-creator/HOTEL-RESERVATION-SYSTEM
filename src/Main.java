import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main{
    public static void main(String args[]){
        String url="jdbc:postgresql://localhost:5432/hotel_db";
        String user="postgres";
        String password="230672006";
        try{
            Class.forName("org.postgresql.Driver");
            Connection con=DriverManager.getConnection(url,user,password);
            Scanner sc=new Scanner(System.in);
            Queries q=new Queries();
            while(true)
            {
                System.out.println("\n---------HOTEL RESERVATION SYSTEM---------");
                System.out.println("1. New reservation");
                System.out.println("2. View reservatio");
                System.out.println("3. update reservatio");
                System.out.println("4. delete reservation");
                System.out.println("5. exit");

                System.out.println("enter choice:");
                int choice=sc.nextInt();
                switch(choice)
                {
                    case 1:
                        q.newReservation(con, sc);
                        break;
                    case 2:
                        q.viewReservation(con);
                        break;
                    case 3:
                        q.updateReservation(con, sc);
                        break;
                    case 4:
                        q.deleteReservation(con, sc);
                        break;
                    case 5:
                        con.close();
                        System.out.println("Thank you");
                        System.exit(0);
                    default:
                        System.out.println("invalid choice");

                }

            }
        
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}