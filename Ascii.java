import java.util.Scanner;
public class Ascii
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
char ch; int i;
System.out.print("Enter a character:");
ch=sc.next().charAt(0);
i=(int)ch;
System.out.println("Ascii value= "+i);
}}