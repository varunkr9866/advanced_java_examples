package com.cluster.examples;

import java.util.PriorityQueue;

public class PriorityQueueDemo2 {
		public static void main(String[] args) {
			PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
			pq.offer(190);
			pq.offer(290);
			pq.offer(390);
			pq.offer(490);
			pq.offer(590);
			
			//Will Not Remove First Element
			System.out.println(pq.peek());;
			System.out.println(pq);
			
			
			//Will Remove First Element
			System.out.println(pq.poll());
			System.out.println(pq);
			
			
		}
}
