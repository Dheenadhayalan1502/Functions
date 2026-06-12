import java.util.Scanner;
class Function1
{
	void Fib(int num1,int num2)
	{
		int num3;
		for(int i=num1;i<=10;i++)
		{
			num3=num1+num2;
			System.out.print(num3+" ");
			num1=num2;
			num2=num3;
			
		}
		
		
	}
    void Prime(int num1)
	{
		int count=0;
		for(int i=1;i<=num1;i++)
		{
			if(num1%i==0)
			{
				count++;
				
			}
			
		}
		if(count<=2)
		{
		    System.out.println("it is prime number ");
		
	    }
		else
		{
			System.out.println("it is not a prime number ");
		}
	}		
	public static void main(String[]args)
	{
		Scanner sc=new Scanner (System.in);
		Function1 fun=new Function1();
		int option=0;
		while(option!=3)
		{
			System.out.println("================================");
			System.out.println("1.fibnocci series of the number ");
			System.out.println("2.To find num is a  prime number ");
			System.out.println("3.exit");
			System.out.println("================================");
			System.out.print("enter the option : ");
			option=sc.nextInt();
            switch(option)

			{
				case 1:
				{
			        System.out.println("enter num1 below 10 :");
					int num1=sc.nextInt();
					System.out.println("enter num2 below 10:");
					int num2=sc.nextInt();
					fun.Fib(num1,num2);
					break;
					
					
				}
				case 2:
				{
					System.out.print("enter number : ");
					int num1=sc.nextInt();
					fun.Prime(num1);
					break;
					
					
					
				}
				default :
				{
			        System.out.println(" exiting the program ");
					
				}
				
			}				
			
            			
		}
	}
}