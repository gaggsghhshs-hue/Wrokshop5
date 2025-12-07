import java.util.Scanner;

public class FixedDepositNIB
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String choice = "yes";

        while(choice.equals("yes"))
        {
            System.out.print("Enter deposit amount (min Rs1000): ");
            double p = sc.nextDouble();

            if(p < 1000)
            {
                System.out.println("Minimum deposit is Rs1000");
                break;
            }

            System.out.print("yaha barsa rakhnus (max 5): ");
            int years = sc.nextInt();

            if(years > 5)
            {
                System.out.println("yeti barsa samma matra : 5 years");
                break;
            }

            System.out.print("aafno chayeko rate halnus (8 - 12): ");
            double r = sc.nextDouble();

            double fee = p * 0.005; 
            double principal = p - fee;

            int n = years * 12; 
            double amount = principal * Math.pow((1 + (r/100)/12), n);

            System.out.println("Processing Fee: Rs." + fee);
            System.out.println("Maturity Amount: Rs." + amount);

            System.out.print("Do you want to calculate again? (yes/no): ");
            choice = sc.next();
        }
    }
}
