package Collections;

import java.util.ArrayList;
import java.util.TreeSet;

public class RemoveDuplicatesUsingAndSorted {
        public static void main(String[] args) {
            ArrayList lst=new ArrayList();
            lst.add(78);
            lst.add(78);
            lst.add(0);
            lst.add(1);
            TreeSet set=new TreeSet(lst);
            System.out.println(set.size());
            for(Object obj:set)
            {
                System.out.println(obj);
            }
        }
}
