import java.util.Scanner;
 class Friend 
   {
    public static void main(String[] args)
      {
        String friends[] = new String[5]; 
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the names of your 5 friends:");
        for (int i = 0; i < 5; i++) 
       {
            System.out.print("Friend " + (i + 1) + ": ");
            friends[i] = sc.nextLine();
        }

        System.out.println("Your friends list:");
        for (int i = 0; i < 5; i++) 
        {
            System.out.println((i + 1) + ". " + friends[i]);
  }
 }
}
}
