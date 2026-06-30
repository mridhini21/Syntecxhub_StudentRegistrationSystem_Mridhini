public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(
                101,
                "Meera",
                20,
                "Computer Science",
                "student001@gmail.com"
        );

        dao.addStudent(s1);

        dao.viewStudents();

        dao.updateStudent(101, "student001@gmail.com");

        dao.deleteStudent(101);
    }
}