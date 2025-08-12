package final_java_Mock;

import java.util.Iterator;
import java.util.PriorityQueue;

public class priorityQue_Using_Comparator {
	
	public static void main(String[] args) {
		
		
		car1 c1 = new car1(1000,"Alto");
		car1 c2 = new car1(900,"swift");
		car1 c3 = new car1(100,"kwid");
		car1 c4 = new car1(2100,"tuv");
		car1 c5 = new car1(1100,"i10");
		
		PriorityQueue<car1> pq = new PriorityQueue<car1>(new shortprice_comparator());
		
		pq.add(c1);
		pq.add(c2);
		pq.add(c3);
		pq.add(c4);
		pq.add(c5);
		
		while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
		
	}

}