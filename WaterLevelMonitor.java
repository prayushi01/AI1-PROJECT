import java.util.Scanner;

/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main (String[]arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the level of the water");
        int waterlevel=sc.nextInt();
        int maxlevel;
        maxlevel=1000;
        String message = (waterlevel>=maxlevel)?"Warning":"Normal";
        System.out.println(" Water level status"+message);
    } 

}