import java.util.Scanner;

public class EliteSACCO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("================================================");
        System.out.println("   ELITE SACCO - TEACHERS INVESTMENT SYSTEM");
        System.out.println("         Elite High School, Entebbe");
        System.out.println("================================================");
        
        // Display program information
        System.out.println("\nINVESTMENT DETAILS:");
        System.out.println("• Interest Rate: 5% per period");
        System.out.println("• Minimum Investment Period: 1 period");
        System.out.println("================================================");
        
        // Get number of teachers
        System.out.print("\nEnter number of teachers: ");
        int numberOfTeachers = scanner.nextInt();
        
        // Validate input
        if (numberOfTeachers <= 0) {
            System.out.println("Error: Number of teachers must be greater than 0!");
            scanner.close();
            return;
        }
        
        // Get investment period
        System.out.print("Enter investment period (in periods): ");
        int investmentPeriod = scanner.nextInt();
        
        if (investmentPeriod <= 0) {
            System.out.println("Error: Investment period must be greater than 0!");
            scanner.close();
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("METHOD 1: USING FOR LOOP");
        System.out.println("=".repeat(60));
        calculateWithForLoop(numberOfTeachers, investmentPeriod, scanner);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("METHOD 2: USING WHILE LOOP");
        System.out.println("=".repeat(60));
        calculateWithWhileLoop(numberOfTeachers, investmentPeriod, scanner);
        
        scanner.close();
    }
    
    // (i) Implementation using FOR LOOP
    public static void calculateWithForLoop(int numberOfTeachers, int investmentPeriod, Scanner scanner) {
        final double INTEREST_RATE = 0.05; // 5% interest rate
        
        System.out.println("\n--- FOR LOOP IMPLEMENTATION ---");
        System.out.println("Processing " + numberOfTeachers + " teachers...\n");
        
        // Array to store principal amounts
        double[] principalAmounts = new double[numberOfTeachers];
        double[] finalAmounts = new double[numberOfTeachers];
        
        // Input principal amounts using for loop
        for (int i = 0; i < numberOfTeachers; i++) {
            System.out.print("Enter principal amount for Teacher " + (i + 1) + ": UGX ");
            principalAmounts[i] = scanner.nextDouble();
            
            // Validate principal amount
            if (principalAmounts[i] < 0) {
                System.out.println("Error: Principal amount cannot be negative!");
                i--; // Retry this input
                continue;
            }
            
            // Calculate final amount with compound interest
            // Formula: A = P(1 + r)^t
            finalAmounts[i] = principalAmounts[i] * Math.pow(1 + INTEREST_RATE, investmentPeriod);
        }
        
        // Display results using for loop
        System.out.println("\n--- INVESTMENT RESULTS (FOR LOOP) ---");
        System.out.println("Teacher No. | Principal (UGX) | Final Amount (UGX) | Interest Earned (UGX)");
        System.out.println("------------|-----------------|---------------------|---------------------");
        
        double totalPrincipal = 0;
        double totalFinal = 0;
        double totalInterest = 0;
        
        for (int i = 0; i < numberOfTeachers; i++) {
            double interestEarned = finalAmounts[i] - principalAmounts[i];
            
            System.out.printf("%-11d | %-15.2f | %-19.2f | %-19.2f%n",
                (i + 1), principalAmounts[i], finalAmounts[i], interestEarned);
            
            totalPrincipal += principalAmounts[i];
            totalFinal += finalAmounts[i];
            totalInterest += interestEarned;
        }
        
        System.out.println("------------|-----------------|---------------------|---------------------");
        System.out.printf("%-11s | %-15.2f | %-19.2f | %-19.2f%n",
            "TOTAL", totalPrincipal, totalFinal, totalInterest);
        
        // Display summary
        System.out.println("\n📊 INVESTMENT SUMMARY (FOR LOOP):");
        System.out.println("• Number of Teachers: " + numberOfTeachers);
        System.out.println("• Investment Period: " + investmentPeriod + " periods");
        System.out.println("• Interest Rate: 5% per period");
        System.out.println("• Total Principal: UGX " + String.format("%,.2f", totalPrincipal));
        System.out.println("• Total Interest Earned: UGX " + String.format("%,.2f", totalInterest));
        System.out.println("• Total Final Amount: UGX " + String.format("%,.2f", totalFinal));
    }
    
    // (ii) Implementation using WHILE LOOP
    public static void calculateWithWhileLoop(int numberOfTeachers, int investmentPeriod, Scanner scanner) {
        final double INTEREST_RATE = 0.05; // 5% interest rate
        
        System.out.println("\n--- WHILE LOOP IMPLEMENTATION ---");
        System.out.println("Processing " + numberOfTeachers + " teachers...\n");
        
        // Array to store principal amounts
        double[] principalAmounts = new double[numberOfTeachers];
        double[] finalAmounts = new double[numberOfTeachers];
        
        // Input principal amounts using while loop
        int count = 0;
        while (count < numberOfTeachers) {
            System.out.print("Enter principal amount for Teacher " + (count + 1) + ": UGX ");
            double principal = scanner.nextDouble();
            
            // Validate principal amount
            if (principal < 0) {
                System.out.println("Error: Principal amount cannot be negative!");
                continue; // Retry this input
            }
            
            principalAmounts[count] = principal;
            
            // Calculate final amount with compound interest
            // Formula: A = P(1 + r)^t
            finalAmounts[count] = principal * Math.pow(1 + INTEREST_RATE, investmentPeriod);
            
            count++; // Move to next teacher
        }
        
        // Display results using while loop
        System.out.println("\n--- INVESTMENT RESULTS (WHILE LOOP) ---");
        System.out.println("Teacher No. | Principal (UGX) | Final Amount (UGX) | Interest Earned (UGX)");
        System.out.println("------------|-----------------|---------------------|---------------------");
        
        double totalPrincipal = 0;
        double totalFinal = 0;
        double totalInterest = 0;
        int displayCount = 0;
        
        while (displayCount < numberOfTeachers) {
            double interestEarned = finalAmounts[displayCount] - principalAmounts[displayCount];
            
            System.out.printf("%-11d | %-15.2f | %-19.2f | %-19.2f%n",
                (displayCount + 1), principalAmounts[displayCount], 
                finalAmounts[displayCount], interestEarned);
            
            totalPrincipal += principalAmounts[displayCount];
            totalFinal += finalAmounts[displayCount];
            totalInterest += interestEarned;
            
            displayCount++;
        }
        
        System.out.println("------------|-----------------|---------------------|---------------------");
        System.out.printf("%-11s | %-15.2f | %-19.2f | %-19.2f%n",
            "TOTAL", totalPrincipal, totalFinal, totalInterest);
        
        // Display summary
        System.out.println("\n📊 INVESTMENT SUMMARY (WHILE LOOP):");
        System.out.println("• Number of Teachers: " + numberOfTeachers);
        System.out.println("• Investment Period: " + investmentPeriod + " periods");
        System.out.println("• Interest Rate: 5% per period");
        System.out.println("• Total Principal: UGX " + String.format("%,.2f", totalPrincipal));
        System.out.println("• Total Interest Earned: UGX " + String.format("%,.2f", totalInterest));
        System.out.println("• Total Final Amount: UGX " + String.format("%,.2f", totalFinal));
        
        // Additional analysis
        System.out.println("\n💡 INTEREST ANALYSIS:");
        System.out.println("The investment grows using compound interest formula:");
        System.out.println("A = P(1 + r)^t");
        System.out.println("Where:");
        System.out.println("A = Final Amount");
        System.out.println("P = Principal Amount");
        System.out.println("r = Interest Rate (5% = 0.05)");
        System.out.println("t = Investment Period (" + investmentPeriod + " periods)");
    }
}