import java.util.Scanner;

public class SwitchExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a season (spring, summer, autumn, winter): ");
        String season = scanner.nextLine().toLowerCase();

        switch(season){
            case "spring":
                System.out.println("Spring makes me alive!");
                break;
            case "summer":
                System.out.println("Summer is perfect for the beach");
                break;
            case "auntumn":
                System.out.println("Autumn has beautiful falling leaves");
                break;
            case "winter":
                System.out.println("Winter is great for hot chocolate");
                break;
            default:
                System.out.println("That is not a valid season");
                break;

        }
    }
}
