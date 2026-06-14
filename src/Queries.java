import java.sql.*;
import java.util.Scanner;

public class Queries
{
    public void newReservation(Connection con,Scanner sc)
    {
        try
        {
            sc.nextLine();
            System.out.println("Guest name:");
            String name=sc.nextLine();

            System.out.println("room number:");
            int room =sc.nextInt();
            sc.nextLine();

            System.out.println("contact number:");
            String contact=sc.next();

            String query= " INSERT INTO reservations(guest_name,room_number,contact_number) VALUES('"
            + name +"', "
            + room + ", '" 
            + contact +"')";
            Statement st=con.createStatement();
            int rows=st.executeUpdate(query);
            if (rows>0) 
            {
                System.out.println("Reservation added successfully");
            }
        }
        catch(Exception e)
            {
                e.printStackTrace();
            }
    }

    public void viewReservation(Connection con)
    {
        try
        {
            String query="SELECT * FROM reservations";
            Statement st =con.createStatement();
            ResultSet rs =st.executeQuery(query);
            System.out.println("reservation detail");
            while(rs.next())
            {
                System.out.println(
                rs.getInt("reservation_id")
                + "|" + 
                rs.getString("guest_name") 
                + "|" + 
                rs.getInt("room_number") 
                + "|" + 
                rs.getString("contact_number"));
            } 
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public void deleteReservation(Connection con,Scanner sc)
    {
        try
        {
            System.out.println("enter resrvation_id to DELETE:");
            int id=sc.nextInt();
            String query="DELETE FROM reservations WHERE reservation_id="+id;
            Statement st=con.createStatement();
            int rows=st.executeUpdate(query);
            if( rows> 0)
            {
                System.out.println("reservation deleted successfully");
            }
            else
            {
                System.out.println("resevation id not found");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public void updateReservation(Connection con,Scanner sc)
    {
        try
        {
            System.out.println("enter resrvation_id which is to be update :");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter new guest name:");
            String name=sc.nextLine();
            String query="UPDATE reservations SET guest_name='" + name + "' WHERE reservation_id=" +id;
            Statement st=con.createStatement();
            int rows=st.executeUpdate(query);
            if (rows>0)
            {
                System.out.println("reservation updated successfully");
            }
            else
            {
                System.out.println("reservation id not found");
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    
}
      

