class Sub
{
    int a=100,b=20,c;
    void add()
    {
        c=a+b;
        System.out.println("Addition is="+c);
    }
} 
class Sub2 extends Sub
{
    void sub()
    {

    
    c=a-b;
    System.out.println("Subtraction is"+c);
    }
}
class inheri1
{
    public static void main(String[] args) 
    {
      Sub2 S=new Sub2();
      S.add();
      S.sub();  
    }
}

