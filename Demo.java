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

class Node{
	int data;
	Node next;
	//Node shenal;
	
	Node(int data){
		this.data=data;
	}
}

class Demo{
	public static void main(String[] args){
		Node n1=new Node(100);
		n1.next=new Node(200);
		n1.next.next=new Node(300);
		n1.next.next.next=new Node(400);
		n1.next.next.next.next=new Node(500);
		
		Node s1;
		s1=n1.next;
		
		System.out.print("[");
		
		while(s1!=null){
			System.out.print(s1.data+",");
			s1=s1.next;
		}
		System.out.print("\b]");
		
		System.out.println("[");
		
		while(n1!=null){
			System.out.print(n1.data+",");
			n1=n1.next;
		}
		System.out.print("\b]");
	}
}
