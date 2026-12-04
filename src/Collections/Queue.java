package Collections;


import java.util.LinkedList;
import java.util.PriorityQueue;


public class Queue {
    public static void main(String[] args) {
//        LinkedList pq = new LinkedList();
//        pq.add("java");
//        pq.add("java");
//        pq.add(null);
//        pq.add(56);
//        pq.add(78);
//
//        System.out.println(pq.peek());
//        System.out.println(pq.poll());
//        System.out.println(pq.element());
//        System.out.println(pq.remove());
//
//        for(Object obj:pq)
//        {
//            System.out.println(obj);
//        }
        PriorityQueue pq = new PriorityQueue();
        pq.add("java");
        pq.add("java");


        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.element());
        System.out.println(pq.remove());

        for(Object obj:pq)
        {
            System.out.println(obj);
        }

    }
}