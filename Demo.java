/*class Marks{
	int prfMarks;
	int dbmsMarks;
	
	Marks(int prfMarks, int dbmsMarks){
		this.prfMarks=prfMarks;
		this.dbmsMarks=dbmsMarks;
	}
}

class Student{
	String id;
	String name;
	Marks studentMarks;
	
	Student(){
		
	}
	
	Student(String id, String name, Marks marks){
		this.id=id;
		this.name=name;
		this.studentMarks=marks;
	}
}

class Demo{
	public static void main(String[] args){
		Student s1;
		s1=new Student("S001","Nimal",new Marks(78,82));
	}
}*/

/*class Node{
	int data;
	Node next;
	//Node shenal;
	
	Node(int data){
		this.data=data;
	}
}

class Demo{
	public static void printData(Node n1){
		System.out.print("[");
		while(n1!=null){
			System.out.print(n1.data+",");
			n1=n1.next;
		}
		System.out.println("\b\b]");
	}
	
	public static void main(String[] args){
		Node n1=new Node(100);
		n1.next=new Node(200);
		n1.next.next=new Node(300);
		n1.next.next.next=new Node(400);
		n1.next.next.next.next=new Node(500);
		
		printData(n1);
		printData(n1);
	}
}*/

/*class Node{
	int data;
	Node next;
	//Node shenal;
	
	Node(int data){
		this.data=data;
	}
}

class Demo{
	public static void printData(Node n1){
		System.out.print("[");
		while(n1!=null){
			System.out.print(n1.data+",");
			n1=n1.next;
		}
		System.out.println("\b]");
	}
	
	public static void main(String[] args){
		Node top=null;
		
		Node n1=new Node(100);
		n1.next=top;
		top=n1;
		printData(top);
		
		n1=new Node(200);
		n1.next=top;
		top=n1;
		printData(top);
		
		n1=new Node(300);
		n1.next=top;
		top=n1;
		printData(top);
		
		n1=new Node(400);
		n1.next=top;
		top=n1;
		printData(top);
		
		top=n1.next;
		printData(top);
	}
}*/

import java.util.*;
class Node{
	int data;
	Node next;
	Node(int data){this.data=data;}
}
class Stack{
	private Node top;
	public void push(int data){
		Node n1=new Node(data);
		n1.next=top;
		top=n1;
		
	}
	public void pop(){
		if(top!=null){
			top=top.next;
		}
	}
	public void printStack(){
		System.out.print("[");
		Node temp=top;
		while(temp!=null){
			System.out.print(temp.data+", ");
			temp=temp.next;
		}
		System.out.println(isEmpty() ?"empty]":"\b\b]");
	}
	public int size(){
		Node temp=top;
		int count=0;
		while(temp!=null){
			count++;
			temp=temp.next;
		}
		return count;
	}
	public boolean isEmpty(){
		return top==null;
	}
	public void clear(){
		top=null;
	}
	public int search(int data){
		Node temp=top;
		int index=0;
		while(temp!=null){
			if(temp.data==data){
				return index;
			}
			index++;
			temp=temp.next;
		}
		return -1;
	}
	public int[] toArray(){
		int[] tempDataArray=new int[size()];
		Node temp=top;
		for (int i = 0; i < tempDataArray.length; i++)	{
			tempDataArray[i]=temp.data;
			temp=temp.next;
		}
		return tempDataArray;
	}
}
class Demo{
	public static void main(String args[]){
		Stack s1=new Stack();
		s1.push(100);
		s1.push(200);
		s1.push(300);
		s1.push(400);
		s1.push(500);
		s1.printStack(); //[500, 400, 300, 200, 100]
		
		int[] dataArray=s1.toArray();
		System.out.println(Arrays.toString(dataArray));//[500, 400, 300, 200, 100]
	}
}

