    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author agusseputra
 */
public class KRS {

    private int id;
    private int studentID;
    private int courseID;
    private int lecturerID;

    private int semester;

    private double sikap;
    private double uts;
    private double uas;

    private String grade;

    // Data hasil JOIN (untuk ditampilkan di JTable)
    private String studentName;
    private String nim;
    private String studyProgram;
    private String courseName;
    private String lecturerName;

    public KRS() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public int getLecturerID() {
        return lecturerID;
    }

    public void setLecturerID(int lecturerID) {
        this.lecturerID = lecturerID;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getSikap() {
        return sikap;
    }

    public void setSikap(double sikap) {
        this.sikap = sikap;
    }

    public double getUts() {
        return uts;
    }

    public void setUts(double uts) {
        this.uts = uts;
    }

    public double getUas() {
        return uas;
    }

    public void setUas(double uas) {
        this.uas = uas;
    }

    public String getGrade() {
        return grade;
    }

    public  void setGrade(String grade) {
        this.grade = grade;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }


    public double getFinalScore() {
        return (sikap * 0.2) + (uts * 0.3) + (uas * 0.5);
    }

    public void calculateGrade() {

        double score = getFinalScore();

        if (score >= 85)
            setGrade("A");
        else if (score >= 75)
            setGrade("B");
        else if (score >= 60)
            setGrade("C");
        else
            setGrade("D");
    }

}
