class Marks{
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
}
