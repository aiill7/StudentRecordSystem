/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.ArrayList;

public class MainTest {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student("1", "Sara", 4.5, "CS", 2));
        manager.addStudent(new Student("2", "Lama", 3.9, "IT", 3));
        manager.addStudent(new Student("3", "Reem", 4.8, "CS", 2));

        // حفظ
        FileHandler.saveToFile("students.csv", manager.getStudents());

        // تحميل
        ArrayList<Student> loaded = FileHandler.loadFromFile("students.csv");

        // تقارير
        ReportGenerator.reportByGPA(loaded);
        ReportGenerator.reportByDepartment(loaded);
        ReportGenerator.reportByYear(loaded);
    }
}