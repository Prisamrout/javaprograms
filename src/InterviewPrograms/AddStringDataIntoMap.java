package InterviewPrograms;

import java.util.HashMap;
import java.util.Map;

public class AddStringDataIntoMap {
    public static void main(String[] args) {
        String s1="java is programming language";
        String s2[]=s1.split(" ");
        Map<String,Integer> map=new HashMap<String,Integer>();
        int count=1;
        for(int i=0;i<=s2.length-1;i++)
        {
            if(!map.containsKey(s2[i]))
            {
                map.put(s2[i],count);
            }
        }
       for(String x:map.keySet())
       {
           System.out.println(x);
       }
    }
}
