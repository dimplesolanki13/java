class Method2{
	public void myMethod(int m){
		int n;
		m =20;
		n =m;
	}
	public static void main(String args[]){
		int n =10;
		Method2 obj =new Method2();
		obj.myMethod(n);
		System.out.println(n)
	}
}