import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails {
    public static void main(String[] args) {
        Random random = new Random();
        
        int headscount = 0;
        int tailscount = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Who are you?");
        System.out.print("> ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.println("Tossing a coin...");

        for(int i = 1; i <= 3; i++){
            if(random.nextInt(2) == 0){
                System.out.println("Round " + i + ": Heads");
                headscount++;
            } else {
                System.out.println("Round " + i + ": Tails");
                tailscount++;
            }
        }

        System.out.println("Heads: " + headscount + ", Tails: " + tailscount);

        if (headscount > tailscount) {
            System.out.println("You won!");
        } else {
            System.out.println("You lost!");
        }

    }
}