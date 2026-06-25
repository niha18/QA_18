package Day3;

public class OperatorsDemo 
{

	public static void main(String[] args) 
	{
		//1.Arithmetic Operators +,-,*,/,%
		
		int a=10, b=22;
		
		System.out.println("The sum of a&b is:"+(a+b));
		System.out.println("The subtraction of a&b is:"+(b-a));
		System.out.println("The division of a&b is:"+(b/a));
		System.out.println("The multiplication of a&b is:"+(b*a));
		System.out.println("The modular division of a&b is:"+(b%a));
		
		//2.Relational/Comparison Operators >, >=, <, <=, !=, ==
		//returns a boolean value-true or false(between two variables any kind of data types)
		System.out.println(a>b);//false
		System.out.println(a>=b);//false
		System.out.println(a<=b);//true
		a=22;
		System.out.println(a>=b);//true
		System.out.println(a<=b);//true
		System.out.println(a!=b);//false
		System.out.println(a==b);//true
		boolean res=a>b;
		System.out.println(res);//false
		
		
		//3.Logical operators &&,||,!
		//returns a boolean value-true or false(only boolean variables)
		
		boolean x=true, y=false;
		System.out.println(x && y);//false
		System.out.println(x || y);//true
		System.out.println(!x);//false
		System.out.println(!y);//true
		
		boolean b1=10>20;//with logical operators in boolean variables
		System.out.println(b1);//false
		boolean b2=20>10;
		System.out.println(b2);//true
		System.out.println(b1 && b2);//false
		System.out.println(b1 || b2);//true
		
		System.out.println((10<20) && (20>10));//true (combination of relational and logical operators)
		
		//
	}

}
