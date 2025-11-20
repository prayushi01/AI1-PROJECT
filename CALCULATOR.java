import java.util.Scanner;

/**
 * Write a description of class CALCULATOR here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CALCULATOR
{
   public static void main (String[]arg){
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the first number");
       int firstnumber=sc.nextInt();
       System.out.print("Enter the second number");
       int secondnumber=sc.nextInt();
       int result= firstnumber+secondnumber;
       System.out.println("Sum of twon numbers is:"+result);
       
       

   }
    }
