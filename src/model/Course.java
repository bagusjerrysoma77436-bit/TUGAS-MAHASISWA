/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author bagus
 */
public class Course {
    private String code;
    private String courseName;
    private int sks;
    private int smester;
    private int courseID;
    
    public Course(String code, String courseName, int sks, int smester){
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
        this.smester = smester;
    }
    public String toString(){
        return this.courseName;
        
    }
    public String getCode(){
        return code;
        
    }
    public String getCoursename(){
        return courseName;
    }
    public int getSks(){
        return sks;
    }
    public int getSmester(){
        return smester;
    }
    public int getCourseId(){
        return courseID;
    }
    public void setCourseID(int courseID){
        this.courseID = courseID;
    }
}
