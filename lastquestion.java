import java.util.Scanner;

public class lastquestion
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String choice = "yes";

        while(choice.equals("yes"))
        {

            System.out.print("Enter Principal (Rs.): ");
            double Principle = sc.nextDouble();

            System.out.print("Enter Annual Rate (%): ");
            double AnnualRate = sc.nextDouble();

            System.out.print("Enter Years: ");
            int years = sc.nextInt();

          
            double MonthlyRate = (AnnualRate / 100) / 12;
            int months = years * 12;

            double A = Principle * Math.pow(1 + MonthlyRate, months); 

            double feeRate = 0.005;
            double fee = A * feeRate;

            double FinalAmount = A - fee;

            
            System.out.println("\n----- FD Details -----");
            System.out.println("Principal: Rs." + Principle);
            System.out.println("Annual Rate: " + AnnualRate + "%");
            System.out.println("Monthly Rate: " + MonthlyRate);
            System.out.println("Time: " + years + " years");
            System.out.println("Total Months: " + months);
            System.out.println("Maturity Amount (A): Rs." + A);
            System.out.println("Processing Fee: Rs." + fee);
            System.out.println("Final Amount: Rs." + FinalAmount);

            
            System.out.print("\nDo you want to calculate again? (yes/no): ");
            choice = sc.next();
        }
    }
}
