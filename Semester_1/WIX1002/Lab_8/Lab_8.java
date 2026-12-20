//WIX1002
//Lab 8
//Tang Jizhi
//25007562

import java.util.*;

public class Lab_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Q1
        question1();

        //Q2
        question2();

        //Q3
        question3(sc);

        //Q4
        question4(sc);

        //Q5
        question5();

        //Q6
        question6();

        //Q7
        question7();

        sc.close();
    }

    //Q1
    private static void question1() {
        System.out.println("Number a:");
        Number a = new Number();
        a.displayAll();

        System.out.println("\nNumber b:");
        Number b = new Number(5);
        b.displayAll();

        System.out.println("\nNumber c:");
        Number c = new Number(4, 50);
        c.displayAll();
    }

    //Q2
    private static void question2() {
        BankAccount account = new BankAccount("Tang Jizhi", "A12345678", 1000.00);
        account.display();

        account.deposit(500.00);
        account.withdraw(200.00);
        account.display();

        account.withdraw(5000.00);
        account.display();
    }

    //Q3
    private static void question3(Scanner sc) {
        WeightCalculator calculator = new WeightCalculator();
        calculator.input(sc);
        calculator.display();
    }

    //Q4
    private static void question4(Scanner sc) {
        Fraction fraction = new Fraction();
        fraction.input(sc);
        fraction.display();
        System.out.println("Accessor values: " + fraction.getNumerator()
            + "/" + fraction.getDenominator());
    }

    //Q5
    private static void question5() {
        Game firstPlayer = new Game("Player 1");
        Game secondPlayer = new Game("Player 2");

        while (true) {
            int firstRoll = firstPlayer.move();
            System.out.printf("%s rolls %d, total = %d%n",
                firstPlayer.getPlayerName(), firstRoll, firstPlayer.getScore());
            if (firstPlayer.getScore() >= 100) {
                System.out.println(firstPlayer.getPlayerName() + " wins the game!");
                break;
            }

            int secondRoll = secondPlayer.move();
            System.out.printf("%s rolls %d, total = %d%n",
                secondPlayer.getPlayerName(), secondRoll, secondPlayer.getScore());
            if (secondPlayer.getScore() >= 100) {
                System.out.println(secondPlayer.getPlayerName() + " wins the game!");
                break;
            }
        }
    }

    //Q6
    private static void question6() {
        BurgerStall stallA = new BurgerStall("A");
        BurgerStall stallB = new BurgerStall("B");
        BurgerStall stallC = new BurgerStall("C");

        stallA.sold(120);
        stallB.sold(95);
        stallC.sold(80);
        stallA.sold(30);

        stallA.display();
        stallB.display();
        stallC.display();
        System.out.println("Total burgers sold in all stalls: " + BurgerStall.getTotalSold());
    }

    //Q7
    private static void question7() {
        System.out.println("Rounding examples:");
        double[] examples = {10.11, 10.12, 10.13, 10.14, 10.15,
            10.16, 10.17, 10.18, 10.19};
        for (double amount : examples) {
            System.out.printf("Before: RM %.2f, ", amount);
            Money money = new Money(amount);
            money.displayAmountOnly();
        }

        Money first = new Money(10.12);
        Money second = new Money(5.06);

        System.out.println("\nFirst money:");
        first.display();
        System.out.println("\nSecond money:");
        second.display();

        Money total = Money.add(first, second);
        Money difference = Money.subtract(first, second);

        System.out.println("\nFirst + second:");
        total.display();
        System.out.println("\nFirst - second:");
        difference.display();
    }

    //Class for Q1
    private static class Number {
        private static final Random RANDOM = new Random();

        private final int[] numbers;

        Number() {
            this(10, 100);
        }

        Number(int size) {
            this(size, 100);
        }

        Number(int size, int maximum) {
            if (size <= 0) {
                throw new IllegalArgumentException("Size must be positive.");
            }
            if (maximum < 0) {
                throw new IllegalArgumentException("Maximum must not be negative.");
            }

            numbers = new int[size];
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = RANDOM.nextInt(maximum + 1);
            }
        }

        void displayAll() {
            System.out.println("All items: " + Arrays.toString(numbers));

            List<Integer> evenNumbers = new ArrayList<>();
            List<Integer> primeNumbers = new ArrayList<>();
            List<Integer> perfectSquares = new ArrayList<>();
            int[] squares = new int[numbers.length];

            int maximum = numbers[0];
            int minimum = numbers[0];
            int sum = 0;

            for (int i = 0; i < numbers.length; i++) {
                int value = numbers[i];

                if (value % 2 == 0) {
                    evenNumbers.add(value);
                }
                if (isPrime(value)) {
                    primeNumbers.add(value);
                }
                if (isPerfectSquare(value)) {
                    perfectSquares.add(value);
                }

                squares[i] = value * value;
                maximum = Math.max(maximum, value);
                minimum = Math.min(minimum, value);
                sum += value;
            }

            System.out.println("Even numbers: " + evenNumbers);
            System.out.println("Prime numbers: " + primeNumbers);
            System.out.println("Maximum number: " + maximum);
            System.out.println("Minimum number: " + minimum);
            System.out.printf("Average: %.2f%n", (double) sum / numbers.length);
            System.out.println("Square of each item: " + Arrays.toString(squares));
            System.out.println("Perfect squares: " + perfectSquares);
        }

        private static boolean isPrime(int number) {
            if (number < 2) {
                return false;
            }
            for (int divisor = 2; divisor <= Math.sqrt(number); divisor++) {
                if (number % divisor == 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean isPerfectSquare(int number) {
            if (number < 0) {
                return false;
            }
            int root = (int) Math.sqrt(number);
            return root * root == number;
        }
    }

    //Class for Q2
    private static class BankAccount {
        private final String name;
        private final String identificationNumber;
        private double balance;

        BankAccount(String name, String identificationNumber, double depositAmount) {
            this.name = name;
            this.identificationNumber = identificationNumber;
            this.balance = Math.max(depositAmount, 0.0);
        }

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            } else {
                System.out.println("Deposit amount must be positive.");
            }
        }

        void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
            } else if (amount > balance) {
                System.out.println("Insufficient balance.");
            } else {
                balance -= amount;
            }
        }

        void display() {
            System.out.printf("%nAccount holder: %s%n", name);
            System.out.println("IC/Passport number: " + identificationNumber);
            System.out.printf("Current balance: RM %.2f%n", balance);
        }
    }

    //Class for Q3
    private static class WeightCalculator {
        private int age;
        private double height;

        void input(Scanner sc) {
            System.out.print("Enter age: ");
            age = sc.nextInt();
            System.out.print("Enter height in cm: ");
            height = sc.nextDouble();
        }

        double recommendedWeight() {
            return (height - 100 + age / 10.0) * 0.9;
        }

        void display() {
            System.out.println("Age: " + age);
            System.out.printf("Height: %.2f cm%n", height);
            System.out.printf("Recommended weight: %.2f kg%n", recommendedWeight());
        }
    }

    //Class for Q4
    private static class Fraction {
        private int numerator;
        private int denominator;

        Fraction() {
            this.numerator = 0;
            this.denominator = 1;
        }

        Fraction(int numerator, int denominator) {
            setNumerator(numerator);
            setDenominator(denominator);
        }

        int getNumerator() {
            return numerator;
        }

        void setNumerator(int numerator) {
            this.numerator = numerator;
        }

        int getDenominator() {
            return denominator;
        }

        void setDenominator(int denominator) {
            if (denominator == 0) {
                throw new IllegalArgumentException("Denominator cannot be zero.");
            }
            this.denominator = denominator;
        }

        void input(Scanner sc) {
            System.out.print("Enter numerator: ");
            setNumerator(sc.nextInt());

            int value;
            do {
                System.out.print("Enter denominator (not zero): ");
                value = sc.nextInt();
            } while (value == 0);
            setDenominator(value);
        }

        void display() {
            int valueNumerator = getNumerator();
            int valueDenominator = getDenominator();

            if (valueDenominator < 0) {
                valueNumerator = -valueNumerator;
                valueDenominator = -valueDenominator;
            }

            int divisor = gcd(Math.abs(valueNumerator), valueDenominator);
            valueNumerator /= divisor;
            valueDenominator /= divisor;

            System.out.printf("Fraction: %d/%d%n", getNumerator(), getDenominator());
            System.out.printf("Reduced fraction: %d/%d%n",
                valueNumerator, valueDenominator);
        }

        private static int gcd(int first, int second) {
            while (second != 0) {
                int remainder = first % second;
                first = second;
                second = remainder;
            }
            return first;
        }
    }

    //Class for Q5
    private static class Game {
        private static final Random RANDOM = new Random();

        private final String playerName;
        private int score;

        Game(String playerName) {
            this.playerName = playerName;
            this.score = 0;
        }

        String getPlayerName() {
            return playerName;
        }

        int getScore() {
            return score;
        }

        int move() {
            int roll = RANDOM.nextInt(6) + 1;
            score += roll;
            return roll;
        }
    }

    //Class for Q6
    private static class BurgerStall {
        private static int totalSold = 0;

        private final String id;
        private int burgersSold;

        BurgerStall(String id) {
            this.id = id;
            this.burgersSold = 0;
        }

        void sold(int quantity) {
            if (quantity > 0) {
                burgersSold += quantity;
                totalSold += quantity;
            }
        }

        static int getTotalSold() {
            return totalSold;
        }

        void display() {
            System.out.println("Stall " + id + " sold " + burgersSold + " burgers.");
        }
    }

    //Class for Q7
    private static class Money {
        private static final int[] NOTE_VALUES = {10000, 5000, 1000, 500, 100};
        private static final String[] NOTE_LABELS = {"RM100", "RM50", "RM10", "RM5", "RM1"};
        private static final int[] COIN_VALUES = {50, 20, 10, 5};
        private static final String[] COIN_LABELS = {"50 cents", "20 cents",
            "10 cents", "5 cents"};

        private final int cents;

        Money() {
            this(0.0);
        }

        Money(double amount) {
            this.cents = roundToNearestFiveCents(amount);
        }

        double getAmount() {
            return cents / 100.0;
        }

        Money add(Money other) {
            return new Money(getAmount() + other.getAmount());
        }

        Money subtract(Money other) {
            return new Money(getAmount() - other.getAmount());
        }

        static Money add(Money first, Money second) {
            return first.add(second);
        }

        static Money subtract(Money first, Money second) {
            return first.subtract(second);
        }

        private static int roundToNearestFiveCents(double amount) {
            long rawCents = Math.round(Math.abs(amount) * 100.0);
            long roundedCents = ((rawCents + 2) / 5) * 5;
            return (int) (amount < 0 ? -roundedCents : roundedCents);
        }

        void displayAmountOnly() {
            System.out.printf("after rounding: RM %.2f%n", getAmount());
        }

        void display() {
            System.out.printf("Amount: RM %.2f%n", getAmount());

            int remaining = Math.abs(cents);
            for (int i = 0; i < NOTE_VALUES.length; i++) {
                int count = remaining / NOTE_VALUES[i];
                if (count > 0) {
                    System.out.println(count + " x " + NOTE_LABELS[i]);
                    remaining %= NOTE_VALUES[i];
                }
            }

            for (int i = 0; i < COIN_VALUES.length; i++) {
                int count = remaining / COIN_VALUES[i];
                if (count > 0) {
                    System.out.println(count + " x " + COIN_LABELS[i]);
                    remaining %= COIN_VALUES[i];
                }
            }
        }
    }
}
