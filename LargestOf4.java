import java.util.Scanner;

public class LargestOf4 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int c=scan.nextInt();
		int d=scan.nextInt();
		
		int l1= a>b ? a: b;
		int l2 =c>d? c: d;
		int result=l1>l2 ? l1 : l2 ;
		
		System.out.println(result);
		
		
		
	}

}