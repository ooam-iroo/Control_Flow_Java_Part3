import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);

        int first, last, sum;

        while (true) {
            sum = 0;
            System.out.print("Enter first number: ");
            first = scanner.nextInt();
            System.out.print("Enter last number: ");
            last = scanner.nextInt();

            for (int i = first; i <= last; i++)
                sum += i++;

            System.out.print("Sum: " + sum);

            System.out.println("\n_______________");
        }
    }
}
