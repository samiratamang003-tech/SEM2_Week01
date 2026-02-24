
/**
 * Write a description of class Qno4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Qno4
{
    public static void main (String[]args)
    {
        String name= "    dEEPSon kC";
        String trimmedName= name.trim(); // --> trim ley agadi pichadi space hataucha
        String[] words = trimmedName.split("\\s+"); // split puts in array here ["dEEPSon", "kC"] and traverse garda always loop
        
        StringBuilder sb= new StringBuilder();
        
        for(int i=0; i<words.length; i++)
        {
            String first=words[i].substring(0,1).toUpperCase();
            String rest=words[i].substring(1).toLowerCase();
            sb.append(first).append(rest).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}