package com.yc.eduservice.service;

public interface Eduservice {

    int addCourse(String courseName, String courseCode, Integer teacherId,
                  Integer sectionCount, String courseTime, Integer maxStudentCount,
                   String courseProfile, String textbook, Integer creditsCount, Integer allScore, Integer passScore);

    void editCourse(int id, String courseName,String courseCode,int teacherId,
                    int sectionCount,String courseTime,int maxStudentCount,
                    String courseProfile,String textbook,int creditsCount,int allScore,int passScore);

    void deleteCourse(int id);

    void viewCourse(int id);

    void viewSelectedStudents(int id);

    void checkScore(int courseId, int studentId,int userScore);

    void applyReExam(int courseId);

    void myScore(int studentId);
}
