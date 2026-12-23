package Week8;

import java.util.*;

public class QueueC {
    

    public static void main(String[] args) {

        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(1); //unsafe
        queue.offer(2); //safe


       System.out.println(queue.peek()); //unsafe
       System.out.println(queue.element()); //safe

        queue.remove(); //might throw exception
        queue.poll();  //safer alternative
        
        
        
     //Priority Queue
        
        // min heap
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.offer(10);
pq.offer(30);
pq.offer(20);
pq.offer(40);
pq.offer(50); 

// System.out.println(pq.poll());
// System.out.println(pq.poll());
// System.out.println(pq.poll());
// System.out.println(pq.poll());
// System.out.println(pq.poll());

// max heap
PriorityQueue<Integer> pq2 = new PriorityQueue<>((a,b)->b-a);
pq2.offer(10);
pq2.offer(30);
pq2.offer(20);
pq2.offer(40);
pq2.offer(50);

System.out.println(pq2.poll());
System.out.println(pq2.poll());
System.out.println(pq2.poll());
System.out.println(pq2.poll());
System.out.println(pq2.poll());
        

    }
}
