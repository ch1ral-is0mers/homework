//WIX1002
//Tutorial 9
//Tang Jizhi
//25007562

public class Tutorial_9 {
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
        Student student = new Student();
        Teacher teacher = new Teacher();

        System.out.println("Student and Teacher belong to the same class: "
            + compare(student, teacher));
        System.out.println("Student belongs to a descendant class of Person: "
            + isClass(student));
    }

    //Q1(a)
    private static boolean compare(Student s, Teacher t) {
        return s.getClass().equals(t.getClass());
    }

    //Q1(b)
    private static boolean isClass(Student s) {
        return s instanceof Person;
    }

    //Q2
    private static void question2() {
        Animal animal = new Animal(5.2, 2.3, 200.0);
        animal.display();
    }

    //Q3
    private static void question3() {
        PaySystem regular = new RegularPay(20.0, 40.0);
        regular.display();

        PaySystem special = new SpecialPay(20.0, 40.0);
        special.display();

        System.out.printf("Special pay for 30 hours: RM %.2f%n",
            special.getTotalPay(30.0));
    }

    //Q4
    private static void question4() {
        PurchaseSystem purchase = new PurchaseSystem("P001", 2.50, 10);
        purchase.display();

        SugarPurchase sugarPurchase = new SugarPurchase("P002", 2.50, 10, 1.5);
        sugarPurchase.display();
    }

    //Q1
    private static class Person {
    }

    private static class Student extends Person {
    }

    private static class Teacher extends Person {
    }

    //Q2
    private static class Organism {
        protected double initialSize;
        protected double growthRate;

        Organism(double initialSize, double growthRate) {
            this.initialSize = initialSize;
            this.growthRate = growthRate;
        }
    }

    private static class Animal extends Organism {
        private final double foodAmount;

        Animal(double initialSize, double growthRate, double foodAmount) {
            super(initialSize, growthRate);
            this.foodAmount = foodAmount;
        }

        void display() {
            System.out.printf("Initial size: %.2f%n", initialSize);
            System.out.printf("Growth rate: %.2f%n", growthRate);
            System.out.printf("Amount of food needed: %.2f%n", foodAmount);
        }
    }

    //Q3
    private static class PaySystem {
        protected final double payRate;
        protected final double hours;

        PaySystem(double payRate, double hours) {
            this.payRate = payRate;
            this.hours = hours;
        }

        double getTotalPay() {
            return payRate * hours;
        }

        double getTotalPay(double numberOfHours) {
            return payRate * numberOfHours;
        }

        void display() {
            System.out.printf("Total payment: RM %.2f%n", getTotalPay());
        }
    }

    private static class RegularPay extends PaySystem {
        RegularPay(double payRate, double hours) {
            super(payRate, hours);
        }
    }

    private static class SpecialPay extends PaySystem {
        SpecialPay(double payRate, double hours) {
            super(payRate, hours);
        }

        @Override
        double getTotalPay() {
            return super.getTotalPay() * 1.30;
        }

        @Override
        double getTotalPay(double numberOfHours) {
            return super.getTotalPay(numberOfHours) * 1.30;
        }
    }

    //Q4
    private static class PurchaseSystem {
        protected final String productCode;
        protected final double unitPrice;
        protected final int quantity;
        protected double totalPrice;

        PurchaseSystem(String productCode, double unitPrice, int quantity) {
            this.productCode = productCode;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
            this.totalPrice = unitPrice * quantity;
        }

        double calculateTotalPrice() {
            totalPrice = unitPrice * quantity;
            return totalPrice;
        }

        void display() {
            System.out.println("Product code: " + productCode);
            System.out.printf("Unit price: RM %.2f%n", unitPrice);
            System.out.println("Quantity: " + quantity);
            System.out.printf("Total price: RM %.2f%n", calculateTotalPrice());
        }
    }

    private static class SugarPurchase extends PurchaseSystem {
        private final double sugarWeight;

        SugarPurchase(String productCode, double unitPrice, int quantity,
                      double sugarWeight) {
            super(productCode, unitPrice, quantity);
            this.sugarWeight = sugarWeight;
            this.totalPrice = calculateTotalPrice();
        }

        @Override
        double calculateTotalPrice() {
            totalPrice = unitPrice * quantity * sugarWeight;
            return totalPrice;
        }

        @Override
        void display() {
            super.display();
            System.out.printf("Sugar weight: %.2f%n", sugarWeight);
        }
    }
}
