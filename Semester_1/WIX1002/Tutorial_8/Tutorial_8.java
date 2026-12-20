//WIX1002
//Tutorial 8
//Tang Jizhi
//25007562

public class Tutorial_8 {
    public static void main(String[] args) {
        //Q1
        question1();

        //Q2
        question2();

        //Q3
        question3();

        //Q4
        question4();

        //Q5
        question5();
    }

    //Q1
    private static void question1() {
        //g. Create an object of the class Student.
        Student student = new Student();
        student.displayContactNumber(); //null

        //h. Change the contact number using the mutator method.
        student.setContactNumber("012-3456789");
        student.displayContactNumber();

        //d. Constructor that assigns a contact number.
        Student anotherStudent = new Student("019-8765432");
        anotherStudent.displayContactNumber();

        //i. Create an object of the class Animal.
        Animal animal = new Animal();

        //j. Create an object of the class Animal that represents a cat.
        Animal cat = new Animal("Cat");
        cat.display();

        //k. Create an object of the class Number with the values 20 and 40.
        Number number = new Number(20, 40);
        number.display();
    }

    //Q2
    private static void question2() {
        Digit digit = new Digit(1345);
        System.out.println("Digit multiplication of 1345: " + digit.digitMultiplication());

        Digit tester = new Digit(4567);
        tester.displayDigitMultiplication();
    }

    //Q3
    private static void question3() {
        Coordinate point = new Coordinate(3.5, -2.0);
        point.display();

        point.setX(4.0);
        point.setY(5.5);
        System.out.println("x = " + point.getX() + ", y = " + point.getY());

        Coordinate origin = new Coordinate();
        origin.display();
    }

    //Q4
    private static void question4() {
        Payment payment = new Payment();

        payment.pay(100.00);
        payment.pay(250.50, "CHQ123456");
        payment.pay(1200.00, "Tang Jizhi", "Visa", "12/2028", "123");
    }

    //Q5
    private static void question5() {
        Connection first = new Connection();
        Connection second = new Connection();
        Connection third = new Connection();
        first.displayConnections();

        second.disconnect();
        second.displayConnections();

        first.disconnect();
        first.disconnect(); //Calling disconnect twice must not reduce the count twice.
        first.displayConnections();
    }

    //Class for Q1
    private static class Student {
        private String contactNumber;

        //c. Constructor that initializes the contact number to null.
        Student() {
            this.contactNumber = null;
        }

        //d. Constructor that assigns the parameter value to the contact number.
        Student(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        //e. Accessor and mutator methods.
        String getContactNumber() {
            return contactNumber;
        }

        void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        //f. Method to display the contact number.
        void displayContactNumber() {
            System.out.println("Contact number: " + contactNumber);
        }
    }

    //Class for Q1
    private static class Animal {
        private final String type;

        Animal() {
            this("Animal");
        }

        Animal(String type) {
            this.type = type;
        }

        void display() {
            System.out.println("Animal type: " + type);
        }
    }

    //Class for Q1
    private static class Number {
        private final int first;
        private final int second;

        Number(int value) {
            this(value, 0);
        }

        Number(int first, int second) {
            this.first = first;
            this.second = second;
        }

        void display() {
            System.out.println("Number values: " + first + " and " + second);
        }
    }

    //Class for Q2
    private static class Digit {
        private int number;

        Digit(int number) {
            this.number = number;
        }

        int digitMultiplication() {
            int value = Math.abs(number);

            if (value == 0) {
                return 0;
            }

            int product = 1;
            while (value > 0) {
                product *= value % 10;
                value /= 10;
            }
            return product;
        }

        void displayDigitMultiplication() {
            System.out.println("Digit multiplication of " + number + ": "
                + digitMultiplication());
        }
    }

    //Class for Q3
    private static class Coordinate {
        private double x;
        private double y;

        Coordinate() {
            this(0.0, 0.0);
        }

        Coordinate(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double getX() {
            return x;
        }

        double getY() {
            return y;
        }

        void setX(double x) {
            this.x = x;
        }

        void setY(double y) {
            this.y = y;
        }

        void display() {
            System.out.printf("Coordinate: (%.2f, %.2f)%n", x, y);
        }
    }

    //Class for Q4
    private static class Payment {
        //Cash payment.
        void pay(double amount) {
            System.out.printf("Cash payment of RM %.2f accepted.%n", amount);
        }

        //Cheque payment.
        void pay(double amount, String chequeNumber) {
            System.out.printf("Cheque payment of RM %.2f accepted. Cheque number: %s%n",
                amount, chequeNumber);
        }

        //Credit card payment.
        void pay(double amount, String cardHolderName, String cardType,
                 String expirationDate, String validationCode) {
            System.out.printf("Credit card payment of RM %.2f accepted.%n", amount);
            System.out.println("Card holder: " + cardHolderName);
            System.out.println("Card type: " + cardType);
            System.out.println("Expiration date: " + expirationDate);
            System.out.println("Validation code: " + validationCode);
        }
    }

    //Class for Q5
    private static class Connection {
        private static int connectionCount = 0;
        private boolean connected;

        Connection() {
            connected = true;
            connectionCount++;
        }

        void disconnect() {
            if (connected) {
                connected = false;
                connectionCount--;
            }
        }

        void displayConnections() {
            System.out.println("Number of connections to the server: " + connectionCount);
        }
    }
}
