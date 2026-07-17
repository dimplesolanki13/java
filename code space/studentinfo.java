public class studentinfo{
	String name;
    String rollno;
    static int roomno = 2318;
    static String clas ="CSM";

	public static void main(String agrs[]){
		studentinfo s1 = new studentinfo();
		s1.name = "Dimple";
		s1.rollno = "I3";
		s1.display();
		
		studentinfo s2 = new studentinfo();
        s2.name = "Nandini";
		s2.rollno = "F2";
		s2.display();
		
	}
	void display(){
		System.out.println("Student name is "+name);
		System.out.println("Student rollno is "+rollno);
		System.out.println("Roomno is "+roomno);
		System.out.println("Class is "+clas);
		
	}
}