class Student {
    String studentID;
    String studentName;
    String department;

    Student(String studentID, String studentName, String department) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.department = department;
    }

    void displayStudentDetails() {
        System.out.println("Student ID   : " + studentID);
        System.out.println("Student Name : " + studentName);
        System.out.println("Department   : " + department);
    }
}

class UndergraduateStudent extends Student {
    int semester;
    double cgpa;

    UndergraduateStudent(String studentID, String studentName,
                         String department, int semester, double cgpa) {
        super(studentID, studentName, department);
        this.semester = semester;
        this.cgpa = cgpa;
    }

    void displayUGDetails() {
        displayStudentDetails();
        System.out.println("Semester     : " + semester);
        System.out.println("CGPA         : " + cgpa);
    }
}

class PostgraduateStudent extends Student {
    String specialization;
    String researchTopic;

    PostgraduateStudent(String studentID, String studentName,
                        String department, String specialization,
                        String researchTopic) {
        super(studentID, studentName, department);
        this.specialization = specialization;
        this.researchTopic = researchTopic;
    }

    void displayPGDetails() {
        displayStudentDetails();
        System.out.println("Specialization: " + specialization);
        System.out.println("Research Topic: " + researchTopic);
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        UndergraduateStudent ug = new UndergraduateStudent(
                "UG101",
                "Rahul",
                "Computer Science",
                3,
                9.1
        );

        PostgraduateStudent pg = new PostgraduateStudent(
                "PG201",
                "Ananya",
                "Computer Science",
                "Artificial Intelligence",
                "Machine Learning"
        );

        System.out.println("===== UNDERGRADUATE STUDENT =====");
        ug.displayUGDetails();

        System.out.println();

        System.out.println("===== POSTGRADUATE STUDENT =====");
        pg.displayPGDetails();
    }
}