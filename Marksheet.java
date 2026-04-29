import java.util.Scanner;
class Marksheet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter marks for Maths:");
        int maths = scanner.nextInt();
        
        System.out.println("Enter marks for Hindi:");
        int hindi = scanner.nextInt();
        
        System.out.println("Enter marks for English:");
        int english = scanner.nextInt();
        
        System.out.println("Enter marks for Physics:");
        int physics = scanner.nextInt();
        
        System.out.println("Enter marks for Chemistry:");
        int chemistry = scanner.nextInt();
        
        int totalMarks = maths + hindi + english + physics + chemistry;
     
        float percentage = ((totalMarks * 100) / 500);    
        
        System.out.println("Maths: " + maths);
        System.out.println("Hindi: " + hindi);
        System.out.println("English: " + english);
        System.out.println("Physics: " + physics);
        System.out.println("Chemistry: " + chemistry);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        
            if (percentage >= 90) 
              {
            System.out.println("Division: First");
              }
             else if (percentage >= 80)                
          {
            System.out.println("Division: Second");
          }
             else if (percentage >= 70) 
        {
                 System.out.println("Division: Third");
        } 
             else if (percentage >= 40)
        {
            System.out.println("Division: Pass");
        }
           else
           {
            System.out.println("Division: Fail");
            }
    }
}
