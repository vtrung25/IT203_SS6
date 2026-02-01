package Bai1;

public class Student {

        String studentID;
        String fullName;
        int birthOfYear;
        double score;
        public Student(String svID, String hovaten, int namsinh, double diemtb){
            this.studentID = svID;
            this.fullName = hovaten;
            this.birthOfYear = namsinh;
            this.score = diemtb;
        }
    void display(){
        System.out.println("Thông tin sinh viên");
        System.out.printf("Mã sinh viên: %s\nHọ và tên: %s\nNăm sinh: %d\nĐiểmTB: %2f\n\n", studentID, fullName, birthOfYear, score);
    }
}
