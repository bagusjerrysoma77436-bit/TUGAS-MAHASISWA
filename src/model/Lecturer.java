/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author bagus
 */
public class Lecturer extends Person{
    private String nidn;
    private String expertise;
    private int lectureID;
    
    public Lecturer(String name,String nik, String nidn, String expertise){
        super(name, nik);
        
        this.nidn = nidn;
        this.expertise = expertise;
    }
    public String toString(){
        return name;
    }
    public String getNama(){
        return name;
    }
    public String getExpertise(){
        return expertise;
    }
    public String getNik(){
        return nik;
    }
    public String getNidn(){
        return nidn;
    }
    
    public int getLectureID(){
        return lectureID;
    }
    
    public void setLectureID(int lectureID){
        this.lectureID = lectureID;
    }
}
