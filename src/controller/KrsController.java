package controller;

import dao.KrsDAO;
import java.sql.SQLException;
import java.util.List;
import model.KRS;


public class KrsController {
    
    private dao.StudentDAO studentDao = new dao.StudentDAO();
    private dao.CourseDAO courseDao = new dao.CourseDAO();
    private dao.LecturerDAO lecturerDao = new dao.LecturerDAO();
    
    private final KrsDAO dao;

    public KrsController() throws SQLException {
        this.dao = new KrsDAO();
    }

    // Mengambil semua data dari database lewat DAO
    public List<KRS> getAllKrs() {
        return dao.getAll();
    }

    // Mencari data lewat DAO
    public List<KRS> searchKrs(String keyword) {
        return dao.search(keyword);
    }

    // Menerima Objek Model dari View, lalu menyuruh DAO menyimpannya
    public boolean insertKrs(KRS krs) {
        
        krs.calculateGrade(); 
        return dao.insert(krs);
    }

    // Menerima Objek Model dari View untuk diperbarui ke database
    public boolean updateKrs(KRS krs) {
        krs.calculateGrade();
        return dao.update(krs);
    }

    // Menghapus data berdasarkan ID
    public boolean deleteKrs(int id) {
        return dao.delete(id);
    }
    
    public List<String> getStudentDropdownList() {
    return studentDao.getAllStudentNames();
}

    public List<String> getCourseDropdownList() {
    return courseDao.getAllCourseNames();
}

    public List<String> getLecturerDropdownList() {
    return lecturerDao.getAllLecturerNames();
}
}