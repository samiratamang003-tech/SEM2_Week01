import java.util.Scanner;

/**
 * Write a description of class Qno1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Qno1
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Taking two input strings
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Concatenating the two strings using concat()
        String combined = str1.concat(str2);

        System.out.println("Combined string: " + combined);

        // Taking third input string
        System.out.print("Enter third string to compare: ");
        String str3 = sc.nextLine();
        
        // Comparing using equals()
        if (combined.equals(str3)) 
        {
            System.out.println("The combined string is equal to the third string.");
        }
        else
        {
            System.out.println("The combined string is NOT equal to the third string.");
        }
    }
}
