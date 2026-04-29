package demo2;
import demo.Public1;
class Public2
{
    void cube(int y)
    {
System.out.println("cube = "+(y*y*y));
    }
    public static void main(String[] args)
    {
        int a=7;
        Public2 p2 =new Public2();
        Public1 p1 =new Public1();
        p1.show();
        p1.sqr(a);
        p2.cube(a); 
    }
}