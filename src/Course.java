public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            System.out.println("Course size must be positive. Setting default size to 5");
            this.students = new Student[5];
        }
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Cannot add a null student");
            return;
        }
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Invalid index " + index + " for course " + courseName);
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student topStudent = null;
        int maxCredits = -1;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getCredits() > maxCredits) {
                maxCredits = students[i].getCredits();
                topStudent = students[i];
            }
        }
        return topStudent;
    }

    public String toString() {
        int enrolledCount = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                enrolledCount++;
            }
        }
        return "Course{courseName='" + courseName + "', instructor='" + instructor +
                "', enrolled=" + enrolledCount + "/" + students.length +
                ", averageGPA=" + courseAverageGPA() + "}";
    }
}