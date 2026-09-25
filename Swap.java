import java.util.Scanner;
public class Swap
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
int a, b;
System.out.println("Enter two numbers:");
a=sc.nextInt();
b=sc.nextInt();
System.out.println("BEFORE SWAP:\na="+a+"\tb="+b);
a=a+b; b=a-b; a=a-b;
System.out.println("AFTER SWAP:\na="+a+"\tb="+b);
}}
