public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alikhan", "S01", "Big Data");
        Student s2 = new Student("Amina", "S02", "Big Data");
        Student s3 = new Student("Daniyar", "S03", "CS");
        Student s4 = new Student("Madina", "S04", "SE");
        Student s5 = new Student("Dias", "S05", "IT");

        s1.updateGPA(3.8);
        s1.addCredits(45);

        s2.updateGPA(3.9);
        s2.addCredits(60);

        s3.updateGPA(3.1);
        s3.addCredits(30);

        s4.updateGPA(3.6);
        s4.addCredits(50);

        s5.updateGPA(2.8);
        s5.addCredits(25);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        System.out.println();

        Course course = new Course("OOP", "Aidana Aidynkyzy", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.println();

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }
}