import java.util.Scanner;
class Get
{ int a,b;
    void A()
    {
        System.out.println("Enter two numbers");
        Scanner sc = new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
    }
}
class Get1 extends Get
{
   int sum=0;
   void A1()
   {
    sum=a+b;
    System.out.println("Sum is "+sum);  
 }
}
class Get2 extends Get
{
    int sub;
    void A3()
    {
        sub=a-b;
        System.out.println("Sub is"+sub);
    }
}
class Hierarchical 
{
    public static void  main(String[] args)
        {
            Get1 H2=new Get1();
            Get2 H3=new Get2();
            H2.A1();
            
        }
        
}