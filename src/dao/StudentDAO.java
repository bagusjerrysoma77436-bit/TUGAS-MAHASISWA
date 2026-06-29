/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Student;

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
public class StudentDAO {
    private Connection conn;
    public StudentDAO() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, e);
        }
    }
    //create user
    public int create(Student student){
        try {
            String sql = "INSERT INTO students (nim, name, nik, studyProgram) VALUES(?,?,?,?)";
            PreparedStatement st = conn.prepareStatement(sql);
           
            st.setString(1, student.getNim());
            st.setString(2, student.getName());
            st.setString(3, student.getNik());
            st.setString(4, student.getStudyProgram());
            st.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }
   
    
    //update Student
    public int update(Student student, String nim){
        try {
            String sql = "UPDATE students SET name=?, nik=?, studyProgram=?, nim=? WHERE nim=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, student.getName());
            st.setString(2, student.getNik());
            st.setString(3, student.getStudyProgram());
            st.setString(4, student.getNim());
            st.setString(5, nim);
            st.executeUpdate();
            return 1;
        } catch (Exception e) {
            return 0;
        }
    }
    //delet user
    public int delete(String nim){
        try {
            String sql = "DELETE FROM students  WHERE nim=?";
            PreparedStatement st =conn.prepareStatement(sql);
            st.setString(1, nim);
            st.executeUpdate();
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    //read student
    //pagination
    public List<Student> getStudentsWithPagination(int limit, int offset) throws SQLException {
    List<Student> students = new ArrayList<>();
    String sql = "SELECT * FROM students ORDER BY studentID DESC LIMIT ? OFFSET ?";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String nim = rs.getString("nim");
                String nik = rs.getString("nik");
                String studyProgram = rs.getString("studyProgram");
                
                students.add(new Student(name, nik, nim, studyProgram));
            }
        }
    }
    return students;
   }
    
    //search
    public List<Student> searchStudents(String keyword) throws SQLException {
    List<Student>  students = new ArrayList<>();
    String sql = "SELECT * FROM students WHERE nim LIKE ? OR name LIKE ? ORDER BY studentID DESC";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String nim = rs.getString("nim");
                String nik = rs.getString("nik");
                String studyProgram = rs.getString("studyProgram");
                
                students.add(new Student(name, nik, nim, studyProgram));
            }
        }
    }
    return students;
}
    public boolean isNimExists(String nim) {
    String sql = "SELECT COUNT(*) FROM students WHERE nim = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, nim);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                // Jika hasilnya lebih dari 0, berarti NIM sudah ada
                return rs.getInt(1) > 0;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
    }
    
    public List<String> getAllStudentNames() {
    List<String> names = new ArrayList<>();
    String sql = "SELECT name FROM students";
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
     public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT studentID, nim, name, nik, studyProgram FROM students ORDER BY name";
        try (Connection conn = config.DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getString("name"),
                    rs.getString("nik"),
                    rs.getString("nim"),
                    rs.getString("studyProgram")
                );
                s.setStudenID(rs.getInt("studentID"));
                students.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error Get All Students: " + e.getMessage());
        }
        return students;
    }
}
