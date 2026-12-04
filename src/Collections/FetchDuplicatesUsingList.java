package Collections;

import java.util.ArrayList;

public class FetchDuplicatesUsingList {
    public static void main(String[] args) {
        ArrayList list=new ArrayList();
        list.add("java");
        list.add(45);
        list.add(null);
        list.add("java");
        list.add(45);

        for(int i=0;i<=list.size()-1;i++)
        {
            for(int j=i+1;j<=list.size()-1;j++)
            {
                if(list.get(i)==list.get(j))
                {
                    Object obj=list.get(j);
                    System.out.println(obj);
                }


            }
        }

    }
}
