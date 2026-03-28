package test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Im {

    static class Person {
        String name;
        double[] measurements = new double[6];
        double[] ratios = new double[15];

        Person(String name, double[] measurements) {
            this.name = name;
            this.measurements = measurements.clone();
            computeRatios();
        }

        void computeRatios() {
            double A = measurements[0];
            double B = measurements[1];
            double C = measurements[2];
            double D = measurements[3];
            double E = measurements[4];
            double F = measurements[5];

            ratios[0] = A / B;
            ratios[1] = A / C;
            ratios[2] = A / D;
            ratios[3] = A / E;
            ratios[4] = A / F;
            ratios[5] = B / C;
            ratios[6] = B / D;
            ratios[7] = B / E;
            ratios[8] = B / F;
            ratios[9] = C / D;
            ratios[10] = C / E;
            ratios[11] = C / F;
            ratios[12] = D / E;
            ratios[13] = D / F;
            ratios[14] = E / F;
        }
    }

    public static void main(String[] args) {
        Person[] knownPersons = new Person[5];

        String filePath = "C:\\Users\\Boyof\\Downloads\\measurements.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int i = 0;
            while ((line = br.readLine()) != null && i < knownPersons.length) {
                String[] parts = line.split(",");
                if (parts.length != 7) { 
                    System.err.println("Invalid line format: " + line);
                    continue;
                }
                String name = parts[0];
                double[] measurements = new double[6];
                for (int j = 0; j < 6; j++) {
                    measurements[j] = Double.parseDouble(parts[j + 1]);
                }
                knownPersons[i] = new Person(name, measurements);
                i++;
            }
        } catch (IOException e) {
            System.err.println("Cannot find or read the file at: " + filePath);
            e.printStackTrace();
            return; 
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter measurements for the mystery picture (A, B, C, D, E, F):");
        double[] mysteryMeasurements = new double[6];
        for (int i = 0; i < 6; i++) {
            while (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number:");
                scanner.next();
            }
            mysteryMeasurements[i] = scanner.nextDouble();
        }
        Person mysteryPerson = new Person("Mystery", mysteryMeasurements);

        double minDifference = Double.MAX_VALUE;
        String matchedName = "";

        for (Person knownPerson : knownPersons) {
            if (knownPerson == null) continue; 
            double sumOfSquares = 0;
            for (int j = 0; j < 15; j++) {
                double difference = (mysteryPerson.ratios[j] - knownPerson.ratios[j]) / knownPerson.ratios[j];
                sumOfSquares += difference * difference;
            }
            if (sumOfSquares < minDifference) {
                minDifference = sumOfSquares;
                matchedName = knownPerson.name;
            }
        }

        System.out.println("The person associated with the mystery picture is: " + matchedName);
        scanner.close();
    }
}
