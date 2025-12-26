package Savarjisho1;

public class University {
    String name;
    boolean isState;
    int facultyCount;

    public University(String name, boolean isState, int facultyCount) {
        this.name = name;
        this.isState = isState;
        this.facultyCount = facultyCount;
    }

    public void printInfo() {
        System.out.println("University: " + name);
        System.out.println("State University: " + isState);
        System.out.println("Faculty Count: " + facultyCount);
    }

    // Inner class Student
    public class Student {
        String firstName;
        String lastName;
        int age;
        String personalId;
        double avgGrade;
        int course;

        public Student(String firstName, String lastName, int age, String personalId, double avgGrade, int course) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
            this.personalId = personalId;
            this.avgGrade = avgGrade;
            this.course = course;
        }

        public void printInfo() {
            System.out.println("Student: " + firstName + " " + lastName);
            System.out.println("Age: " + age);
            System.out.println("Personal ID: " + personalId);
            System.out.println("Average Grade: " + avgGrade);
            System.out.println("Course: " + course);
        }
    }
}
