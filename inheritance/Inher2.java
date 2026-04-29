import java.util.Scanner;
class A 
{
    int add,sub;
    void math(int x,int y)
    {
       add = x + y;
       sub = x - y;
       System.out.println("Addition is " + add);
       System.out.println("Subraction is " + sub); 
    }
}
class B extends A 
{
    int Multi,Division;
    void math1(int x,int y)
    {
        Multi=x*y;
        Division=x/y;
       System.out.println(" Addition is " + add);
       System.out.println(" Subraction is " + sub);
       System.out.println(" Multiplication  is " + Multi );
       System.out.println(" Division is " + Division);
    }
}
class Inher2
{
    public static void main(String[] args) 
    {
    int x,y;
    Scanner sc = new Scanner(System.in);
    System.out.println(" Enter your  1st arguments");
    x=sc.nextInt();
    System.out.println(" first argument is "+x);
    System.out.println(" Enter your  2nd arguments");
    y=sc.nextInt();
    System.out.println(" Second argument is "+y);    
     B b1=new B();
     b1.math(x,y);
     b1.math1(x,y);
    }
}
