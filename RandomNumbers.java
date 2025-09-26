import java.util.Random;
import java.util.Scanner;
/**
 * generate 2 random numbers using Scanner, seed, Random.
 * @author Sangay Pemba
 * @since 09/25/25
 */

public class RandomNumbers {

    public static void main (String [] args) {
        rNumber();
    } 
    public static void rNumber() {
        Scanner scanner = new Scanner(System.in);
        int seed = scanner.nextInt(); //variable declaration
        Random rand = new Random(seed); 
        int mix = rand.nextInt();
        int random = rand.nextInt(100);
        
        //Output
        System.out.println("Random number = " + mix);
        System.out.println("Random, bounded number = " + (random + 1));


         scanner.close();


    

    }
     

}

 
