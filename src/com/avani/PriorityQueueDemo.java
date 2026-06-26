package com.avani;
//does  not support fifo
import java.util.PriorityQueue;

public class PriorityQueueDemo {
	public static void main(String[] args) {
		PriorityQueue<Integer> pQueue=new PriorityQueue<Integer>();
		pQueue.add(23);
		pQueue.add(12);
		pQueue.add(56);
		pQueue.add(45);
		pQueue.add(30);
		System.out.println(pQueue);//random placement
	}
}
