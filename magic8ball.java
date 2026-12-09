import java.util.Random;
import java.util.Scanner;

/**
 * Class description.
 *
 * @author John Doe <doej.edu>
 * @author Jane Doe <doej@mtu.edu>
 * @date put date here
 */

public class magic8ball {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean magic8ball(String word, Scanner scanner) {
        String[] choice = {"yes","no","maybe"};
        Random random =new Random();
        int i;
        do {    
            i=0;
            int CPU=random.nextInt(3);
            //Put your algorythem bellow for logic/responce choice
        if () {
    }
}
    
    /**
     * Method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        magic8ball runner = new magic8ball();
        Scanner scanner = new Scanner(System.in);
        System.out.print("What's your question? :");
        String word = scanner.next();

        boolean playerwon = runner.magic8ball(word,scanner);
        
        scanner.close();
    }
}
