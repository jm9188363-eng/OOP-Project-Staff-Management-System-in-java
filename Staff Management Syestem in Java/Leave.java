/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
/*
*
*@Jabbar
*/
public class Leave
{
    //...Attributes
    private int id;
    private String name;
    private String reason;
    public static Leave[] leaveRequests = new Leave[5];
    public static int count = 2;
    //...Constructor
    public Leave(int id, String name, String reason) 
    {
        this.id = id;
        this.name = name;
        this.reason = reason;
    }
    //...Methods
    public void showRequest() {
        for (int i = 0; i < count; i++)
        {
            System.out.println("ID: " + leaveRequests[i].id);
            System.out.println("Name: " + leaveRequests[i].name);
            System.out.println("Reason: " + leaveRequests[i].reason);
        }
    }
}

