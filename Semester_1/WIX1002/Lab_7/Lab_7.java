//WIX1002
//Lab 7
//Tang Jizhi
//25007562

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;

public class Lab_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Q1
        question1(sc);

        //Q2
        question2();

        //Q3
        question3();

        //Q4
        question4();

        //Q5
        question5();

        //Q6
        question6();

        sc.close();
    }

    //Q1
    private static void question1(Scanner sc) {
        String[][] courses = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        boolean stored = false;
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream("coursename.dat"))) {
            out.writeInt(courses.length);
            for (String[] course : courses) {
                out.writeUTF(course[0]);
                out.writeUTF(course[1]);
            }
            stored = true;
        } catch (IOException e) {
            System.out.println("Q1 error writing coursename.dat: " + e.getMessage());
        }

        if (!stored) {
            return;
        }

        System.out.print("Enter a course code: ");
        String inputCode = sc.nextLine().trim();

        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("coursename.dat"))) {
            int total = in.readInt();
            boolean found = false;

            for (int i = 0; i < total; i++) {
                String code = in.readUTF();
                String name = in.readUTF();
                if (code.equalsIgnoreCase(inputCode)) {
                    System.out.println("Course name: " + name);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("Course code not found.");
            }
        } catch (IOException e) {
            System.out.println("Q1 error reading coursename.dat: " + e.getMessage());
        }
    }

    //Q2
    private static void question2() {
        try {
            URL u = new URL("http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(10000);
            cnn.setReadTimeout(10000);

            try (InputStream stream = cnn.getInputStream();
                 Scanner in = new Scanner(stream);
                 PrintWriter out = new PrintWriter("index.htm")) {
                while (in.hasNextLine()) {
                    out.println(in.nextLine());
                }
            }

            System.out.println("Web page contents saved to index.htm.");
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }

    //Q3
    private static void question3() {
        try (BufferedReader reader = new BufferedReader(new FileReader("text.txt"));
             PrintWriter writer = new PrintWriter("reverse.txt")) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.println(new StringBuilder(line).reverse());
            }
            System.out.println("Reversed text saved to reverse.txt.");
        } catch (IOException e) {
            System.out.println("Q3 error processing text.txt: " + e.getMessage());
        }
    }

    //Q4
    private static void question4() {
        try (BufferedReader reader = new BufferedReader(new FileReader("text.txt"))) {
            int lines = 0;
            int words = 0;
            int characters = 0;
            String line;

            while ((line = reader.readLine()) != null) {
                lines++;
                characters += line.length(); //Spaces are included; line breaks are not.

                if (!line.isEmpty()) {
                    //The question assumes that each word is separated by one space.
                    words += line.split(" ").length;
                }
            }

            System.out.println("Characters: " + characters);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines);
        } catch (IOException e) {
            System.out.println("Q4 error processing text.txt: " + e.getMessage());
        }
    }

    //Q5
    private static void question5() {
        List<Person> people = new ArrayList<>();

        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("person.dat"))) {
            int total = in.readInt();
            for (int i = 0; i < total; i++) {
                String name = in.readUTF();
                int age = in.readInt();
                char gender = in.readChar();
                people.add(new Person(name, age, gender));
            }
        } catch (IOException e) {
            System.out.println("Q5 error reading person.dat: " + e.getMessage());
            return;
        }

        Collections.sort(people);

        System.out.printf("%-20s %3s %-8s%n", "Name", "Age", "Gender");
        for (Person person : people) {
            System.out.printf("%-20s %3d %-8s%n",
                person.name, person.age, genderName(person.gender));
        }
    }

    private static String genderName(char gender) {
        if (gender == 'M' || gender == 'm') {
            return "Male";
        }
        if (gender == 'F' || gender == 'f') {
            return "Female";
        }
        return String.valueOf(gender);
    }

    private static class Person implements Comparable<Person> {
        private final String name;
        private final int age;
        private final char gender;

        private Person(String name, int age, char gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }

        @Override
        public int compareTo(Person other) {
            return name.compareTo(other.name);
        }
    }

    //Q6
    private static void question6() {
        Map<String, Product> products = new HashMap<>();

        try (BufferedReader productReader =
                 new BufferedReader(new FileReader("product.txt"))) {
            String line;
            while ((line = productReader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                String productId = parts[0].trim();
                String productName = parts[1].trim();
                double productPrice = Double.parseDouble(parts[2].trim());
                products.put(productId, new Product(productId, productName, productPrice));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Q6 error reading product.txt: " + e.getMessage());
            return;
        }

        try (BufferedReader orderReader =
                 new BufferedReader(new FileReader("order.txt"))) {
            System.out.printf("%-10s %-22s %8s %12s %9s%n",
                "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");

            String line;
            while ((line = orderReader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                //Accept both "OrderID,ProductID,Quantity" and
                //"ProductID,ProductName,Quantity" formats.
                String productId = null;
                for (String part : parts) {
                    if (products.containsKey(part.trim())) {
                        productId = part.trim();
                        break;
                    }
                }

                if (productId == null) {
                    continue;
                }

                int quantity = Integer.parseInt(parts[parts.length - 1].trim());
                Product product = products.get(productId);
                double totalPrice = product.price * quantity;

                System.out.printf("%-10s %-22s %8d %12.2f %9.2f%n",
                    product.id, product.name, quantity, product.price, totalPrice);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Q6 error reading order.txt: " + e.getMessage());
        }
    }

    private static class Product {
        private final String id;
        private final String name;
        private final double price;

        private Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }
}
