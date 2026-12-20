//WIX1002
//Tutorial 10
//Tang Jizhi
//25007562

import java.util.Arrays;

public class Tutorial_10 {
    public static void main(String[] args) {
        //Q1
        question1();

        //Q2
        question2();

        //Q3
        question3();
    }

    //Q1
    private static void question1() {
        BulkDiscount bulkDiscount = new BulkDiscount(5, 0.20);
        OtherDiscount otherDiscount = new OtherDiscount();
        CombineDiscount combineDiscount = new CombineDiscount(bulkDiscount, otherDiscount);

        double itemCost = 10.00;
        int[] counts = {1, 4, 7, 10};

        System.out.printf("%-8s %-16s %-16s %-16s%n",
            "Count", "Bulk discount", "Other discount", "Combined");
        for (int count : counts) {
            System.out.printf("%-8d %-16.2f %-16.2f %-16.2f%n",
                count,
                bulkDiscount.computeDiscount(count, itemCost),
                otherDiscount.computeDiscount(count, itemCost),
                combineDiscount.computeDiscount(count, itemCost));
        }
    }

    //Q2
    private static void question2() {
        Interest savingAccount = new SavingAccount(10000.00);
        Interest fixedAccount = new FixedAccount(10000.00);

        System.out.printf("%nSaving account monthly interest: RM %.2f%n",
            savingAccount.computeInterest());
        System.out.printf("Fixed account monthly interest: RM %.2f%n",
            fixedAccount.computeInterest());
    }

    //Q3
    private static void question3() {
        Person[] people = {
            new Person("Zara"),
            new Person("Ali"),
            new Person("Mei"),
            new Person("John")
        };

        Arrays.sort(people);

        System.out.println("\nPeople in ascending order:");
        for (Person person : people) {
            person.display();
        }
    }

    //Q1
    private abstract static class DiscountPolicy {
        abstract double computeDiscount(int count, double itemCost);
    }

    private static class BulkDiscount extends DiscountPolicy {
        private final int minimum;
        private final double discountRate;

        BulkDiscount(int minimum, double discountRate) {
            this.minimum = minimum;
            this.discountRate = discountRate;
        }

        @Override
        double computeDiscount(int count, double itemCost) {
            if (count > minimum) {
                return count * itemCost * discountRate;
            }
            return 0.0;
        }
    }

    private static class OtherDiscount extends DiscountPolicy {
        @Override
        double computeDiscount(int count, double itemCost) {
            double discountRate;
            if (count > 8) {
                discountRate = 0.30;
            } else if (count >= 6) {
                discountRate = 0.20;
            } else if (count >= 3) {
                discountRate = 0.10;
            } else {
                discountRate = 0.0;
            }
            return count * itemCost * discountRate;
        }
    }

    private static class CombineDiscount extends DiscountPolicy {
        private final DiscountPolicy firstPolicy;
        private final DiscountPolicy secondPolicy;

        CombineDiscount(DiscountPolicy firstPolicy, DiscountPolicy secondPolicy) {
            this.firstPolicy = firstPolicy;
            this.secondPolicy = secondPolicy;
        }

        @Override
        double computeDiscount(int count, double itemCost) {
            return Math.max(firstPolicy.computeDiscount(count, itemCost),
                secondPolicy.computeDiscount(count, itemCost));
        }
    }

    //Q2
    private interface Interest {
        double computeInterest();
    }

    private static class SavingAccount implements Interest {
        private final double balance;

        SavingAccount(double balance) {
            this.balance = balance;
        }

        @Override
        public double computeInterest() {
            double annualInterestRate = 0.005; //0.5% per year
            return balance * annualInterestRate / 12.0;
        }
    }

    private static class FixedAccount implements Interest {
        private final double balance;

        FixedAccount(double balance) {
            this.balance = balance;
        }

        @Override
        public double computeInterest() {
            double annualInterestRate = 0.03; //3% per year
            return balance * annualInterestRate / 12.0;
        }
    }

    //Q3
    private static class Person implements Comparable<Person> {
        private final String name;

        Person(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }

        void display() {
            System.out.println(name);
        }

        @Override
        public int compareTo(Person other) {
            return name.compareTo(other.name);
        }
    }
}
