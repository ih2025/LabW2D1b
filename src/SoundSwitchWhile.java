import java.util.Scanner;

public class SoundSwitchWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueAnswer;

        do{
            System.out.println("Choose a sound");
            System.out.println("1 - rocket");
            System.out.println("2 - cat");
            System.out.println("3 - motocycle");
            System.out.println("4 - bell");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Ziuuum!! (rocket)");
                    break;
                case 2:
                    System.out.println("Meoww!! (cat)");
                    break;
                case 3:
                    System.out.println("Brrrrm!! (motocycle");
                    break;
                case 4:
                    System.out.println("Ding dong!! (bell)");
                    break;
                default:
                    System.out.println("that is not a valid option");
                    break;
            }

            System.out.println();

            System.out.println("Do you want to hear another sound? (yes/no)");
            continueAnswer = scanner.nextLine().toLowerCase();


        }while(continueAnswer.equals("yes"));
        System.out.println("Goodbye! Thanks for playing sounds!");

    }
}
