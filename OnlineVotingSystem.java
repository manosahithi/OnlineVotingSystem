import java.util.Scanner;

public class OnlineVotingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int candidate1Votes = 0;
        int candidate2Votes = 0;
        int candidate3Votes = 0;
        int invalidVotes = 0;

        int choice;

        do {
            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Vote for Candidate A");
            System.out.println("2. Vote for Candidate B");
            System.out.println("3. Vote for Candidate C");
            System.out.println("4. View Results");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    candidate1Votes++;
                    System.out.println("Vote recorded for Candidate A.");
                    break;

                case 2:
                    candidate2Votes++;
                    System.out.println("Vote recorded for Candidate B.");
                    break;

                case 3:
                    candidate3Votes++;
                    System.out.println("Vote recorded for Candidate C.");
                    break;

                case 4:
                    System.out.println("\n===== VOTING RESULTS =====");
                    System.out.println("Candidate A : " + candidate1Votes + " votes");
                    System.out.println("Candidate B : " + candidate2Votes + " votes");
                    System.out.println("Candidate C : " + candidate3Votes + " votes");
                    System.out.println("Invalid Votes : " + invalidVotes);

                    if (candidate1Votes > candidate2Votes &&
                        candidate1Votes > candidate3Votes) {
                        System.out.println("Winner: Candidate A");
                    } else if (candidate2Votes > candidate1Votes &&
                               candidate2Votes > candidate3Votes) {
                        System.out.println("Winner: Candidate B");
                    } else if (candidate3Votes > candidate1Votes &&
                               candidate3Votes > candidate2Votes) {
                        System.out.println("Winner: Candidate C");
                    } else {
                        System.out.println("Result: Tie");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Voting System...");
                    break;

                default:
                    invalidVotes++;
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}