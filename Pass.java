import java.util.Scanner;
 class Pass {
    public static void main(String[] args)
   {
        
        String Syspass = "password123";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the password:");
        String userPassword = sc.nextLine();

        
        if (userPassword=Syspass) 
        {
            System.out.println("Password is correct");
        } 
       else 
        {
            System.out.println("Incorrect password");
        }

       
    }
}
