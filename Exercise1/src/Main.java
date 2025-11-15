public class Main {
    public static void main(String[] args) {
        // Buat array polimorfik
        Student[] studentList = new Student[3];

        // Masukkan objek Student dan GraduateStudent ke dalam array
        studentList[0] = new Student(101, "Alice", "alice@school.com");
        studentList[1] = new GraduateStudent(202, "Bob", "bob@school.com", "Quantum Computing");
        studentList[2] = new Student(103, "Charlie", "charlie@school.com");

        System.out.println("--- University Roster ---");

        // Loop melalui array dan panggil metode yang benar secara otomatis
        for (Student s : studentList) {
            s.displayInfo(); // Polimorfisme terjadi di sini!
            System.out.println();
        }
    }
}