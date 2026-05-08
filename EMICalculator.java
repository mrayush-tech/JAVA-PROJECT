import java.util.Scanner;

public class EMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        System.out.print("Enter Loan Amount: ");
        double P = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        int years = sc.nextInt();

        double R = annualRate / 12 / 100; 
        int N = years * 12; 
       
        double EMI = (P * R * Math.pow(1 + R, N)) / 
                     (Math.pow(1 + R, N) - 1);

    
        System.out.println("Your EMI is: " + EMI);

        sc.close();
    }
}