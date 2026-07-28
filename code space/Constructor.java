class Box{
	double length,width,height =-1;

    public Box(double d){
	   this.length = width = height = d;
  }
    public Box(double len,double width,double height){
	   this.length = length;
	   this.width = width;
	   this.height = height;
  }
    void volume(){
	   System.out.println(length*width*height);
  }
}

class Constructor{
	public static void main(String args[]){
		Box obj1 = new Box(9);
		obj1.volume();
		
	    Box obj2 = new Box(4);
		obj2.volume();
		
		Box obj3 = new Box(1,4,6);
		obj3.volume();
			
	}
}