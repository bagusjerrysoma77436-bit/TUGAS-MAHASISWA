/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author bagus
 */
public class Student extends Person{
    private int studentID;
    private String nim;
    private String studyProgram;
    private ArrayList<KRS> krsList;

    
    public Student(String name, String nik, String nim, String studyProgram){
        super(name, nik);
        
        this.nim = nim;
        this.studyProgram = studyProgram;
        krsList = new ArrayList<>();
        
    }
    @Override
    public String toString() {
        return this.name; 
    }
    public String getNim() {
        return nim;
    }
    

    public String getName() {
        return name;
    }
    public String getNik(){
        return nik;
    }

    public String getStudyProgram() {
        return studyProgram;
    }
    public void addKRS(KRS krs){
        krsList.add(krs);
    }
    public int getStudentID(){
        return studentID;
    }
    
    public void setStudenID(int studentID){
        this.studentID = studentID;
    }
    
}
