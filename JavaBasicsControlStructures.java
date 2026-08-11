public class JavaBasicsControlStructures {

    public static void main(String[] args) {

        // 1. Variables and Data Types
        int age = 20;
        double salary = 25000.50;
        char grade = 'A';
        String name = "Sharath";
        boolean student = true;

        System.out.println("===== VARIABLES AND DATA TYPES =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + student);

        // 2. If-Else Statement
        int number = -5;

        System.out.println("\n===== IF-ELSE =====");

        if (number > 0) {
            System.out.println(number + " is Positive");
        } else if (number < 0) {
            System.out.println(number + " is Negative");
        } else {
            System.out.println(number + " is Zero");
        }

        // 3. Switch Statement
        int day = 2;

        System.out.println("\n===== SWITCH STATEMENT =====");

        switch (day) {
            case 1:
                System.out.println("Day " + day + ": Sunday");
                break;

            case 2:
                System.out.println("Day " + day + ": Monday");
                break;

            case 3:
                System.out.println("Day " + day + ": Tuesday");
                break;

            case 4:
                System.out.println("Day " + day + ": Wednesday");
                break;

            case 5:
                System.out.println("Day " + day + ": Thursday");
                break;

            case 6:
                System.out.println("Day " + day + ": Friday");
                break;

            case 7:
                System.out.println("Day " + day + ": Saturday");
                break;

            default:
                System.out.println("Invalid day number");
        }

        // 4. For Loop
        System.out.println("\n===== FOR LOOP =====");
        System.out.println("First 10 natural numbers:");

        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }

        // 5. While Loop
        System.out.println("\n\n===== WHILE LOOP =====");

        int i = 1;
        int sum = 0;

        while (i <= 10) {
            sum = sum + i;
            i++;
        }

        System.out.println("Sum of numbers from 1 to 10: " + sum);

        // 6. Do-While Loop
        System.out.println("\n===== DO-WHILE LOOP =====");
        System.out.println("Numbers from 10 to 1:");

        int j = 10;

        do {
            System.out.print(j + " ");
            j--;
        } while (j >= 1);

        // 7. Arithmetic Operators
        System.out.println("\n\n===== ARITHMETIC OPERATORS =====");

        int a = 20;
        int b = 10;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // 8. Relational Operators
        System.out.println("\n===== RELATIONAL OPERATORS =====");

        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

        // 9. Logical Operators
        System.out.println("\n===== LOGICAL OPERATORS =====");

        boolean condition1 = age >= 18;
        boolean condition2 = student;

        System.out.println("Age >= 18 AND Student: "
                + (condition1 && condition2));

        System.out.println("Age >= 18 OR Student: "
                + (condition1 || condition2));

        System.out.println("NOT Student: "
                + (!student));

        System.out.println("\n===== PROGRAM COMPLETED SUCCESSFULLY =====");
    }
}