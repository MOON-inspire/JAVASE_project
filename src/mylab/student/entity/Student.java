package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {

    // member
    private String studentId;
    private String name;
    private String major;
    private int grade = 1;

    // constructor
    public Student() {
    }

    public Student(String name, String major, int grade)
            throws InvalidGradeException {
        this.name = name;
        this.major = major;
        setGrade(grade);
    }

    // getter and setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGrade() {
        return grade;
    }

    // 학년 범위 지정, 예외 처리
    public void setGrade(int grade) throws InvalidGradeException {
        if (grade < 1 || grade > 4) {
            throw new InvalidGradeException(
                "학년은 1~4 사이의 값이어야 합니다.");
        }

        this.grade = grade;
    }
}