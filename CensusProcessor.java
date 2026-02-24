
/**
 * Write a description of class CensusProcessor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CensusProcessor
{
    public static Student[] parseCSV(String[] csvData) 
    {
        Student[] students = new Student[csvData.length - 1];

        for (int i = 1; i < csvData.length; i++) 
        {
            String[] parts = csvData[i].split(",");

            String name = parts[0].trim();
            int age = Integer.parseInt(parts[1].trim());
            String school = parts[2].trim();
            int grade = Integer.parseInt(parts[3].trim());
            String citizenship = parts[4].trim();
            String phone = parts[5].trim();

            students[i - 1] = new Student(name, age, school, grade, citizenship, phone);
        }

        return students;
    }

    // SECTION C - Citizenship Validation
    public static boolean isValidCitizenship(String cit) 
    {
        if (cit.length() != 10)
        {
            return false;
        }

        if (cit.charAt(2) != '-')
        {
            return false;
        }

        for (int i = 0; i < cit.length(); i++) 
        {
            if (i == 2) 
            {
                continue;
            }
            if (!Character.isDigit(cit.charAt(i)))
            {   return false;
            }
        }
        return true;
    }
    // SECTION D - Searching & Statistics

    public static Student[] findBySchool(Student[] students, String school) 
    {
        int count = 0;
        for (Student s : students) 
        {
            if (s.getSchool().equalsIgnoreCase(school))
            {    count++;
            }
        }

        Student[] result = new Student[count];
        int index = 0;

        for (Student s : students) 
        {
            if (s.getSchool().equalsIgnoreCase(school))
            {    result[index++] = s;
            }
        }

        return result;
    }

    public static int countByGrade(Student[] students, int grade) 
    {
        int count = 0;
        for (Student s : students) 
        {
            if (s.getGrade() == grade)
            {    count++;
            }
        }
        return count;
    }

    public static double averageAge(Student[] students) 
    {
        int total = 0;
        for (Student s : students) 
        {
            total += s.getAge();
        }
        return (double) total / students.length;
    }

    public static Student findLongestName(Student[] students) 
    {
        Student longest = students[0];

        for (Student s : students) 
        {
            if (s.getName().length() > longest.getName().length())
            {    
                longest = s;
            }
        }
        return longest;
    }

    // SECTION E - Report Generator
    public static String generateCensusReport(Student[] students) 
    {
        StringBuilder sb = new StringBuilder();

        int valid = 0;
        int invalid = 0;

        for (Student s : students) 
        {
            if (isValidCitizenship(s.getCitizenship()))
            {    
                valid++;
            }
            else
            {
                invalid++;
            }
        }

        sb.append("===== STUDENT CENSUS REPORT =====\n");
        sb.append(String.format("Total: %d | Valid: %d | Invalid: %d\n\n", students.length, valid, invalid));

        for (Student s : students) 
        {
            String status = isValidCitizenship(s.getCitizenship()) ? "Valid" : "Invalid";

            sb.append(String.format("%-6s %-25s Age:%2d Grade:%2d %s\n", s.getNameInitials(),s.getName(),s.getAge(),s.getGrade(),status));
        }

        sb.append("\nAverage Age: ").append(averageAge(students));
        sb.append("\nLongest Name: ").append(findLongestName(students).getName());

        return sb.toString();
    }
}