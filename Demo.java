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

class Node{
	int data;
	Node next;
	//Node shenal;
	
	Node(int data){
		this.data=data;
	}
}

class Stack{
	private Node top;
	
	public void push(int data){
		Node n1=new Node(data);
		n1.next=top;
		top=n1;
	}
	
	public void clear(){
		top=null;
	}
	
	public void printStack(){
		System.out.print("[");
		Node temp=top;
		while(temp!=null){
			System.out.print(temp.data+",");
			temp=temp.next;
		}
		System.out.println(isEmpty()?"Empty":"\b]");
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
}

class Demo{
	public static void main(String[] args){
		Stack s1=new Stack();
		s1.printStack();
		System.out.println("Size of the Stack :"+s1.size());
		System.out.println("Stack is Empty :"+s1.isEmpty());
		System.out.println("-----------------------------");
		
		s1.push(100);
		s1.push(200);
		s1.push(300);
		s1.push(400);
		s1.push(500);
		s1.printStack();
		System.out.println("Size of the Stack :"+s1.size());
		System.out.println("Stack is Empty :"+s1.isEmpty());
		System.out.println("-----------------------------");

		s1.clear();
		s1.printStack();
		System.out.println("Size of the Stack :"+s1.size());
		System.out.println("Stack is Empty :"+s1.isEmpty());
	}
}
