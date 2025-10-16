/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.util.Scanner;
/*
*
*@Jabbar
*/
import static project.Leave.count;
import static project.Leave.leaveRequests;
public class Employee extends User 
{
    //...Attributes
    private String position;
    private double salary;
    private String attendance;
   //...Global Array
    public static Employee[] employees = new Employee[4];
    public static int counter = 2;
   //...Setter
    public void setPosition(String position)
    {
        this.position=position;
    }
     public void setSalary(double salary)
    {
        this.salary=salary;
    }
      public void setAttendance(String attendance)
    {
        this.attendance=attendance;
    }
      //...Getters
     public String getPosition()
    {
       return this.position;
    }
     public double getSalary()
    {
       return this.salary;
    }
     public String getAttendance()
    {
       return this.attendance;
    }
     //...Constructor
    public Employee(int id, String username, String password, String position, double salary)
    {
        super(id, username, password);
        this.position = position;
        this.salary = salary;
    }

    public void markAttendance(int ID, Scanner scanner) 
    {
        for (int i = 0; i < counter; i++) 
        {
            if (employees[i].id == ID) 
            {
                System.out.println("ID: " + employees[i].id);
                System.out.print("Enter P for present and A for absent: ");
                char attendance = scanner.next().charAt(0);
               if (attendance == 'P') 
              {
                System.out.println("Your attendance marked as Present.");
                employees[i].attendance = "Present";
              } 
               else if (attendance == 'A')
               {
                System.out.println("Your attendance marked as Absent.");
                employees[i].attendance = "Absent"; 
               }
            else 
               {
                System.out.println("Invalid input. Please enter P or A.");
               }
            }
        }
    }
    @Override
    public void viewProfile()
    {
        System.out.println("Employee Profile");
               
    }
     public void request(Scanner scanner)
     {
        System.out.print("My ID is: ");
        int ID = scanner.nextInt();
        scanner.nextLine();
        System.out.print("My name is: ");
        String name = scanner.nextLine();
        System.out.print("Reason of leave is: ");
        String reason = scanner.nextLine(); 
        leaveRequests[count++] = new Leave(ID, name, reason);
    }

}