//WIX1002
//Tutorial 7
//Tang Jizhi
//25007562

import java.io.*;
import java.util.*;

public class Tutorial_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        //Q1
        question1(random);

        //Q2
        //a. The backslashes must be escaped, and the checked exception must be handled.
        /*
        try {
            PrintWriter out = new PrintWriter(new FileOutputStream("d:\\data\\matrix.txt"));
            out.close();
        } catch (FileNotFoundException e) {
            System.out.println("Problem with file output");
        }
        */

        //b. No correction is needed when java.io.* is imported. The constructor's
        //   FileNotFoundException is already caught. A try-with-resources version
        //   would close the file automatically.
        /*
        try (PrintWriter out = new PrintWriter(new FileOutputStream("data.txt"))) {
            //Write data here.
        } catch (FileNotFoundException e) {
            System.out.println("Problem with file output");
        }
        */

        //c. Scanner uses nextInt(), not readInt(). The checked exception must be handled.
        /*
        try {
            int num;
            Scanner a = new Scanner(new FileInputStream("data.dat"));
            num = a.nextInt();
            a.close();
        } catch (FileNotFoundException e) {
            System.out.println("Problem with file input");
        }
        */

        //d. ObjectOutputStream uses writeChar(), not print(). The checked exception
        //   must be handled.
        /*
        try {
            ObjectOutputStream o =
                new ObjectOutputStream(new FileOutputStream("data.dat"));
            o.writeChar('A');
            o.close();
        } catch (IOException e) {
            System.out.println("Problem with binary file output");
        }
        */

        //Q3
        question3(sc);

        sc.close();
    }

    //Q1
    private static void question1(Random random) {
        //Q1(a)
        try (PrintWriter out = new PrintWriter("integer.txt")) {
            for (int i = 0; i < 10; i++) {
                out.println(random.nextInt(1001));
            }
        } catch (IOException e) {
            System.out.println("Q1(a) error: " + e.getMessage());
        }

        //Q1(b)
        try (Scanner in = new Scanner(new File("integer.txt"))) {
            int largest = Integer.MIN_VALUE;
            int count = 0;
            boolean first = true;

            System.out.print("Integers in integer.txt: ");
            while (in.hasNextInt()) {
                int value = in.nextInt();
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(value);
                first = false;
                count++;
                if (value > largest) {
                    largest = value;
                }
            }
            System.out.println();

            if (count > 0) {
                System.out.println("Largest integer: " + largest);
            }
        } catch (IOException e) {
            System.out.println("Q1(b) error: " + e.getMessage());
        }

        //Q1(c)
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream("integer.dat"))) {
            for (int i = 0; i < 10; i++) {
                out.writeInt(random.nextInt(1001));
            }
        } catch (IOException e) {
            System.out.println("Q1(c) error: " + e.getMessage());
        }

        //Q1(d)
        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("integer.dat"))) {
            int total = 0;
            boolean first = true;

            System.out.print("Integers in integer.dat: ");
            for (int i = 0; i < 10; i++) {
                int value = in.readInt();
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(value);
                first = false;
                total += value;
            }
            System.out.println();
            System.out.printf("Average: %.2f%n", total / 10.0);
        } catch (IOException e) {
            System.out.println("Q1(d) error: " + e.getMessage());
        }
    }

    //Q3
    private static void question3(Scanner sc) {
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        //Convert every character into an 8-bit ASCII binary string.
        try (PrintWriter writer = new PrintWriter("data.txt")) {
            for (int i = 0; i < sentence.length(); i++) {
                writer.println(toEightBitBinary(sentence.charAt(i)));
            }
        } catch (IOException e) {
            System.out.println("Q3 error writing data.txt: " + e.getMessage());
        }

        //Read the binary strings back and rebuild the sentence.
        StringBuilder decoded = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String binary;
            while ((binary = reader.readLine()) != null) {
                if (!binary.isEmpty()) {
                    decoded.append((char) Integer.parseInt(binary, 2));
                }
            }
            System.out.println("Decoded sentence: " + decoded);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Q3 error reading data.txt: " + e.getMessage());
        }
    }

    private static String toEightBitBinary(char ch) {
        StringBuilder binary = new StringBuilder();
        for (int bit = 7; bit >= 0; bit--) {
            binary.append((ch >> bit) & 1);
        }
        return binary.toString();
    }
}
