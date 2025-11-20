package week3;


/**
 * Write a description of class datatypeexample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class datatypeexample
{
    public static void main(String[]arg)
    {
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.BYTES);
        System.out.println(Float.SIZE);
        
        byte  b=13;
        byte c=14;
        byte d=(byte)(b+c);
        float f=2.33f;
        long l=233l;
        
        
        
        int a=10;
        float g=2.333f;
        double k=2.44;
        int x=(int)(a+g+k);
        System.out.println(x);
        
        
        int y=10;
        int u=4;
        
        float result= (float)(y/u);
        System.out.println(result);
        
        System.out.println("My name is");
        System.out.println("prayushi");
        System.out.println("My \t name is \n prayushi");
        System.out.println("My name is \n"+ "\"Prayushi\"");
        
        int L=10;
        int B=20;
        int perimeter=(int)(2*(L+B));
        System.out.println(perimeter);
        int area=(int)(L*B);
        System.out.println(area);
         int simpleintrest=(int)(area/100);
         System.out.println(simpleintrest);
         
    
        
    }
    }
