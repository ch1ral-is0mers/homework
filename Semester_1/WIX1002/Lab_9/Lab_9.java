//WIX1002
//Lab 9
//Tang Jizhi
//25007562

import java.io.*;
import java.util.*;

public class Lab_9 {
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

        sc.close();
    }

    //Q1
    private static void question1(Scanner sc) {
        Rectangle rectangle = new Rectangle();
        rectangle.input(sc);
        rectangle.computePerimeter();
        rectangle.computeArea();
        rectangle.display();

        Square square = new Square();
        square.input(sc);
        square.computePerimeter();
        square.computeArea();
        square.display();

        Circle circle = new Circle();
        circle.input(sc);
        circle.computePerimeter();
        circle.computeArea();
        circle.display();
    }

    //Q2
    private static void question2() {
        PersonProfile profile = new PersonProfile("Tang Jizhi", "M", "01-01-2005");
        Student student = new Student(profile, "course.txt");
        student.display();
    }

    //Q3
    private static void question3() {
        PersonProfile profile = new PersonProfile("Dr. Tan", "F", "01-01-1980");
        String fileName = new File("lecturer.txt").exists()
            ? "lecturer.txt" : "lecture.txt";
        Lecturer lecturer = new Lecturer(profile, fileName);
        lecturer.display();
    }

    //Q4
    private static void question4() {
        DiceGame game = new DiceGame();
        game.playFirstGame();
        game.playSecondGame();
    }

    //Q1
    private static class Shape {
        private final String name;
        private double perimeter;
        private double area;

        Shape(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }

        double getPerimeter() {
            return perimeter;
        }

        void setPerimeter(double perimeter) {
            this.perimeter = perimeter;
        }

        double getArea() {
            return area;
        }

        void setArea(double area) {
            this.area = area;
        }

        void display() {
            System.out.printf("%s perimeter: %.2f%n", name, perimeter);
            System.out.printf("%s area: %.2f%n", name, area);
        }
    }

    private static class Rectangle extends Shape {
        private double length;
        private double width;

        Rectangle() {
            super("Rectangle");
        }

        void input(Scanner sc) {
            System.out.print("Enter rectangle length: ");
            length = sc.nextDouble();
            System.out.print("Enter rectangle width: ");
            width = sc.nextDouble();
        }

        void computePerimeter() {
            setPerimeter(2 * (length + width));
        }

        void computeArea() {
            setArea(length * width);
        }
    }

    private static class Square extends Shape {
        private double side;

        Square() {
            super("Square");
        }

        void input(Scanner sc) {
            System.out.print("Enter square side length: ");
            side = sc.nextDouble();
        }

        void computePerimeter() {
            setPerimeter(4 * side);
        }

        void computeArea() {
            setArea(side * side);
        }
    }

    private static class Circle extends Shape {
        private double diameter;

        Circle() {
            super("Circle");
        }

        void input(Scanner sc) {
            System.out.print("Enter circle diameter: ");
            diameter = sc.nextDouble();
        }

        void computePerimeter() {
            setPerimeter(Math.PI * diameter);
        }

        void computeArea() {
            double radius = diameter / 2.0;
            setArea(Math.PI * radius * radius);
        }
    }

    //Q2
    private static class PersonProfile {
        private final String name;
        private final String gender;
        private final String dateOfBirth;

        PersonProfile(String name, String gender, String dateOfBirth) {
            this.name = name;
            this.gender = gender;
            this.dateOfBirth = dateOfBirth;
        }

        String getName() {
            return name;
        }

        String getGender() {
            return gender;
        }

        String getDateOfBirth() {
            return dateOfBirth;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Gender: " + gender);
            System.out.println("Date of birth: " + dateOfBirth);
        }
    }

    private static class Student extends PersonProfile {
        private final String fileName;
        private final List<Course> courses = new ArrayList<>();

        Student(PersonProfile profile, String fileName) {
            super(profile.getName(), profile.getGender(), profile.getDateOfBirth());
            this.fileName = fileName;
            loadCourses();
        }

        String getFileName() {
            return fileName;
        }

        private void loadCourses() {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String courseCode;
                while ((courseCode = reader.readLine()) != null) {
                    if (courseCode.trim().isEmpty()) {
                        continue;
                    }

                    String courseName = reader.readLine();
                    int semester = Integer.parseInt(reader.readLine().trim());
                    int session = Integer.parseInt(reader.readLine().trim());
                    int mark = Integer.parseInt(reader.readLine().trim());
                    courses.add(new Course(courseCode.trim(), courseName.trim(),
                        semester, session, mark));
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Q2 error reading " + fileName + ": " + e.getMessage());
            }
        }

        static String getGrade(int mark) {
            if (mark >= 85) {
                return "A";
            } else if (mark >= 75) {
                return "A-";
            } else if (mark >= 70) {
                return "B+";
            } else if (mark >= 65) {
                return "B";
            } else if (mark >= 60) {
                return "B-";
            } else if (mark >= 55) {
                return "C+";
            } else if (mark >= 50) {
                return "C";
            } else if (mark >= 45) {
                return "D";
            } else if (mark >= 35) {
                return "E";
            } else {
                return "F";
            }
        }

        @Override
        void display() {
            super.display();
            System.out.printf("%-10s %-35s %-10s %-8s %-6s %-5s%n",
                "Course Code", "Course Name", "Semester", "Session", "Mark", "Grade");

            for (Course course : courses) {
                System.out.printf("%-10s %-35s %-10d %-8d %-6d %-5s%n",
                    course.courseCode, course.courseName, course.semester,
                    course.session, course.mark, getGrade(course.mark));
            }
        }

        private static class Course {
            private final String courseCode;
            private final String courseName;
            private final int semester;
            private final int session;
            private final int mark;

            Course(String courseCode, String courseName, int semester,
                   int session, int mark) {
                this.courseCode = courseCode;
                this.courseName = courseName;
                this.semester = semester;
                this.session = session;
                this.mark = mark;
            }
        }
    }

    //Q3
    private static class Lecturer extends PersonProfile {
        private final String fileName;
        private final List<TeachingCourse> courses = new ArrayList<>();

        Lecturer(PersonProfile profile, String fileName) {
            super(profile.getName(), profile.getGender(), profile.getDateOfBirth());
            this.fileName = fileName;
            loadCourses();
        }

        String getFileName() {
            return fileName;
        }

        private void loadCourses() {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String courseCode;
                while ((courseCode = reader.readLine()) != null) {
                    if (courseCode.trim().isEmpty()) {
                        continue;
                    }

                    String courseName = reader.readLine();
                    int semester = Integer.parseInt(reader.readLine().trim());
                    int session = Integer.parseInt(reader.readLine().trim());
                    double creditHour = Double.parseDouble(reader.readLine().trim());
                    int students = Integer.parseInt(reader.readLine().trim());
                    courses.add(new TeachingCourse(courseCode.trim(), courseName.trim(),
                        semester, session, creditHour, students));
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Q3 error reading " + fileName + ": " + e.getMessage());
            }
        }

        static double computeCreditHour(double creditHour, int students) {
            if (students >= 150) {
                return creditHour * 3;
            } else if (students >= 100) {
                return creditHour * 2;
            } else if (students >= 50) {
                return creditHour * 1.5;
            }
            return creditHour;
        }

        @Override
        void display() {
            super.display();
            System.out.printf("%-10s %-35s %-10s %-8s %-10s %-12s%n",
                "Course Code", "Course Name", "Semester", "Session",
                "Students", "Credit Hour");

            for (TeachingCourse course : courses) {
                System.out.printf("%-10s %-35s %-10d %-8d %-10d %-12.1f%n",
                    course.courseCode, course.courseName, course.semester,
                    course.session, course.students,
                    computeCreditHour(course.creditHour, course.students));
            }
        }

        private static class TeachingCourse {
            private final String courseCode;
            private final String courseName;
            private final int semester;
            private final int session;
            private final double creditHour;
            private final int students;

            TeachingCourse(String courseCode, String courseName, int semester,
                           int session, double creditHour, int students) {
                this.courseCode = courseCode;
                this.courseName = courseName;
                this.semester = semester;
                this.session = session;
                this.creditHour = creditHour;
                this.students = students;
            }
        }
    }

    //Q4
    private static class DicePlayer {
        private final String name;
        private int score;

        DicePlayer(String name) {
            this.name = name;
            this.score = 0;
        }

        String getName() {
            return name;
        }

        int getScore() {
            return score;
        }

        void addScore(int points) {
            score += points;
        }

        void setScore(int score) {
            this.score = score;
        }
    }

    private static class DiceGame {
        private final Random random = new Random();

        void playFirstGame() {
            System.out.println("\nFirst dice game:");
            DicePlayer first = new DicePlayer("Player 1");
            DicePlayer second = new DicePlayer("Player 2");

            while (true) {
                if (takeFirstGameTurn(first)) {
                    System.out.println(first.getName() + " wins the first game!");
                    break;
                }
                if (takeFirstGameTurn(second)) {
                    System.out.println(second.getName() + " wins the first game!");
                    break;
                }
            }
        }

        private boolean takeFirstGameTurn(DicePlayer player) {
            while (true) {
                int firstDice = rollDice();
                int secondDice = rollDice();
                int points = firstDice + secondDice;
                player.addScore(points);

                System.out.printf("%s rolls %d and %d (+%d), total = %d%n",
                    player.getName(), firstDice, secondDice, points,
                    player.getScore());

                if (player.getScore() >= 100) {
                    return true;
                }
                if (firstDice != secondDice) {
                    return false;
                }
                System.out.println("Both dice are equal. " + player.getName()
                    + " rolls again.");
            }
        }

        void playSecondGame() {
            System.out.println("\nSecond dice game:");
            DicePlayer first = new DicePlayer("Player 1");
            DicePlayer second = new DicePlayer("Player 2");

            while (true) {
                if (takeSecondGameTurn(first)) {
                    System.out.println(first.getName() + " wins the second game!");
                    break;
                }
                if (takeSecondGameTurn(second)) {
                    System.out.println(second.getName() + " wins the second game!");
                    break;
                }
            }
        }

        private boolean takeSecondGameTurn(DicePlayer player) {
            int scoreBeforeTurn = player.getScore();

            int firstDice = rollDice();
            player.addScore(firstDice);
            System.out.printf("%s rolls %d, total = %d%n",
                player.getName(), firstDice, player.getScore());

            if (firstDice == 6) {
                int secondDice = rollDice();
                player.addScore(secondDice);
                System.out.printf("%s rolls again: %d, total = %d%n",
                    player.getName(), secondDice, player.getScore());

                if (secondDice == 6) {
                    player.setScore(scoreBeforeTurn);
                    System.out.println(player.getName()
                        + " rolled 6 twice and scores nothing this turn.");
                    return false;
                }
            }

            if (player.getScore() > 100) {
                player.setScore(scoreBeforeTurn);
                System.out.println(player.getName()
                    + " exceeded 100, so the last score is not counted.");
            }

            return player.getScore() == 100;
        }

        private int rollDice() {
            return random.nextInt(6) + 1;
        }
    }
}
