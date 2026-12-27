import java.util.InputMismatchException;
import java.util.Scanner;

public class CommissionPercentage {
    static double findCommissionPercent(double principalAmount, double commissionAmount) {
        if (principalAmount <= 0) {
            throw new IllegalArgumentException("Principal Amount cannot be zero and negative but was %s".formatted(principalAmount));
        } else if (commissionAmount < 0) {
            throw new IllegalArgumentException("Commission amount cannot be negative but was %s".formatted(commissionAmount));
        } else if (commissionAmount >= principalAmount) {
            throw new IllegalArgumentException("Commission amount must less and not equal to principal amount but was %s".formatted(commissionAmount));
        }
        return commissionAmount / principalAmount * 100;
    }

    public static void main(String args[]) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("Please enter the principal amount:");
            double principalAmt = in.nextDouble();
            System.out.println("Please enter the commission amount:");
            double commissionAmt = in.nextDouble();
            if (!Double.isFinite(principalAmt)) {
                throw new IllegalArgumentException("Principal Amount must be finite number, but was %s".formatted(principalAmt));
            } else if (!Double.isFinite(commissionAmt)) {
                throw new IllegalArgumentException("Commission Amount must be finite number, but was %s".formatted(commissionAmt));
            } else {
                double commissionPercentage = findCommissionPercent(principalAmt, commissionAmt);
                System.out.printf("Commission percentage is %.2f", commissionPercentage);
            }

        } catch (InputMismatchException e) {
            System.out.println("Please enter the relevant input.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
