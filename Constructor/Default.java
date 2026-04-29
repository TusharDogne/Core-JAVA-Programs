class A
{
 A()
  {
    System.out.println("Hello");
  }
 void Show()
   {
     System.out.println("Inside the Function");
  }
}
class Default
{
 public static void main(String[] args)
  {
    A S=new A();
    S.Show();
  }
}  