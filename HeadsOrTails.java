import java.util.Random;

public class HeadsOrTails {
    public static void main(String[] args) {
        Random random = new Random();
        
        int headscount = 0;
        int tailscount = 0;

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
    }
}