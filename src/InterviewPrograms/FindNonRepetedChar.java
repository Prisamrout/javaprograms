package InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindNonRepetedChar {
    public static void main(String[] args) {
        {
            String s1 = "swiss";
            Map<Character, Integer> map = new LinkedHashMap<>();
            for (int i = 0; i <= s1.length()- 1; i++) {
                if (!map.containsKey(s1.charAt(i))){
                    map.put(s1.charAt(i), 1);
                } else {
                    map.put(s1.charAt(i), map.get(s1.charAt(i) + 1));
                }
            }
            for(Map.Entry<Character,Integer> entry:map.entrySet())
            {
                if(entry.getValue()==1)
                {
                    System.out.println(entry.getKey());
                    break;
                }
        }
    }
    }
}
