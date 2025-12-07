import java.util.Scanner;

public class Table_Generator{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        int x=0,n=0;
    
        System.out.println("enter number");
        int a = scan.nextInt();
        int b=a;
    
        while (b!=0)
        {
            x=b%10; // last number lai rakhxa
            n=(n*10)+x; // yesle chai reverseble hunxa
            b=b/10;
            }
    System.out.println(n);    
    }
}