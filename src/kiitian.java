import java.util.Scanner;

abstract class StudentDetails {
    int rollno;
    long regno;

    void getinput(int r, long reg) {
        rollno = r;
        regno = reg;
    }

    abstract void course();
}

class KiitianStudent extends StudentDetails {
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }

    void displayDetails() {
        System.out.println("Rollno - " + rollno);
        System.out.println("Registration no - " + regno);
        course();
    }
}

class CollegeDriver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Roll Number");
        int roll = sc.nextInt();

        System.out.println("Enter Registration Number");
        long reg = sc.nextLong();

        StudentDetails student = new KiitianStudent();
        student.getinput(roll, reg);

        KiitianStudent kiitian = (KiitianStudent) student;
        kiitian.displayDetails();
    }
}