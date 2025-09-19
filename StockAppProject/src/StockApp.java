import java.io.*;
import java.util.*;

public class StockApp {
    public static void main(String[] args) {
        String filename = "Stock.txt";

        // Step 1: Write data to file
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Bread 13 17.99");
            writer.println("Milk 56 24.95");
            writer.println("Salt 10 5.99");
            writer.println("Soap 78 12.30");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Step 2: Read data from file into parallel arrays
        String[] products = new String[4];
        int[] quantity = new int[4];
        double[] price = new double[4];

        try (Scanner scanner = new Scanner(new File(filename))) {
            int index = 0;
            while (scanner.hasNext()) {
                products[index] = scanner.next();
                quantity[index] = scanner.nextInt();
                price[index] = scanner.nextDouble();
                index++;
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }

        // Step 3: Display data in tabular format
        System.out.printf("%-12s %-10s %-10s%n", "Product Name", "Quantity", "Price");
        for (int i = 0; i < products.length; i++) {
            System.out.printf("%-12s %-10d %-10.2f%n", products[i], quantity[i], price[i]);
        }
    }
}
