import java.util.Scanner;
public class conversion{
	public static void main(String args[]){
		
    Scanner sc=new Scanner(System.in);	

    double pound =sc.nextInt();

    double kgs = pound * 0.454;
		
    System.out.println("Conversion of pound to kgs= "+ kgs+"kgs");
	}
}
