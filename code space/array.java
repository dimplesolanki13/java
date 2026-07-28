import java.util.Scanner;
class array{
	public static void main(String args[]){
		int num[] = new int[10];
		Scanner sc = new Scanner(System.in);
		
	    System.out.println("print array :");

		for(int i=0;i<num.length;i++){
			num[i]=sc.nextInt();
			System.out.println(num[i]);
		}

		}
}