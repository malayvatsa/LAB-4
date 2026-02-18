import java.util.Scanner;

class StudentRecord {
    int rollno;
    String name;

    StudentRecord(int r, String n) {
        rollno = r;
        name = n;
    }

    public boolean equals(Object obj) {
        StudentRecord s = (StudentRecord) obj;
        if (rollno == s.rollno && name.equals(s.name))
            return true;
        else
            return false;
    }
}

class StudentComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first student roll number");
        int r1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter first student name");
        String n1 = sc.nextLine();

        System.out.println("Enter second student roll number");
        int r2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter second student name");
        String n2 = sc.nextLine();

        StudentRecord s1 = new StudentRecord(r1, n1);
        StudentRecord s2 = new StudentRecord(r2, n2);

        if (s1.equals(s2))
            System.out.println("Both students are equal");
        else
            System.out.println("Students are not equal");
    }
}