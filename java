
# Printing the largest of four numbers 
package amogh;
import java.util.Scanner;
public class A {
	public static void main(String[]args)
	{
	int a=50;
	int b=100;
	int c=200;
	int d=300;
	int r=(a>b&&a>c&&a>d)?a:(b>a&&b>c&&b>d)?b:(c>a&&c>b&&c>d)?c:d;
	System.out.println(r);

}
}


if condition in Java:
package amogh;
import java.util.Scanner;
public class A {
	public static void main(String[]args)
	{
	System.out.println("Main Method Begins");
	int a=100;
	int b=20;
	if(a>b)
	{
		System.out.println(a+ " is the largest number ");

	}
	System.out.println("Main Method Ends");


}
}


if ladder
package amogh;
public class A {
    public static void main(String[] args) {
        System.out.println("Main Method Begins");

        int a = 100;
        int b = 20;

        if (a > b) {
            System.out.println(a + " is the largest number");
        }

        if (b > a) {
            System.out.println(b + " is the largest number");
        }

        System.out.println("Main Method End");
    }


ATM code written by me:
package amogh;
	import java.util.Scanner;
	public class A 
	{
	    public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
	    int password=12345;
	    int Balance=5000;
	    System.out.println("Enter the user password:");
	    int pass=s.nextInt();
	    {
	    if (password!=12345)
	    {
	     System.out.println("Incorrect Pin:");
	    
	    }
	    if (password==12345)
	    {
	     System.out.println("Transction Initiated Successfully:");
	    }
	    {
	    int withdraw=s.nextInt();
	    {
	      if (withdraw<Balance)
	     {
	    	 System.out.println("Withdrawal Successfull:");
		    }
	     }
	    {
	      else (withdraw>Balance)
	    {
	    	System.out.println("Withdrawal Unsuccessfull:");
	    }
	    }
	    }
	    }
	}
	}



corrected ATM code:
package manish;
import java.util.Scanner;

public class ATM 
{
    public static void main(String[]args) 
		{
			Scanner g=new Scanner(System.in);
			int pass=2005;
			int balance=5000;
			System.out.print("Welcome to the Canara ATM\n");
			System.out.print("Enter the password\n");
			int a=g.nextInt();
			if(a==pass)
			{
				System.out.print("Enter the amount to be tacken\n");
				int b=g.nextInt();
				if(b<balance)
				{
					System.out.print("withdrawl succesfull"+" the remaining amount is :"+(balance-b)+"\n");
				}
				else
				{
					System.out.print("Your balance is low plzz deposite\n");
				}
			}
			else
			 {
				System.out.print(" password is incorrect\n");
			 }
			System.out.print("Thank you");
		}
}




Printing  using while loop in java
package amogh;
public class A {
public static void main(String[]args)
{
int s=1;
int d=5;

while(s<=d)
{
System.out.println(s);
++s;
}
}


}


Reverse Printing using while loop in java:

package amogh;
public class A {
public static void main(String[]args)
{
int s=1;
int d=5;

while(s<=d)
{
System.out.println(d--);

}
}
}



Infinite while loop in java:
package amogh;
public class A {
public static void main(String[]args)
{
int s=1;
int d=5;

while(s<=d)
{
System.out.println(s);

}
}
}




Printing even numbers from 1 to 10 using Java:
package amogh;
public class A {
public static void main(String[]args)
{
int a=1;
int b=10;
while(a<=b)
{
if(a%2==0)
System.out.println(a);
        a++;
}
}
}




Program to print even numbers, sum of even numbers and count of even numbers using java:
package amogh;
public class A {
public static void main(String[]args)
{
int s=1;
int d=10;
int sum=0;
int count=0;
System.out.println(" Even Nos are ");
while(s<=d)
{
if(s%2==0)
{
System.out.println(s+" ");
sum+=s;
count++;
}
s++;
}
System.out.println();
System.out.println("Sum of Even No's:"+sum);
System.out.println("Count of Even No's:"+count);
}
}



Factorial of a Number:
package amogh;
import java.util.Scanner;
public class A {
public static void main(String[]args)
{
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int fact=1;
int num=s.nextInt();
int i=1;
while(i<=num)
{
fact=fact*i;
i++;
}
System.out.println("Factorial of the Number is"+fact);
}
}



Fibonacci series:
// TODO Auto-generated method stub

Scanner s = new Scanner(System.in);
System.out.print("Enter the 1st Number : ");
int a = s.nextInt();
Scanner s1 = new Scanner(System.in);
System.out.print("Enter the 2nd Number : ");
int b = s1.nextInt();

int  i = 1;

