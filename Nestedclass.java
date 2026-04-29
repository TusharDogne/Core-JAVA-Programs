class Task
 {
    int a = 5; 

    void check() {
        System.out.println("Tushar Dogne");
    }

    class Loop {
        void Table()
        {
            for (int i = 1; i <= 10; i++)
             {
                System.out.println(a + " * " + i + " = " + (a * i));
            }
        }

        void Factorial() 
        {
            int factorial = 1;
            for (int i = 1; i <= a; i++) 
            {
                factorial *= i;
            }
            System.out.println("Factorial of " + a + " is: " + factorial);
        }
    }
    static class Decision
     {
        static void EO(int num)
         {
            if (num % 2 == 0) {
                System.out.println(num + " is even.");
            } else {
                System.out.println(num + " is odd.");
            }
        }
    }
class Nestedclass
{
    public static void main(String[] args) 
    {
        Task t1 = new Task();
        t1.check();
        Task.Loop l1 = t1.new Loop();
        l1.Table();
        l1.Factorial();

        Decision.EO(t1.a);
    }
}
}

