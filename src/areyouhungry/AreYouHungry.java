/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package areyouhungry;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class AreYouHungry {
//Ice task
    //let's pretend I changed something (:
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Done 3/9 MODIFIED 4/9 Spt
        Scanner hunger = new Scanner(System.in);
        
        System.out.println("Hi there, what is your name?");
        String name = hunger.nextLine(); //editbox basically
        
        System.out.println("Hi " + name + " what is your fav meal?");
        String favMeal = hunger.nextLine();
        
        System.out.println("Are you hungry Yes/No?");
        String hungry = hunger.nextLine();
        
        //we have to assume that it's true FISRT
        //String hungry = "yes";//priming intpu
        
        //while("yes".equals(hungry)){
        while (hungry.equals("Yes")){
        System.out.println("You can take a bite of  " + favMeal );
          System.out.println("Are you still hungry");
          hungry = hunger.nextLine().toLowerCase();
        }
        
            while (!hungry.equals("yes") && !hungry.equals("no")){
            System.out.println("Please select either Yes or No");
            System.out.println(name + " Are you still hungry  " + favMeal );
            hungry = hunger.nextLine().toLowerCase(); 
            }
        
        
           
       //normal case favMeal = hunger.nextLine(); but this will give us issues if the user replies w a capital letter 
       //String hungry2 = hungry.toLowerCase();
           
   System.out.println("you can go about the rest of your day!");
   hunger.close();
}}
