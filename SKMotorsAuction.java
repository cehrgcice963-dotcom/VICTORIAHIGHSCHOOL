import java.util.Scanner;

public class SKMotorsAuction {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Vehicle details
        System.out.print("Enter vehicle registration number: ");
        String regNo = scanner.nextLine();

        System.out.print("Enter vehicle cost: ");
        double vehicleCost = scanner.nextDouble();

        System.out.print("Enter deposits made: ");
        double deposits = scanner.nextDouble();

        System.out.print("Enter expenses incurred: ");
        double expenses = scanner.nextDouble();

        // Bidders
        double highestBid = 0;
        int highestBidder = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter bid amount for bidder " + i + ": ");
            double bid = scanner.nextDouble();

            if (bid > highestBid) {
                highestBid = bid;
                highestBidder = i;
            }
        }

        double balance = highestBid - (deposits + expenses);
        double profitLoss = highestBid - vehicleCost;

        System.out.println("\n--- Auction Result ---");
        System.out.println("Vehicle Reg No: " + regNo);
        System.out.println("Highest Bidder: Bidder " + highestBidder);
        System.out.println("Highest Bid: " + highestBid);
        System.out.println("Balance Left: " + balance);

        if (profitLoss > 0)
            System.out.println("Profit Made: " + profitLoss);
        else
            System.out.println("Loss Made: " + profitLoss);

        scanner.close();
    }
}