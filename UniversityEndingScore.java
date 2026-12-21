import java.util.Scanner;

public class UniversityEndingScore {
    
    public static String getScore(int marks1, int marks2, int marks3) {
        String score;
        double average = ((marks1 + marks2 + marks3) / 3)/10;
        if (average >= 8.5 && marks1>50 && marks2>50 && marks3>50) {
            score = "First Division with Distinction";
        }
        else if (average>=6) {
            score = "First Division";
        }
        else if (average>=4) {
            score = "Pass";
        }
        else if (marks1<40 || marks2<40 || marks3<40) {
            score = "Fail";
        }
        else {
            score = "Fail";
        }
        return score;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of the student: ");
        int marks1 = sc.nextInt();
        if (marks1<0 || marks1 >100){
            System.out.println("Invalid marks. Please enter marks between 0 and 100.");
            marks1 = sc.nextInt();
        }
        int marks2 = sc.nextInt();
        if (marks2<0 || marks2 >100){
            System.out.println("Invalid marks. Please enter marks between 0 and 100.");
            marks2 = sc.nextInt();
        }
        int marks3 = sc.nextInt();
        if (marks3<0 || marks3 >100){
            System.out.println("Invalid marks. Please enter marks between 0 and 100.");
            marks3 = sc.nextInt();
        }
        System.out.println(getScore(marks1, marks2, marks3));
        sc.close();
    }
}
