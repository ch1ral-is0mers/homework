//WIX1002
//Lab 10
//Tang Jizhi
//25007562

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class Lab_10 {
    public static void main(String[] args) {
        //Q1
        question1();

        //Q2
        question2();

        //Q3
        question3();

        //Q4
        question4();
    }

    //Q1
    private static void question1() {
        Employee[] employees = {
            new PermanentEmployee("Ali", 'A'),
            new PermanentEmployee("Mei", 'B'),
            new PermanentEmployee("John", 'C'),
            new ContractEmployee("Siti", 12000.00),
            new TemporaryEmployee("Kumar", 80)
        };

        System.out.printf("%-10s %-28s %-12s%n",
            "Name", "Employee Type", "Monthly Salary");
        for (Employee employee : employees) {
            employee.display();
        }
    }

    //Q2
    private static void question2() {
        String plainFile = "lab10_substitution_plain.txt";
        String cipherFile = "lab10_substitution_cipher.txt";
        String decodedFile = "lab10_substitution_decoded.txt";
        int shift = 3;

        writeTextFile(plainFile, "Hello World\n");

        SubstitutionCipher encoder =
            new SubstitutionCipher(plainFile, cipherFile, shift);
        encoder.encodeFile();
        System.out.println("\nCipher text: " + readTextFile(cipherFile).trim());

        SubstitutionCipher decoder =
            new SubstitutionCipher(cipherFile, decodedFile, shift);
        decoder.decodeFile();
        System.out.println("Decoded text: " + readTextFile(decodedFile).trim());
    }

    //Q3
    private static void question3() {
        String plainFile = "lab10_shuffle_plain.txt";
        String cipherFile = "lab10_shuffle_cipher.txt";
        String decodedFile = "lab10_shuffle_decoded.txt";

        ShuffleCipher once = new ShuffleCipher(plainFile, cipherFile, 1);
        System.out.println("\nabcde shuffled once: " + once.encode("abcde"));

        writeTextFile(plainFile, "Hello world\n");
        ShuffleCipher encoder = new ShuffleCipher(plainFile, cipherFile, 3);
        encoder.encodeFile();
        System.out.println("Shuffled cipher text: " + readTextFile(cipherFile).trim());

        ShuffleCipher decoder = new ShuffleCipher(cipherFile, decodedFile, 3);
        decoder.decodeFile();
        System.out.println("Decoded shuffled text: " + readTextFile(decodedFile).trim());
    }

    //Q4
    private static void question4() {
        String fileName = "appointments.txt";

        //Start with an empty demonstration file.
        try (PrintWriter out = new PrintWriter(fileName)) {
            out.print("");
        } catch (IOException e) {
            System.out.println("Error clearing appointments file: " + e.getMessage());
            return;
        }

        List<Appointment> appointments = new ArrayList<>();

        tryAddAppointment(appointments,
            new Appointment(15, 5, 2025, 9, 11), fileName);
        tryAddAppointment(appointments,
            new Appointment(15, 5, 2025, 11, 13), fileName);
        tryAddAppointment(appointments,
            new Appointment(15, 5, 2025, 10, 12), fileName);
        tryAddAppointment(appointments,
            new Appointment(16, 5, 2025, 9, 10), fileName);

        System.out.println("\nAppointments saved in " + fileName + ":");
        System.out.println(readTextFile(fileName).trim());
    }

    private static void tryAddAppointment(List<Appointment> appointments,
                                          Appointment candidate, String fileName) {
        boolean available = true;
        for (Appointment appointment : appointments) {
            if (!appointment.search(candidate.getStartDateTime(),
                    candidate.getEndDateTime())) {
                available = false;
                break;
            }
        }

        if (available) {
            appointments.add(candidate);
            candidate.saveToFile(fileName);
            System.out.printf("Appointment %s accepted.%n", candidate);
        } else {
            System.out.printf("Appointment %s is not available.%n", candidate);
        }
    }

    private static void writeTextFile(String fileName, String content) {
        try (PrintWriter out = new PrintWriter(fileName)) {
            out.print(content);
        } catch (IOException e) {
            System.out.println("Error writing " + fileName + ": " + e.getMessage());
        }
    }

    private static String readTextFile(String fileName) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (content.length() > 0) {
                    content.append('\n');
                }
                content.append(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading " + fileName + ": " + e.getMessage());
        }
        return content.toString();
    }

    //Q1
    private abstract static class Employee {
        protected final String name;

        Employee(String name) {
            this.name = name;
        }

        abstract String getEmployeeType();

        abstract double calculateMonthlySalary();

        void display() {
            System.out.printf("%-10s %-28s RM %.2f%n",
                name, getEmployeeType(), calculateMonthlySalary());
        }
    }

    private static class PermanentEmployee extends Employee {
        private final char category;

        PermanentEmployee(String name, char category) {
            super(name);
            char normalized = Character.toUpperCase(category);
            if (normalized != 'A' && normalized != 'B' && normalized != 'C') {
                throw new IllegalArgumentException("Category must be A, B or C.");
            }
            this.category = normalized;
        }

        @Override
        String getEmployeeType() {
            return "Permanent (Category " + category + ")";
        }

        @Override
        double calculateMonthlySalary() {
            if (category == 'A') {
                return 4000.00;
            } else if (category == 'B') {
                return 3000.00;
            }
            return 2000.00;
        }
    }

    private static class ContractEmployee extends Employee {
        private final double totalSales;

        ContractEmployee(String name, double totalSales) {
            super(name);
            this.totalSales = totalSales;
        }

        @Override
        String getEmployeeType() {
            return "Contract";
        }

        @Override
        double calculateMonthlySalary() {
            return 500.00 + totalSales * 0.50;
        }
    }

    private static class TemporaryEmployee extends Employee {
        private final int hoursWorked;

        TemporaryEmployee(String name, int hoursWorked) {
            super(name);
            this.hoursWorked = hoursWorked;
        }

        @Override
        String getEmployeeType() {
            return "Temporary";
        }

        @Override
        double calculateMonthlySalary() {
            return 15.00 * hoursWorked;
        }
    }

    //Q2 and Q3
    private interface MessageEncoder {
        String encode(String plainText);

        String decode(String cipherText);
    }

    private abstract static class FileCipher implements MessageEncoder {
        protected final String inputFileName;
        protected final String outputFileName;

        FileCipher(String inputFileName, String outputFileName) {
            this.inputFileName = inputFileName;
            this.outputFileName = outputFileName;
        }

        public void encodeFile() {
            processFile(true);
        }

        public void decodeFile() {
            processFile(false);
        }

        private void processFile(boolean encode) {
            try (BufferedReader reader =
                     new BufferedReader(new FileReader(inputFileName));
                 PrintWriter writer = new PrintWriter(outputFileName)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    writer.println(encode ? encode(line) : decode(line));
                }
                System.out.println((encode ? "Encoding" : "Decoding")
                    + " completed. Output file: " + outputFileName);
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
    }

    //Q2
    private static class SubstitutionCipher extends FileCipher
            implements MessageEncoder {
        private final int shift;

        SubstitutionCipher(String inputFileName, String outputFileName, int shift) {
            super(inputFileName, outputFileName);
            this.shift = shift;
        }

        @Override
        public String encode(String plainText) {
            return shiftText(plainText, shift);
        }

        @Override
        public String decode(String cipherText) {
            return shiftText(cipherText, -shift);
        }

        private static String shiftText(String text, int shiftAmount) {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (ch >= 'A' && ch <= 'Z') {
                    result.append((char) ('A'
                        + normalizedMod(ch - 'A' + shiftAmount, 26)));
                } else if (ch >= 'a' && ch <= 'z') {
                    result.append((char) ('a'
                        + normalizedMod(ch - 'a' + shiftAmount, 26)));
                } else {
                    result.append(ch);
                }
            }
            return result.toString();
        }

        private static int normalizedMod(int value, int modulus) {
            return ((value % modulus) + modulus) % modulus;
        }
    }

    //Q3
    private static class ShuffleCipher extends FileCipher
            implements MessageEncoder {
        private final int shuffleCount;

        ShuffleCipher(String inputFileName, String outputFileName, int shuffleCount) {
            super(inputFileName, outputFileName);
            if (shuffleCount < 0) {
                throw new IllegalArgumentException("Shuffle count cannot be negative.");
            }
            this.shuffleCount = shuffleCount;
        }

        @Override
        public String encode(String plainText) {
            String result = plainText;
            for (int i = 0; i < shuffleCount; i++) {
                result = shuffleOnce(result);
            }
            return result;
        }

        @Override
        public String decode(String cipherText) {
            String result = cipherText;
            for (int i = 0; i < shuffleCount; i++) {
                result = unshuffleOnce(result);
            }
            return result;
        }

        private static String shuffleOnce(String text) {
            int length = text.length();
            int firstLength = length / 2;
            StringBuilder result = new StringBuilder(length);
            int firstIndex = 0;
            int secondIndex = firstLength;

            while (firstIndex < firstLength || secondIndex < length) {
                if (firstIndex < firstLength) {
                    result.append(text.charAt(firstIndex++));
                }
                if (secondIndex < length) {
                    result.append(text.charAt(secondIndex++));
                }
            }
            return result.toString();
        }

        private static String unshuffleOnce(String text) {
            int length = text.length();
            int firstLength = length / 2;
            int secondLength = length - firstLength;
            StringBuilder firstHalf = new StringBuilder(firstLength);
            StringBuilder secondHalf = new StringBuilder(secondLength);

            for (int i = 0; i < firstLength; i++) {
                firstHalf.append(text.charAt(2 * i));
            }
            for (int i = 0; i < secondLength; i++) {
                int index = 2 * i + 1;
                if (index < length) {
                    secondHalf.append(text.charAt(index));
                } else {
                    secondHalf.append(text.charAt(length - 1));
                }
            }
            return firstHalf.append(secondHalf).toString();
        }
    }

    //Q4
    private interface Searchable {
        boolean search(LocalDateTime dateStartTime, LocalDateTime dateEndTime);
    }

    private static class Appointment implements Searchable {
        private final int day;
        private final int month;
        private final int year;
        private final int startTime;
        private final int endTime;

        Appointment(int day, int month, int year, int startTime, int endTime) {
            this.day = day;
            this.month = month;
            this.year = year;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        LocalDateTime getStartDateTime() {
            return LocalDateTime.of(year, month, day, startTime, 0);
        }

        LocalDateTime getEndDateTime() {
            return LocalDateTime.of(year, month, day, endTime, 0);
        }

        //Returns true if this time slot is available relative to this appointment.
        @Override
        public boolean search(LocalDateTime dateStartTime, LocalDateTime dateEndTime) {
            LocalDateTime existingStart = getStartDateTime();
            LocalDateTime existingEnd = getEndDateTime();
            return !existingStart.isBefore(dateEndTime)
                || !existingEnd.isAfter(dateStartTime);
        }

        void saveToFile(String fileName) {
            try (PrintWriter out =
                     new PrintWriter(new FileWriter(fileName, true))) {
                out.println(day + "/" + month + "/" + year + "/"
                    + startTime + "/" + endTime);
            } catch (IOException e) {
                System.out.println("Error saving appointment: " + e.getMessage());
            }
        }

        @Override
        public String toString() {
            return String.format("%02d-%02d-%d, %02d:00-%02d:00",
                day, month, year, startTime, endTime);
        }
    }
}
