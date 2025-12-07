
import java.util.Scanner;
public class multiplicationtable
{
     public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

            System.out.println("number rakhnus yesma");
            int a = scan.nextInt();
            
            for(int i=1;i<=10;i++)
            {System.out.println(a+" X "+i+" = "+(a*i));}

    }
}
