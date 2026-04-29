//swapping of 2 vales//
import java.util.Scanner;
public class Swap
{
public static void main(String args[])
{
int a,b,c;
Scanner sc = new Scanner(System.in);
System.out.println("enter the vales of a and b :");
a = sc.nextInt();
b= sc.nextInt();
//swapping ka concept//
c=a;
a=b;
b=c;
System.out.println("After Swapping: A :"+a);
System.out.println("After Swapping B: "+b);

}
}