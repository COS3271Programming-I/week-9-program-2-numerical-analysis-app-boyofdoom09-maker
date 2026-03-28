package test;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Im {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\Boyof\\Downloads\\randomNumbers.txt";
        double sum = 0;
        double largest = Double.NEGATIVE_INFINITY;
        double smallest = Double.POSITIVE_INFINITY;
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                double number = Double.parseDouble(line);
                sum += number;
                count++;
                if (number > largest) {
                    largest = number;
                }
                if (number < smallest) {
                    smallest = number;
                }}
        } catch (IOException e) {
            e.printStackTrace();
        }

        double average = count > 0 ? sum / count : 0;
        double range = largest - smallest;

        System.out.println("Quantity of numbers: " + count);
        System.out.println("Average (mean): " + average);
        System.out.println("Largest number: " + largest);
        System.out.println("Smallest number: " + smallest);
        System.out.println("Range: " + range);
    }}
