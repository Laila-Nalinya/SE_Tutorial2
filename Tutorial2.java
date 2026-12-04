
//Charunee Chailert 692115008
/*I wrote this code myself and did not use generative AI to produce any part of it.*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Tutorial2 {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(new File("data.csv"));
        double[] col1 = new double[100];
        double[] col2 = new double[100];
        int count = 0;

        while (in.hasNextLine()) {
            String line = in.nextLine();
            StringTokenizer tokenizer = new StringTokenizer(line, ",");
            col1[count] = Double.parseDouble(tokenizer.nextToken());
            col2[count] = Double.parseDouble(tokenizer.nextToken());
            count++;
        }
        in.close();

        System.out.println("Read " + count + " rows from data.csv");

        // Step2
        double sum1 = 0;
        double sum2 = 0;

        for (int i = 0; i < count; i++) {
            sum1 += col1[i];
            sum2 += col2[i];
        }

        System.out.printf("Sum of column 1: %.2f%n", sum1);
        System.out.printf("Sum of column 2: %.2f%n", sum2);

        // Step 3
        Scanner keyboard = new Scanner(System.in);
        while (true) {
            System.out.print("Search for (press Enter to finish): ");
            String line = keyboard.nextLine();
            if (line.isEmpty()) {
                break;
            }

            double target = Double.parseDouble(line);
            int index1 = linearSearch(col1, count, target);
            int row;
            if (index1 != -1) {
                row = index1 + 1;
                System.out.println(line + " found in column 1, row " + row);
            } else {
                int index2 = linearSearch(col2, count, target);
                if (index2 != -1) {
                    row = index2 + 1;
                    System.out.println(line + " found in column 2, row " + row);
                } else {
                    System.out.println(target + " not found");
                }
            }
        }
        keyboard.close();
    }

    // Step 3
    static int linearSearch(double[] arr, int count, double target) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

}