
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;

    // Constructor
    public Student(String name, int age, String school, int grade, String citizenship, String phone) 
    {
        this.name = name;
        this.age = age;
        this.school = school;
        this.grade = grade;
        this.citizenship = citizenship;
        this.phone = phone;
    }

    // Getters
    public String getName() 
    { return name; 
    }
    public void setName()
    {
        this.name=name;
    }
    public int getAge() 
    { return age; 
    }
    public void setAge()
    {
        this.age=age;
    }
    public String getSchool() 
    { return school; 
    }
    public void setSchool()
    {
        this.school=school;
    }
    public int getGrade() 
    { return grade; 
    }
    public void setGrade()
    {
        this.grade = grade;
    }
    public String getCitizenship() 
    { return citizenship; 
    }
    public void setCitizenship()
    {
        this.citizenship = citizenship;
    }
    public String getPhone() 
    { return phone; 
    }
    public void setPhone()
    {
        this.phone=phone;
    }

    // Get Name Initials
    public String getNameInitials() 
    {
        String[] parts = name.split(" "); // parts[0] = "Ram", parts[1] = "Bahadur" so on.
        StringBuilder initials = new StringBuilder();
        for (String part : parts) 
        {
            initials.append(part.charAt(0)).append("."); // R.   R.B.   R.B.T.
        }
        return initials.toString();
    }

    // toString override
    @Override
    public String toString() 
    {
        return String.format("%s | %d | Grade %d | %s", name, age, grade, school);
    }
}