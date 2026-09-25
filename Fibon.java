import java.util.Scanner;
public class Fibon
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n, a, b, c;
System.out.println("Enter n value:");
n=sc.nextInt();
a=0; b=1;
System.out.println("Fibonacci series:");
for(int i=1; i<=n;i++)
{
System.out.print(a+"\t");
c=a+b;
a=b;
b=c;
}}}