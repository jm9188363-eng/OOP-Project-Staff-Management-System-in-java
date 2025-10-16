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
public class Main
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        int choice;
        Employee.employees[0] = new Employee(1, "Ali", "1234", "developer", 50000);
        Employee.employees[1] = new Employee(2, "Ahmed", "123", "manager", 78999);
        Leave.leaveRequests[0] = new Leave(1, "Ali", "Piece Of Work");
        Leave.leaveRequests[1] = new Leave(2, "Ahamad", "High fever");
        do {
            System.out.println("*** Welcome to Staff Management System ***");
            System.out.println("1- Administrator");
            System.out.println("2- End User");
            System.out.println("3- Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1: {
                    System.out.print("Enter Your name: ");
                    String username = scanner.next();
                    System.out.print("Enter Your Password: ");
                    int adminpassword = scanner.nextInt();
                 
                    if (adminpassword == 123&&username.equals("Jabbar")) {
                        Admin admin = new Admin(1, "", "");
                        
                        int choice1;
                        do {
                            System.out.println("1- Add Employee");
                            System.out.println("2- Delete Employee");
                            System.out.println("3- Update Employee");
                            System.out.println("4- View All Employees");
                            System.out.println("5- View Profile");
                            System.out.println("6- View Leave Requests");
                            System.out.println("7- Exite");
                            
                            System.out.print("Enter your choice: ");
                            choice1 = scanner.nextInt();
                            switch (choice1) {
                                case 1:
                                    admin.addEmployee(scanner);
                                    break;
                                case 2:
                                    System.out.print("Enter the ID of employee to delete: ");
                                    int ID= scanner.nextInt();
                                    admin.deleteEmployee(ID);
                                    break;
                                case 3:
                                    System.out.print("Enter the ID of employee to Update: ");
                                    int id = scanner.nextInt();
                                    admin.updateEmployee(id,scanner);
                                    break;
                                case 4:
                                    admin.viewAllEmployees();
                                    break;
                                case 5:
                                    Admin ad = new Admin(1, "", "");
                                    ad.viewProfile();
                                    System.out.println("ID:"+admin.id);
                                    System.out.println("UserName:"+username);
                                    System.out.println("Password:"+adminpassword);
                                    
                                    break;
                                case 6:
                                  Leave leave=new Leave(0,"","");
                                  leave.showRequest();
                                  break;
                                case 7:
                                 System.out.println("Exite");
                                    break;
                                default:
                                    System.out.println("Wrong choice.");
                                    break;
                            }
                            System.out.print("Enter 7 for Exite and anything for continue:");
                            choice1=scanner.nextInt();
                        } while (choice1 != 7);
                    } else
                    {
                        System.out.println("Incorrect password.");
                    }
                    break;
                }
                case 2: {
                     System.out.print("Enter Your userName: ");
                    String username = scanner.next();
                    System.out.print("Enter Your Password: ");
                    int empPassword = scanner.nextInt();
                    if (empPassword == 1234&username.equals("Jabbar")) {
                        int choice2;
                        do {
                            System.out.println();
                            System.out.println("User Menu:");
                            System.out.println("1 - View Profile");
                            System.out.println("2 - Request Leave");
                            System.out.println("3 - Mark Attendance");
                            System.out.println("4 - Logout");
                            System.out.print("Enter your choice: ");
                            choice2 = scanner.nextInt();

                            switch (choice2) {
                                case 1:
                                  Employee em=new Employee(2,"","","Manager",3344);
                                  em.viewProfile();
                                    System.out.println("ID:"+em.id);
                                    System.out.println("UserName:"+username);
                                    System.out.println("Password:"+empPassword);
                                    System.out.println("Position:"+em.getPosition());
                                    System.out.println("Salary:"+em.getSalary());
                                     
                                  break;
                                case 2:
                                    Employee empl=new Employee(0,"","","",0);
                                    empl.request(scanner);
                                    break;
                                case 3:
                           System.out.print("Enter Employee ID to mark attendance: ");
                            int id = scanner.nextInt();
                             Employee emp2=new Employee(0,"","","",0);
                                     emp2.markAttendance(id, scanner);
                        
                              break;
                                case 4:
                                    System.out.println("Log out");
                                    break;
                                default:
                                    System.out.println("Invalid choice");
                            }
                             System.out.print("Enter 4 for Exite and anything for continue:");
                            choice2=scanner.nextInt();
                        } while (choice2 != 4);
                    } else {
                        System.out.println("Incorrect password");
                    }
                    break;
                }
                case 3:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
             System.out.print("Enter 3 for Exite and anything for continue:");
             choice=scanner.nextInt();
        } while (choice != 3);

    }
}