import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;

public class JDBCTest{
public static void main(String...args){
 
Scanner s= new Scanner(System.in);
System.out.println("Enter Roll no:");
int rollno=s.nextInt();

System.out.println("Enter name:");
String name =s.next();

System.out.println("Enter Maths no:");
int Maths=s.nextInt();

System.out.println("Enter Chemistry no:");
int Chem=s.nextInt();

System.out.println("Enter Physics no:");
int Phy=s.nextInt();

// Load the driver
Class.forName("com.mysql.jdbc.Driver");
System.out.println("Driver LOaded Successfully!");

// Connnection establishment
Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mandsaurUniversity","root","root");
System.out.println("Connection established!");

//Create Statemen
Statement stmt= con.createStatement();
System.out.println(" Statement Created!");

//Execute the query
String query=String.format("insert into Student values(%d,'%s',%d,%d,%d)",rollno,name,Maths,Chem,Phy);

int rowsAffected=stmt.executeUpdate(query);
System.out.println(rowsAffected+"row(s) affected!");

//Release the resources

con.close();
System.out.println("Resources released Successfully!");

}
}