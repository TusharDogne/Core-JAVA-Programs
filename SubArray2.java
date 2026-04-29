import java.util.Scanner;
 class SubArray2 
   {
    public static void main(String[] args) 
      {
        int a[] = new int[5];
        int b[] = new int[5];
        int c[]= new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements for array a[]:");
        for (int i = 0; i < 5; i++) 
      {
            System.out.print("Enter element " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }

        System.out.println("Enter elements for array b[]:");
        for (int i = 0; i < 5; i++) 
       {
            System.out.print("\n Enter element " + (i + 1) + ": ");
            b[i] = sc.nextInt();
        }

        System.out.println("Elements of array a[]:");
        for (int i = 0; i < 5; i++)
       {
            System.out.println("a[" + i + "] = " + a[i]);
        }

        System.out.println("Elements of array b[]:");
        for (int i = 0; i < 5; i++) {
            System.out.println("b[" + i + "] = " + b[i]);
        }
           for (int i = 0; i < 5; i++) {
            c[i] = a[i] - b[i];
        }

        System.out.println("Result of subtracting array b[] from array a[]:");
        for (int i = 0; i < 5; i++) {
            System.out.println("a[" + i + "] - b[" + i + "] = " + c[i]);
        }
        int max = c[0];
        int place = 0;
        for (int i = 1; i < 5; i++)
           {
            if (c[i] > max)
           {
                max = c[i];
                place = i;
            }
        }
        System.out.println("\nMaximum no is " + max + " at position " + place);
    }
}
    

