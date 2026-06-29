/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.List;
import model.Course;
import dao.CourseDAO;
import java.util.ArrayList;
import java.sql.SQLException;
/**
 *
 * @author bagus
 */
public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();
    
    public int create(Course course){
         if(courseDAO.isCodeExists(course.getCode())){
            return -1;
        }
        return courseDAO.create(course);
    }
    
    public List<Course> getCourse(){
        return courseDAO.getCourse();
    }
    
    public int update(Course course, String code){
        return courseDAO.update(course, code);
    }
    
    public int delet(String code){
        return courseDAO.delete(code);
    }
    
    public List<Course> getDataWithPargination(int limit, int offset){
        try {
            return courseDAO.getWithPagination(limit, offset);
        } catch (SQLException e) {
            System.out.println("Error Controller (Pagination)" + e.getMessage());
            return null;
        }
    }
    
    public List<Course> search(String keyword){
        try {
            return courseDAO.searchStudents(keyword);
        } catch (SQLException e) {
            System.out.println("Error Controller (search)" + e.getMessage());
            return null;
        }
    }
    public static List<Course> getAllCourses(){
        return new CourseDAO().getAllCourses();
    }
    
}
