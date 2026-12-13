import java.util.Scanner;
public class studentproject{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name=sc.nextLine();
        System.out.println("Enter the Marks:");
        int marks=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter DOB");
        String DOB=sc.nextLine();

        System.out.println("\n---Student Detail---");
        System.out.println("Name:"+name);
        System.out.println("Marks:"+marks);
        System.out.println("DOB:"+DOB);

        if(marks>=40)     
        {
            System.out.println("Result PASS");

        }
        else
        {
            System.out.println("Result FAIL");
        }
    sc.close();
    }

}