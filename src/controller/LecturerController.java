/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Lecturer;
import dao.LecturerDAO;
import java.util.ArrayList;
import java.sql.SQLException;
/**
 *
 * @author bagus
 */

public class LecturerController {
    
    private LecturerDAO lecturerDAO = new LecturerDAO();
    
    public int create(Lecturer lecturer){
        
        if(lecturerDAO.isNIDNExists(lecturer.getNidn())){
            return -1;
        }
        
        return lecturerDAO.create(lecturer);
    }
   
    public int update(Lecturer lecturer, String nidn){
        return lecturerDAO.update(lecturer, nidn);
    }
    public int delete(String nidn){
        return lecturerDAO.delete(nidn);
    }
    public List<Lecturer> getAllLecturers(){
        return lecturerDAO.getAllLecturers();
    }
    
    public List<Lecturer> getLecturersWithPargination(int limit, int offset){
        try {
            return lecturerDAO.getWithPagination(limit, offset);
        } catch (SQLException e) {
            System.out.println("Error Controller (Pagination)" + e.getMessage());
            return null;
        }
    }
    
    public List<Lecturer> search(String keyword){
        try {
            return lecturerDAO.searchStudents(keyword);
        } catch (SQLException e) {
            System.out.println("Error Controller (search)" + e.getMessage());
            return null;
        }
    }
  
    
}
