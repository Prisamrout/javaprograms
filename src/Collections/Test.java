package Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Test {

    public static void main(String[] args) {
        {
            ArrayList list=new ArrayList();
            list.add("java");
            list.add(45);
            list.add(null);
            list.add("priti");
            //Retrive by for loop
//            for(int i=0;i<=list.size()-1;i++)
//            {
//                System.out.println(list.get(i));
//            }
////            //Retrive by for each loop
//            for(Object obj:list)
//            {
//                System.out.println(obj);
//            }
//            //Retrive by Itrator
            Iterator it=list.iterator();
            while(it.hasNext())
            {
                Object obj=it.next();
                System.out.println(obj);
            }


        }
    }

}
