package com.mycompany.schoolmanagementproject.datastructures;

import com.mycompany.schoolmanagementproject.model.AttendanceRecord;
import com.mycompany.schoolmanagementproject.model.Course;
import com.mycompany.schoolmanagementproject.model.Grades;
import com.mycompany.schoolmanagementproject.model.Student;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import java.util.ArrayList;

public class LinearSearch {

    public static Student findStudentById(ArrayList<Student> list, String studentId) {
        for (Student s : list) {
            if (s.getID().equalsIgnoreCase(studentId)) {
                return s;
            }
        }
        return null;
    }

    public static Grades findGradeByCourse(ArrayList<Grades> list, String courseName) {
        for (Grades g : list) {
            if (g.getCourseId().equalsIgnoreCase(courseName)) {
                return g;
            }
        }
        return null;
    }

    public static StudentReport findReportById(ArrayList<StudentReport> list, String studentId) {
        for (StudentReport r : list) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                return r;
            }
        }
        return null;
    }

    public static AttendanceRecord findAttendanceById(ArrayList<AttendanceRecord> list, String studentId) {
        for (AttendanceRecord r : list) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                return r;
            }
        }
        return null;
    }

    public static ArrayList<Student> searchStudentsPartial(ArrayList<Student> list, String query) {
        ArrayList<Student> matches = new ArrayList<>();
        String qLower = query.toLowerCase();
        for (Student s : list) {
            if (s.getID().toLowerCase().contains(qLower)
                    || s.getName().toLowerCase().contains(qLower)) {
                matches.add(s);
            }
        }
        return matches;
    }

    public static ArrayList<Course> searchCoursesPartial(ArrayList<Course> list, String query) {
        ArrayList<Course> matches = new ArrayList<>();
        String qLower = query.toLowerCase();
        for (Course c : list) {
            if (c.getcID().toLowerCase().contains(qLower)
                    || c.getcName().toLowerCase().contains(qLower)) {
                matches.add(c);
            }
        }
        return matches;
    }

    public static ArrayList<StudentReport> searchReportsPartial(ArrayList<StudentReport> list, String query) {
        ArrayList<StudentReport> matches = new ArrayList<>();
        String qLower = query.toLowerCase();
        for (StudentReport r : list) {
            if (r.getStudentId().toLowerCase().contains(qLower)
                    || r.getName().toLowerCase().contains(qLower)) {
                matches.add(r);
            }
        }
        return matches;
    }

    public static ArrayList<AttendanceRecord> searchAttendancePartial(ArrayList<AttendanceRecord> list, String query) {
        ArrayList<AttendanceRecord> matches = new ArrayList<>();
        String qLower = query.toLowerCase();
        for (AttendanceRecord r : list) {
            if (r.getStudentId().toLowerCase().contains(qLower)
                    || r.getStudentName().toLowerCase().contains(qLower)) {
                matches.add(r);
            }
        }
        return matches;
    }
}