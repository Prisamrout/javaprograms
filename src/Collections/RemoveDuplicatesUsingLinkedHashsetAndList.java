package Collections;

import java.util.*;

public class RemoveDuplicatesUsingLinkedHashsetAndList {
    public static void main(String[] args) {
        ArrayList lst=new ArrayList();
        lst.add(78);
        lst.add(78);
        lst.add("java");
        lst.add("java");
        LinkedHashSet set=new LinkedHashSet(lst);
        System.out.println(set.size());
        for(Object obj:set)
        {
            System.out.println(obj);
        }
    }
}
