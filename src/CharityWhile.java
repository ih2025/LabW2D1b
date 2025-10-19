import java.util.Scanner;

public class CharityWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int peopleHelped = 0;
        double totalMoney = 0;

        while(true){
            System.out.print("Would you like help? (yes/no): ");
            String answer = scanner.nextLine().toLowerCase();

            if(answer.equals("yes")) {

                System.out.println("How much would you like to donate?");
                double donation = scanner.nextDouble();
                scanner.nextLine();

                totalMoney += donation;
                peopleHelped++;

            }else if(answer.equals("no")) {
                System.out.println("Nobody else wants to help... going home.");
                break;
            }else{
                System.out.println("Please answer with 'yes' or 'no'.");
            }
        }

        System.out.println("Total people who helped: " + peopleHelped);
        System.out.println("Total total money collected: " + totalMoney);
    }
}
