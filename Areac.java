//  Finding area of Circle taking input//
import java.util.Scanner;
class AreaC
{
public static void main(String args[])
{
int r;
double pi=3.14, ar;
Scanner sc = new Scanner(System.in);
System.out.println("Enter the radius");
r = sc.nextInt();
ar=pi*r*r;
System.out.println("AREA is :"+ar);
}
}