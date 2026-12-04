package InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindCountWordsUsingMap {
    public static void main(String[] args) {
        {
            String s1 = "java java is a a a programming programming";
            String s2[] = s1.split(" ");
            Map<String, Integer> map = new LinkedHashMap<>();
            for (int i = 0; i <= s2.length - 1; i++) {
                if (!map.containsKey(s2[i])) {
                    map.put(s2[i], 1);
                } else {
                    map.put(s2[i], map.get(s2[i]) + 1);
                }
            }
//            for (String x : map.keySet()) {
//                System.out.println(x + "-----------" + map.get(x));
//            }
            //Find duplicates element
            for(String x:map.keySet())
            {
                if(map.get(x)>1) {
                    System.out.println(x + "-----------" + map.get(x));
                }
            }
        }
    }
}