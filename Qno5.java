import java.util.Scanner;

/**
 * Write a description of class Qno5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Qno5
{
    public static void main (String[]args)
    {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Enter the initial string");
        String initialString=scanner.nextLine();
        
        StringBuilder sb = new StringBuilder(initialString);

   
        System.out.print("Enter the second string to append: ");
        String secondString = scanner.nextLine();

  
        sb.append(secondString);

      
        sb.append(100);

      
        sb.append('@');

      
        System.out.println("Final modified string: " + sb.toString());
    }
}
    
