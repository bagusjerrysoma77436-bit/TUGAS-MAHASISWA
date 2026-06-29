/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.List;
import model.Student;
import dao.StudentDAO;
import java.sql.SQLException;
/**
 *
 * @author bagus
 */
public class StudentController {
    private StudentDAO studentDAO = new StudentDAO();

    public int create(Student student) {
        if(studentDAO.isNimExists(student.getNim())){
            return -1;
        }
        
        return studentDAO.create(student);
    }

    
    public int update(Student student, String nim) {
        return studentDAO.update(student, nim);
    }

    public int delete(String nim) {
        return studentDAO.delete(nim);
    }
    
    public List<Student> getStudentsPage(int limit, int offset){
        try {
            return studentDAO.getStudentsWithPagination(limit, offset);
        } catch (SQLException e) {
            System.out.println("Error Controller (Pagination)" + e.getMessage());
            return null;
        }
    }
    
    public List<Student> search(String keyword){
        try {
            return studentDAO.searchStudents(keyword);
        } catch (SQLException e) {
            System.out.println("Error Controller (search)" + e.getMessage());
            return null;
        }
    }
    public static List<Student> getAllStudents(){
        return new StudentDAO().getAllStudents();
    }
    
    
}
