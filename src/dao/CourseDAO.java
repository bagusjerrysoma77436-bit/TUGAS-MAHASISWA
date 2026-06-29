/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;
import java.sql.Statement;
/**
 *
 * @author bagus
 */
public class CourseDAO {
    private Connection conn;
    public CourseDAO(){
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, e);
        }
    }
    
    //Create Course
    public int create(Course course){
        try {
            String sql = "INSERT INTO courses (name, code, sks, smester) VALUES(?,?,?,?)";
            PreparedStatement st = conn.prepareStatement(sql);
            
            st.setString(1, course.getCoursename());
            st.setString(2, course.getCode());
            st.setInt(3, course.getSks());
            st.setInt(4, course.getSmester());
            st.executeUpdate();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    //pengecek code sudah ada atau belum
    public boolean isCodeExists(String code) {
    String sql = "SELECT COUNT(*) FROM courses WHERE code = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, code);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                // Jika hasilnya lebih dari 0, berarti code sudah ada
                return rs.getInt(1) > 0;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
    }
    
    //select/ read user
    public List<Course> getCourse(){
        List<Course> courses = new ArrayList<>();
        
        try {
            String sql = "SELECT * FROM courses";
            PreparedStatement st = conn.prepareCall(sql);
            
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                
                int id = rs.getInt("courseID");
                String code = rs.getString("code");
                String name = rs.getString("name");
                int sks = rs.getInt("sks");
                int smester = rs.getInt("smester");
                
                courses.add(new Course(code, name, sks, smester));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
         
    }
    // update
    public int update(Course course, String code){
        try {
            String sql = "UPDATE courses SET code=? , name=?, sks=?, smester=? WHERE code=? ";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, course.getCode());
            st.setString(2, course.getCoursename());
            st.setInt(3, course.getSks());
            st.setInt(4, course.getSmester());
            st.setString(5, code);
            st.executeUpdate();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    //delet
    public int delete(String code){
        try {
            String sql = "DELETE FROM courses WHERE code=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, code);
            st.executeUpdate();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    //pagination
    public List<Course> getWithPagination(int limit, int offset) throws SQLException {
    List<Course> courses = new ArrayList<>();
    String sql = "SELECT * FROM courses ORDER BY courseID DESC LIMIT ? OFFSET ?";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String code = rs.getString("code");
                int sks = rs.getInt("sks");
                int smester = rs.getInt("smester");
                
                courses.add(new Course(code, name, sks, smester));
            }
        }
    }
    return courses;
   }
    
    //search
    public List<Course> searchStudents(String keyword) throws SQLException {
    List<Course>  courses = new ArrayList<>();
    String sql = "SELECT * FROM courses WHERE code LIKE ? OR name LIKE ? ORDER BY courseID DESC";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String code = rs.getString("code");
                int sks = rs.getInt("sks");
                int smester = rs.getInt("smester");
                
                courses.add(new Course(code, name, sks, smester));
            }
        }
    }
    return courses;
}
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT courseID, code, name, sks, smester FROM courses ORDER BY name";
        try (Connection conn = config.DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Course c = new Course(
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getInt("sks"),
                    rs.getInt("smester")
                );
                c.setCourseID(rs.getInt("courseID"));
                courses.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error Get All Courses: " + e.getMessage());
        }
        return courses;
    }
    
    public List<String> getAllCourseNames() {
    List<String> names = new ArrayList<>();
    String sql = "SELECT name FROM courses";
    try (Connection conn = config.DBConnection.getConnection();
         Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            names.add(rs.getString("name"));
        }
    } catch (SQLException e) {
        System.out.println("Error Get Names: " + e.getMessage());
    }
    return names;
}
    
}
