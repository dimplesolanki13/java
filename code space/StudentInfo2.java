class StudentInfo2{
	String name;
	String rollno;
	public StudentInfo2(){
		System.out.println("I am A default Constructor");
	}
	public StudentInfo2(String name,String rollno){
		this.name = name;
		this.rollno = rollno;
	}
	public static void main(String args[]){
		StudentInfo2 s1 = new StudentInfo2();
		StudentInfo2 s2 = new StudentInfo2("Dimple","i3");
		
		System.out.println(s1.name);
		System.out.println(s1.rollno);
		System.out.println(s2.name);
		System.out.println(s2.rollno);


	}
}
