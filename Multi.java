import java.util.Scanner;
class SubM
{
   int a,b,sum,sub,mul,div,fac=1,i,x;
     Scanner sc = new Scanner(System.in);
    void math()
      {
          System.out.println("Enter values of A and B =");
          a=sc.nextInt();
          b=sc.nextInt();
          sum=a+b;
          sub=a-b;
          mul=a*b;
          div=a%b;
          System.out.println("Sum of a and b is "+sum);
          System.out.println("Subtraction of a and b is "+sub);
          System.out.println("Multiplication of a and b is "+mul);
          System.out.println("Division of a and b is "+div);

      }
     void Ifelse()
         {
           if(a>20&&b>20)
            {
             System.out.println("Sum is :"+sum);
              }
            else
           {    
          System.out.println("Sub is :"+sub);  
             }
          }
      void loop(int x)
         {
            for(i=1;i<=x;i++)
              fac*=i;
            System.out.println("factorial of given argument is :"+fac);
          }
}
class Multi
{
 public static void main(String[] args)
    {
      SubM S = new SubM();
       
       S.math();
       S.Ifelse();
       S.loop(5);
     }
} 