public class Student {
    private int studentId;
    private String name;
    private String email;

    // Constructor untuk menginisialisasi objek Student
    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    // Metode untuk menampilkan informasi dasar
    public void displayInfo() {
        System.out.println("--- Student Info ---");
        System.out.println("ID: " + this.studentId);
        System.out.println("Name: " + this.name);
        System.out.println("Email: " + this.email);
    }
}