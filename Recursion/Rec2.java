class A
{
 void show(char x,char y)
   {
     if(x>y)
{
return ;
}
System.out.print(x +", ");
show((char)(x+1),y);
}
}
class Rec2
{
public static void main(String [] args)
{ 
A a=new A();
a.show('A','Z');
}
}