class Encap{
	private String name;
	private int marks;
	
	public String getName(){
		return name;
	}
	public int getMarks(){
		return marks;
	}
	public void setName(String name){
		this.name =name;
	}
	public void setMarks(int marks){
		if(marks >=0 && marks <=0){
			this.marks =marks;
		}
		else{
			System.out.println("Invalid marks");
		}
	}	
}
public class Encap2{
	public static void main(String args[]){
		Encap obj = new Encap();
		obj.setName("Dimple");
		obj.setMarks(13);
		
		System.out.println(obj.getName());
		System.out.println(obj.getMarks());
	}
}