package Basic;

import java.util.Scanner;

/* 

class Student {
    String name;
    int marks;
    char grade;

    // Constructor
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Method to calculate grade
    char calculateGrade(int marks) {
        if (marks >= 90)
            return 'A';
        else if (marks >= 80)
            return 'B';
        else if (marks >= 70)
            return 'C';
        else if (marks >= 60)
            return 'D';
        else
            return 'F';
    }

    // Method to display student details
    void display() {
        System.out.println("Name: " + name + "\tMarks: " + marks + "\tGrade: " + grade);
    }
}

// Main class
public class Grade {
    public static void main(String[] args) {
        // Create an array of 10 Student objects
        Student[] students = new Student[10];

        students[0] = new Student("Dheeraj", 97);
        students[1] = new Student("Neha", 82);
        students[2] = new Student("Ravi", 76);
        students[3] = new Student("Priya", 64);
        students[4] = new Student("Sumit", 59);
        students[5] = new Student("Kiran", 88);
        students[6] = new Student("Rahul", 91);
        students[7] = new Student("Sneha", 73);
        students[8] = new Student("Deepak", 68);
        students[9] = new Student("Pooja", 85);

        // Display all student details
        for (Student s : students) {
            s.display();
            System.out.println();
        }
    }
}
*/
public class Grade {
            public static void main(String[] args) {
                Scanner input=new Scanner(System.in);
                System.out.println("enter your precentage=");
                float precentage=input.nextFloat();
                if(precentage>=90){
                    System.out.println(" A ");
                }
                else if(precentage>=75){
                    System.out.println(" B ");
                }
                else if(precentage>=60){
                    System.out.println(" C ");
                }
                else if(precentage>=30){
                    System.out.println(" D ");
                
                }
                else{
                    System.out.println("SORRY, YOU ARE FAIL IN THE EXAMINATION");
                }

            }
    
}