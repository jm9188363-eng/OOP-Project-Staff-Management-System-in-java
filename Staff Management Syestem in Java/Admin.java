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
import static project.Employee.counter;
import static project.Employee.employees;
public class Admin extends User
{
    //...Constructor
    public Admin(int id, String username, String password)
    {
        super(id, username, password);
    }
    //...Methods
    public void deleteEmployee(int ID) 
{
    for (int i = 0; i <counter; i++) 
    {
        if (employees[i].id == ID)
        {
            --counter;
             System.out.println("Employee Successfully deleted");
        }
        else if (employees[i].id != ID)
         System.out.println("Employee not found");
    } 
}
    public void viewAllEmployees() 
    {
        System.out.println("All Employees are:");
        for (int i = 0; i <counter; i++) {
           {
                System.out.println("ID: " + employees[i].id);
                System.out.println("Name: " +employees[i].username);
                System.out.println("Name: " +employees[i].password);
                System.out.println("Position: " +employees[i].getPosition());   
                System.out.println("Salary: " +employees[i].getSalary());
                System.out.println();
            }
        }
    }
    @Override
     public void viewProfile()
    {
        System.out.println("Admin Profile");
    }
     public void addEmployee(Scanner scanner) {
        System.out.print("Enter id of employee: ");
        int ID = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter name of employee: ");
        String name = scanner.nextLine();
         System.out.print("Enter Password of employee: ");
        String password = scanner.nextLine();
        System.out.print("Enter position of employee: ");
        String position = scanner.nextLine();
        System.out.print("Enter salary of employee: ");
        double salary = scanner.nextDouble();
        employees[counter++] = new Employee(ID, name, password, position, salary); 
        System.out.println("New Employee successfully added.");
    }
      public void updateEmployee(int ID, Scanner scanner) {

    for (int i = 0; i < counter; i++) {
        if (employees[i].id == ID) {
            scanner.nextLine(); 
            System.out.print("Enter Password of employee: ");
            String password = scanner.nextLine();
            System.out.print("Enter position of employee: ");
            String position = scanner.nextLine();
            System.out.print("Enter salary of employee: ");
            double salary = scanner.nextDouble();
            employees[i].password = password;
            employees[i].setPosition(position);
            employees[i].setSalary(salary);
            System.out.println("Employee updated successfully.");
        }
        else
        System.out.println("Employee not found.");
        
    }
    }
}

   