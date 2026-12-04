package InterviewPrograms;


import java.sql.Array;
import java.util.*;

class Student
{
    String Name;
    int Age;

    public Student(String Name,int Age)
    {
        this.Name=Name;
        this.Age=Age;
    }
    public String getName()
    {
        return Name;
    }
    public int getAge()
    {
        return Age;
    }
}
public class AddStudentIntoList {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("priti", 35));
        list.add(new Student("priya", 34));

////add into list
//        Iterator<Student> it=list.iterator();
//        while(it.hasNext())
//        {
//            Student s2=it.next();
//            System.out.println(s2.getName()+" "+s2.getAge());
//        }
        //add into MAP
        Map<String, Integer> map = new HashMap<>();

        for(Student s : list)
        {
            map.put(s.getName(), s.getAge());
        }

        for(String key : map.keySet())
        {
            System.out.println(key + " " + map.get(key));
        }
    }
    }

