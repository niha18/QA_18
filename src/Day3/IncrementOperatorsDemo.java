package Day3;

public class IncrementOperatorsDemo {

	public static void main(String[] args) 
	{
		//++ is called increment operator
		/*int a=10;
		System.out.println(a);//10
		
		a=a+1;
		System.out.println(a);//11
		
		a++;
		System.out.println(a);//12
		*/
		
		//case2 -post increment 
		
		int a=10;
		int res=a++;//after assignment then increment will happen //post increment 
		System.out.println(res);//10 
		System.out.println(a);//11
		
		//case3 
		int a1=10;
		int res1=++a1;//pre increment
		System.out.println(res1);//11
		System.out.println(a1);//11
	}

}
