
import java.util.Scanner;
public class calculatorQ7
{
   public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String c = "yes";
        while (c.equals("yes"))
        {

            System.out.println("a ko lage yeuta number rakhnus");
            int a = scan.nextInt();

            System.out.println("b ko lage yeuta number rakhnus");
            int b = scan.nextInt();

            System.out.println("Xannu hos :");
            System.out.println("1 for a + b");
            System.out.println("2 for a - b");
            System.out.println("3 for  a * b");
            System.out.println("4 for a / b");
            int choice = scan.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("a+b ="+(a+b));
                    break;

                case 2:
                    System.out.println("a-b ="+(a-b));
                    break;

                case 3:
                    System.out.println("a*b= "+(a*b));
                    break;

                case 4:
                    if (b != 0)
                        System.out.println("a/b ="+(a/b));
                    else
                        System.out.println(" sunyaa le divide hunna!");
                    break;

                default:
                    System.out.println("xanaut  milena");
            }

            scan.nextLine(); 

            System.out.println("do you want to continue?");
            c = scan.nextLine();
        }

        System.out.println("Dhanyawad");
    }
}
