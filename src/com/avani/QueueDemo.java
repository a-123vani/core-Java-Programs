package com.avani;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String[] args) {
		Queue<String> queue=new LinkedList<String>();
		queue.offer("ajdc");
		queue.add("vnskdl");
		queue.add("gia");
		queue.add("vkj");
		
		System.out.println(queue);
	}
}