while(i <= 10)
{
int c = a + b;
System.out.print(c+" ");
a = b;
b = c;
i++;
}




Break and continue statements in java:
package amogh;
public class A {
public static void main(String[]args)
{

System.out.println("---To Stop the execution---- : ");
 
for (int i=1;i<10;i++)
{
System.out.println(i);
        if(i==5)
        break;
}

System.out.println("---To skip the execution---- : ");
for (int i=1;i<10;i++)
{
if(i==5)
continue;
System.out.println(i);



// No argument method
package amogh;
public class A {
public static void Hai()
{
System.out.println("Hai");

}
    public static void main(String[]args)
    {
System.out.println("Main Method Begins");
 
Hai();
System.out.println("Main Method Ends");

}
}



Parametrised method:
// parametrised method
package amogh;
public class A {
public static void addTwo(int a,int b)
{
  int c=a+b;
  System.out.println(c);
}
public static void main(String[]args)
{
  addTwo(10,20);
}
}


Printing data types(Widening)
package amogh;
 public class A {
public static void main(String[]args)
{
System.out.println("-----Widening------");
char c='a';
int a=c;
double d=a;

System.out.println(c);
System.out.println(a);
System.out.println(d);
 }
 }


System.out.println("----Narrowing----");
double d1=100.1;
int a1=(int)d1;
char c1=(char)a1;
System.out.println(d1);
System.out.println(a1);
System.out.println(c1);
}



Static variable:
//package amogh;
// public class A
// {
// static int a;
// public static void main(String[]args)
// {
// int a=10;
// System.out.println(a);
// }
// }



Execution of program in static block before main:

package amogh;
 public class A
 {
static
{
System.out.println("Static Block-1");
}

public static void main(String[]args)

{
System.out.println("Main Method Begins");

System.out.println("Main Method Ends");

}
 }




package amogh;
 public class A
 {  
static
{
System.out.println("Static Block-1");
}

public static void main(String[]args)

{
System.out.println("Main Method Begins");

System.out.println("Main Method Ends");

}
static
{
System.out.println("Static Block-2");
}
}




Program to store name and mobile number of student in java:
package amogh;
 public class A
 {  
static String Name;
static int MoNo;
public static void main(String[]args)
{
Name="Hero";
MoNo=111;
    System.out.println("Name: "+Name);
    System.out.println("Mobile No: "+MoNo);
    System.out.println("______________");

         Name="Heroin";
         MoNo=222;
    System.out.println("Name: "+Name);
    System.out.println("Mobile No: "+Name);
    System.out.println("______________");
}
 }


Code to print sum of 12345:
package amogh;
import java.util.Scanner;
 public class A
 {

public static int SUM(int num)
{
int sum=0;
while(num>0)
{
int rem=num%10;
sum+=rem;
num/=10;
}
return sum;
}
public static void main(String[]args)
{
int num=12345;
int sum=SUM(num);

if(sum>9)
System.out.println(SUM(sum));
else
System.out.println(SUM(sum));

}
 }


What is method: It is a block of instruction that executes a specific task. It gets executed only when called.
Rules to call a method:
The length and type of a parameter must be same.
It is of two types: Non Argument method and parametrised method
Method calling another method is called as method chaining.
We can call two no argument methods but only with different names but not with same name. Compiler does not allow duplicate methods with same name.
void return type: It specifies nothing
if the type of a method is void it does not return anything.
If the type of a method is not void its mandatory to pass the return statement at end of the block.


Method overloading: Creating more than one method with the same name but different parameters. May be different in length or type.


Object Oriented Programming system(OOPS):
Involves Encapsulation, polymorphism, abstraction and inheritance


Types: Static, non static and constructor. Static is an optional modifier and a keyword. Any member which is prefixed with a keyword called static is called as static member.
Static members reference will get stored in class static area.




Widening: Convertion of lower range data types to higher range data types. Done by the compiler and no data loss.

Narrowing: Converts higher range data type to lower range data type. Not done by compiler. Some data loss occurs. programmer has to inform the controller explicitly.

static method: Method which is prefixed with the keyword static

static block: Block which is prefixed only with the keyword static. only block which executes before main block. If we have n number of static blocks all the block gets executed in the before main method call only, in the order of top to bottom.


why use static: It hold single memory allocation. In static there is no use of object.




Scanner s=new Scanner(System.in);
System.out.println("Enter a Number:");
int Num=s.nextInt();
int sum=0;
int result=Num%10;
int rem=Num/10;
rem+=result;
sum+=rem;
System.out.println("No is:"+rem);
}

Regards,
Amogh

