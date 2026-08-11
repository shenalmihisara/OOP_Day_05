class Student{
	String id;
	String name;
	int prfMarks;
	int dbmsMarks;
	
	Student(){
		
	}
	
	Student(String id, String name, int prfMarks, int dbmsMarks){
		this.id=id;
		this.name=name;
		this.prfMarks=prfMarks;
		this.dbmsMarks=dbmsMarks;
	}
}

class Demo{
	public static void main(String[] args){
		Student s1;
		s1=new Student("S001","Nimal",78,82);
	}
}
