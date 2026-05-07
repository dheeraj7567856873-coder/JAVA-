public class calculateGrade {
    static class Student {
        String name;
        int marks;
        char grade;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
            this.grade = calculateGrade(marks);
        }

        static char calculateGrade(int marks) {
            if (marks > 90)
                return 'A';
            if (marks > 80)
                return 'B';
            if (marks > 70)
                return 'C';
            return 'F';
        }

        void display() {
            System.out.println("name=" + name);
            System.out.println("marks=" + marks);
            System.out.println("grade=" + grade);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Student[] students = new Student[10];

        students[0] = new Student("dheeraj", 75);
        students[1] = new Student("john", 95);
        students[2] = new Student("riya", 85);
        students[3] = new Student("arjun", 65);

        for (Student s : students) {
            if (s != null) {
                s.display();
            }
        }
    }
}
