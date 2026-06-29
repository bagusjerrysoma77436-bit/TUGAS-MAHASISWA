/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Lecturer;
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
public class LecturerDAO {
    private Connection conn;
    public LecturerDAO(){
        try {
            conn = DBConnection.getConnection();
        } catch (Exception ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //create
    public int create(Lecturer lecturer){
        try {
            String sql = "INSERT INTO lectures (name, nik, nidn, expertise) VALUES (?,?,?,?)";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, lecturer.getNama());
            st.setString(2, lecturer.getNik());
            st.setString(3, lecturer.getNidn());
            st.setString(4, lecturer.getExpertise());
            st.executeUpdate();
            return 1;
            
        } catch (SQLException ex) {
            return 0;
        }
    }
    
    //select/read user
    public List<Lecturer> getLecturers(){
        List<Lecturer> lecturers = new ArrayList<>();
        
        try {
            String sql = "SELECT * FROM lectures";
            PreparedStatement st = conn.prepareStatement(sql);
            
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                String name = rs.getString("name");
                String nidn = rs.getString("nidn");
                String nik = rs.getString("nik");
                String expertise = rs.getString("expertise");
                
                lecturers.add(new Lecturer(name, nik, nidn, expertise));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lecturers;
    }
    
    //update
    public int update(Lecturer lecturer, String nidn){
        try {
            String sql = "UPDATE lectures SET name=?, expertise=? WHERE nidn=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, lecturer.getNama());
            st.setString(2, lecturer.getExpertise());
            st.setString(3, lecturer.getNidn());
            
            st.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }
    //delete
    public int delete(String nidn){
        try {
            String sql = "DELETE FROM lectures WHERE nidn=?";
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, nidn);
            st.executeUpdate();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
        
    }
    
    //pagination
    public List<Lecturer> getWithPagination(int limit, int offset) throws SQLException {
    List<Lecturer> lecturers = new ArrayList<>();
    String sql = "SELECT * FROM lectures ORDER BY lectureID DESC LIMIT ? OFFSET ?";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String nidn = rs.getString("nidn");
                String nik = rs.getString("nik");
                String expertise = rs.getString("expertise");
                
                lecturers.add(new Lecturer(name, nik, nidn, expertise));
            }
        }
    }
    return lecturers;
   }
    
    //search
    public List<Lecturer> searchStudents(String keyword) throws SQLException {
    List<Lecturer>  lecturers = new ArrayList<>();
    String sql = "SELECT * FROM lectures WHERE nidn LIKE ? OR name LIKE ? ORDER BY lectureID DESC";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                
                String name = rs.getString("name");
                String nidn = rs.getString("nidn");
                String nik = rs.getString("nik");
                String expertise = rs.getString("expertise");
                
                lecturers.add(new Lecturer(name, nik, nidn, expertise));
            }
        }
    }
    return lecturers;
}
    //pengecekan nidn
    public boolean isNIDNExists(String nidn) {
    String sql = "SELECT COUNT(*) FROM lectures WHERE nidn = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, nidn);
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
    
    public List<Lecturer> getAllLecturers() {
        List<Lecturer> lecturers = new ArrayList<>();
        
        String sql = "SELECT lectureID, name, nik, nidn, expertise FROM lectures ORDER BY name";
        try (Connection conn = config.DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Lecturer l = new Lecturer(
                    rs.getString("name"),
                    rs.getString("nik"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                );
                l.setLectureID(rs.getInt("lectureID"));
                lecturers.add(l);
            }
        } catch (SQLException e) {
            System.out.println("Error Get All Lecturers: " + e.getMessage());
        }
        return lecturers;
    }
   
    
    public List<String> getAllLecturerNames() {
    List<String> names = new ArrayList<>();
    String sql = "SELECT name FROM lectures";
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
