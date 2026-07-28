class Method{
	public void Display(String name,String rollno){
		System.out.println(name);
		System.out.println(rollno); 
	}
	public static void main(String agrs[]){
		Method m1=new Method();
		m1.Display("Sindhu","F5");
		m1.Display("Dimple","I3");
	}
}