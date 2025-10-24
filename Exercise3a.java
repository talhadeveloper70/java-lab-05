import java.util.Scanner;

public class Exercise3a {
    private int rollNo;
    private String name;
    private int[] marks = new int[3];

    
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.println("Enter Marks of 3 Subjects:");
        for (int i = 0; i < 3; i++) {
        marks[i] = sc.nextInt();
        }
    }

    
    public void show() {
        System.out.println("\nRoll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.print("Marks: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println("\nTotal: " + total());
        System.out.println("Average: " + avg());
    }

    
    public int total() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum;
    }

    
    public double avg() {
        return total() / 3.0;
    }


    public static void main(String[] args) {
        Exercise3a student = new Exercise3a();
        student.input();
        student.show();
        
    }
}
