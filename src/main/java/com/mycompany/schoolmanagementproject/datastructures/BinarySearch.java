package com.mycompany.schoolmanagementproject.datastructures;

import com.mycompany.schoolmanagementproject.datastructures.BubbleSort;
import com.mycompany.schoolmanagementproject.model.AttendanceRecord;
import com.mycompany.schoolmanagementproject.model.Course;
import com.mycompany.schoolmanagementproject.model.Student;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import java.util.ArrayList;

public class BinarySearch {

    public static int searchStudentByName(ArrayList<Student> list, String target) {
        BubbleSort.sortStudentsByName(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchStudentById(ArrayList<Student> list, String target) {
        BubbleSort.sortStudentsById(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getID().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchCourseByName(ArrayList<Course> list, String target) {
        BubbleSort.sortCoursesByName(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getcName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchCourseById(ArrayList<Course> list, String target) {
        BubbleSort.sortCoursesById(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getcID().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchReportByName(ArrayList<StudentReport> list, String target) {
        BubbleSort.sortReportsByName(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchReportById(ArrayList<StudentReport> list, String target) {
        BubbleSort.sortReportsById(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getStudentId().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchAttendanceByName(ArrayList<AttendanceRecord> list, String target) {
        BubbleSort.sortAttendanceByName(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getStudentName().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static int searchAttendanceById(ArrayList<AttendanceRecord> list, String target) {
        BubbleSort.sortAttendanceById(list);
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = list.get(mid).getStudentId().compareToIgnoreCase(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}