import java.util.Scanner;

class exploment {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the salary:");
            int salary = sc.nextInt();

            int bonusPercentage = 0;
            int bonus;

            if (salary < 50000) {
                bonusPercentage = 10;
            } 
            else if (salary >= 50000 && salary <= 100000) {
                bonusPercentage = 20;
            } 
            else {
                bonusPercentage = 25;
            }

            bonus = salary * bonusPercentage / 100;

            System.out.println("Salary = " + salary);
            System.out.println("Bonus = " + bonus);
        }
    }
}
