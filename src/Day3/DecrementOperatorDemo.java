package Day3;

public class DecrementOperatorDemo {

	public static void main(String[] args) 
	{
		int a1=10;
		a1=a1-1;
		System.out.println(a1);//9
		
		int a=10;
		int res=a--;//post decrement
		System.out.println(res);//10
		System.out.println(a);//9
		
		int b=20;
		int res1= --b;//pre-increment
		System.out.println(res1);//19
		System.out.println(b);//19

	}

}
