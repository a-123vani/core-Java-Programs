package com.avani;

import java.nio.channels.Pipe.SourceChannel;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Vector;


public class CollectionFramworkTask {
	public static void main(String[] args) {
//		ArrayList<String> citieStrings=new ArrayList<String>();
//		citieStrings.add("Mumbai");
//		citieStrings.add("Delhi");
//		citieStrings.add("Chennai");
//		System.out.println(citieStrings);
//		System.out.println("Number of cities:"+citieStrings.size());
		
		
//		ArrayList<Integer> marks=new ArrayList<Integer>();
//		marks.add(45);
//		marks.add(78);
//		marks.add(55);
//		marks.add(88);
//		marks.add(64	);
//		System.out.println(marks);
//		marks.set(3, 89);
//		System.out.println("Updated list:"+marks);
		
//		LinkedList<String> trainstationLinkedList=new LinkedList<String>();
//		trainstationLinkedList.add("Station1");
//		trainstationLinkedList.add("Station2");
//		trainstationLinkedList.add("Station3");
//		trainstationLinkedList.add("Station4");
//		trainstationLinkedList.add("Station5");
//		System.out.println(trainstationLinkedList);
//		trainstationLinkedList.remove();
//		System.out.println("Updated List:"+trainstationLinkedList);
		
//		LinkedList<String> mobilebrandLinkedList=new LinkedList<String>();
//		mobilebrandLinkedList.add("brand1");
//		mobilebrandLinkedList.add("brand2");
//		mobilebrandLinkedList.add("brand3");
//		mobilebrandLinkedList.add("brand4");
//		System.out.println("First brand:"+mobilebrandLinkedList.peekFirst());
//		System.out.println("Second brand:"+mobilebrandLinkedList.getLast());
//		System.out.println("Complete list:"+mobilebrandLinkedList);
		
//		Vector<String> movieStrings=new Vector<String>();
//		movieStrings.add("movie1");
//		movieStrings.add("movie2");
//		movieStrings.add("movie3");
//		movieStrings.add("movie4");
//		movieStrings.add("movie5");
//		System.out.println(movieStrings);
//		movieStrings.setElementAt("MOVIE", 1);
//		System.out.println("Updated movie list:"+movieStrings);
		
//		Vector<String> employes=new Vector<String>();
//		employes.add("employee1");
//		employes.add("employee2");
//		employes.add("employee3");
//		employes.add("employee4");
//		employes.add("employee5");
//		System.out.println(employes);
//		System.out.println(employes.contains("EMPLOYEE"));
//		System.out.println(employes.contains("employee1"));
		
		
//		Stack<String> browserStack=new Stack<String>();
//		browserStack.add("github");
//		browserStack.add("chatGpt");
//		browserStack.add("claude");
//		browserStack.add("netflix");
//		browserStack.add("youtube");
//		System.out.println(browserStack);
//		System.out.println("Current website:"+browserStack.peek());
//		System.out.println("Removed last visited website :"+browserStack.pop());
//		System.out.println("UPdated:"+browserStack);
		
//		Stack<String> Plates=new Stack<String>();
//		Plates.add("plt1");
//		Plates.add("plt2");
//		Plates.add("plt3");
//		Plates.add("plt4");
//		Plates.add("plt5");
//		System.out.println(Plates);
//		System.out.println("Removed last 2 plates :");
//		Plates.removeLast();
//		Plates.removeLast();
//		System.out.println("UPdated:"+Plates);
		
//		Queue<String> customerStrings=new LinkedList<String>();
//		customerStrings.add("customer1");
//		customerStrings.offer("customer2");
//		customerStrings.add("customer3");
//		customerStrings.add("customer4");
//		customerStrings.add("customer5");
//		System.out.println("First customer:"+customerStrings.peek());
//		customerStrings.poll();
//		System.out.println("Removed first customer");
//		System.out.println("Updated list:"+customerStrings);
		
		Queue<String> passangerList=new LinkedList<String>();
		passangerList.add("customer1");
		passangerList.offer("customer2");
		passangerList.add("customer3");
		passangerList.add("customer4");
		passangerList.add("customer5");
		System.out.println("Total no. of passangers:"+passangerList.size());
		passangerList.remove();
//		passangerList.remove("customer3");
//		passangerList.poll();
		System.out.println("Updated list:"+passangerList);
	}
}
