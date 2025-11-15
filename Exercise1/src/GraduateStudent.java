public class GraduateStudent extends Student {
    private String thesisTopic;

    // Constructor yang memanggil konstruktor induk menggunakan `super`
    public GraduateStudent(int studentId, String name, String email, String thesisTopic) {
        super(studentId, name, email); // Panggil konstruktor Student
        this.thesisTopic = thesisTopic; // Inisialisasi atribut baru
    }

    // Metode yang ditimpa (overridden) untuk menambahkan info tesis
    @Override
    public void displayInfo() {
        super.displayInfo(); // Panggil metode displayInfo() dari Student
        System.out.println("Thesis Topic: " + this.thesisTopic);
    }
}