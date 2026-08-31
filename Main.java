import java.util.Scanner;

class ReportCard {
    String name;
    int grade;
    int admissionNo;
    int rollNo;

    int english, maths, sScience, chemistry, physics, biology;
    int totalMarks;
    double average;

    // 1. Input lene ka method
    void inputDetails(Scanner sc) {
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Grade/Class: ");
        grade = sc.nextInt();

        System.out.print("Enter Admission Number: ");
        admissionNo = sc.nextInt();

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();

        System.out.print("Enter English marks: ");
        english = sc.nextInt();

        System.out.print("Enter Mathematics marks: ");
        maths = sc.nextInt();

        System.out.print("Enter Social Science marks: ");
        sScience = sc.nextInt();

        System.out.print("Enter Chemistry marks: ");
        chemistry = sc.nextInt();

        System.out.print("Enter Physics marks: ");
        physics = sc.nextInt();

        System.out.print("Enter Biology marks: ");
        biology = sc.nextInt();
    }

    // 2. Calculation ka method
    void calculate() {
        totalMarks = english + maths + sScience + chemistry + physics + biology;
        average = totalMarks / 6.0;
    }

    // 3. Simple println se print karne ka method
    void printReportCard() {
        System.out.println("\n----------------------------------------");
        System.out.println("              REPORT CARD");
        System.out.println("NAME: " + name);
        System.out.println("GRADE: " + grade + " | ROLL: " + rollNo + " | ADM: " + admissionNo);
        System.out.println("----------------------------------------");
        System.out.println("SUBJECT\t\t\tMARK");
        System.out.println("----------------------------------------");
        System.out.println("English\t\t\t" + english);
        System.out.println("Mathematics\t\t" + maths);
        System.out.println("Social Science\t\t" + sScience);
        System.out.println("Chemistry\t\t" + chemistry);
        System.out.println("Physics\t\t\t" + physics);
        System.out.println("Biology\t\t\t" + biology);
        System.out.println("----------------------------------------");
        System.out.println("TOTAL: " + totalMarks + "   AVERAGE: " + average);
        System.out.println("----------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ReportCard card = new ReportCard();

        card.inputDetails(sc);
        card.calculate();
        card.printReportCard();

        sc.close();
    }
}