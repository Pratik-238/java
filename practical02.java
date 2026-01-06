// Create a Java program that reads from a user-specified file, implementing exception handling for file not found and I/O errors. 

import java.io.*;
import java.util.Scanner;

import java.io.*;
import java.util.Scanner;

public class practical02 {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            System.out.println("\n--- File Content ---");

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");

        } catch (IOException e) {
            System.out.println("Error: An I/O error occurred while reading the file.");
        }
    }
}
