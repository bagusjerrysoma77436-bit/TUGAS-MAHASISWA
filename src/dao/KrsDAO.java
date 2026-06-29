
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.KRS;
import config.DBConnection; 

/**
 *
 * @author bagus
 */
public class KrsDAO implements KrsDAOInterface {

    private Connection conn;

    public KrsDAO() throws SQLException {
        
        this.conn = DBConnection.getConnection(); 
    }

    @Override
    public boolean insert(KRS krs) {
       
        String sql = "INSERT INTO krs (student_id, course_id, lecturer_id, smester, sikap, uts, uas, grade) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, krs.getStudentID());
            ps.setInt(2, krs.getCourseID());
            ps.setInt(3, krs.getLecturerID());
            ps.setInt(4, krs.getSemester());
            ps.setDouble(5, krs.getSikap());
            ps.setDouble(6, krs.getUts());
            ps.setDouble(7, krs.getUas());
            ps.setString(8, krs.getGrade());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Insert KRS: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(KRS krs) {
   
        String sql = "UPDATE krs SET student_id = ?, course_id = ?, lecturer_id = ?, "
                   + "smester = ?, sikap = ?, uts = ?, uas = ?, grade = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, krs.getStudentID());
            ps.setInt(2, krs.getCourseID());
            ps.setInt(3, krs.getLecturerID());
            ps.setInt(4, krs.getSemester());
            ps.setDouble(5, krs.getSikap());
            ps.setDouble(6, krs.getUts());
            ps.setDouble(7, krs.getUas());
            ps.setString(8, krs.getGrade());
            ps.setInt(9, krs.getId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Update KRS: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM krs WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Delete KRS: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<KRS> getAll() {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT k.*, "
                   + "s.name AS student_name, s.nim, s.studyProgram AS study_program, "
                   + "c.name AS course_name, "
                   + "l.name AS lecturer_name "
                   + "FROM krs k "
                   + "JOIN students s ON k.student_id = s.studentID "
                   + "JOIN courses c ON k.course_id = c.courseID "
                   + "JOIN lectures l ON k.lecturer_id = l.lectureID "
                   + "ORDER BY k.id DESC";
                    
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                KRS krs = mapResultSetToKRS(rs);
                list.add(krs);
            }
        } catch (SQLException e) {
            System.out.println("Error Get All KRS: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<KRS> search(String keyword) {
        List<KRS> list = new ArrayList<>();
        String sql = "SELECT k.*, "
                   + "s.name AS student_name, s.nim, s.studyProgram AS study_program, "
                   + "c.name AS course_name, "
                   + "l.name AS lecturer_name "
                   + "FROM krs k "
                   + "JOIN students s ON k.student_id = s.studentID "
                   + "JOIN courses c ON k.course_id = c.courseID "
                   + "JOIN lectures l ON k.lecturer_id = l.lectureID "
                   + "WHERE s.name LIKE ? OR s.nim LIKE ? OR c.name LIKE ? "
                   + "ORDER BY k.id DESC";
                   
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
             
            String queryKeyword = "%" + keyword + "%";
            ps.setString(1, queryKeyword);
            ps.setString(2, queryKeyword);
            ps.setString(3, queryKeyword);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                   
                    KRS krs = mapResultSetToKRS(rs);
                    list.add(krs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error Search KRS: " + e.getMessage());
        }
        return list;
    }

    
    private KRS mapResultSetToKRS(ResultSet rs) throws SQLException {
        KRS krs = new KRS();
        krs.setId(rs.getInt("id"));
        krs.setStudentID(rs.getInt("student_id"));
        krs.setCourseID(rs.getInt("course_id"));
        krs.setLecturerID(rs.getInt("lecturer_id"));
        
        
        krs.setSemester(rs.getInt("smester")); 
        
        krs.setSikap(rs.getDouble("sikap"));
        krs.setUts(rs.getDouble("uts"));
        krs.setUas(rs.getDouble("uas"));
        krs.setGrade(rs.getString("grade"));

       
        krs.setStudentName(rs.getString("student_name"));
        krs.setNim(rs.getString("nim"));
        krs.setStudyProgram(rs.getString("study_program"));
        krs.setCourseName(rs.getString("course_name"));
        krs.setLecturerName(rs.getString("lecturer_name"));
        
        return krs;
    }
}