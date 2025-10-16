/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
/*
*
*@Jabbar
*/
public abstract class User 
{
    //...Attributes
    protected int id;
    protected String username;
    protected String password;
    //...Constructor
    public User(int id, String username, String password) 
    {
        this.id = id;
        this.username = username;
        this.password = password;
    }
    //...Setters
   public void setID(int id)
   {
        this.id=id;
   }
    public void setName(String username)
   {
        this.username=username;
   }
    public void setPasswoed(String password)
   {
        this.password=password;
   }
   
    //...Getters
    public int getID()
   {
        return this.id;
   }
    public String getName()
   {
        return this.username;
   }
    public String getPasswoed()
   {
       return this.password;
   }
    public  void display()
    {
         System.out.println("ID: " + id);
         System.out.println("Name: " +username);
         System.out.println("Name: " +password);
              
    }
    //...Abstract Method
    public abstract void viewProfile();
}
