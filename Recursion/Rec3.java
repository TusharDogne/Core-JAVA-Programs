class Sum
{
 void show(int x,int y)
   {
     if(x>y)
{
return 0 ;
}
else
{
 return x+show(x+1,y);
}
}
class Rec2
{
public static void main(String [] args)
{ 
int sum=show(1,10);
System.out.println("sum of no from 1 to 10 is : "+sum);
}
}