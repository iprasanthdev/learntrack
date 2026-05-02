package com.airtribe.learntrack.constants;

public enum MenuOptions {
    MAIN_MENU("\n1. Student Management\n2. Course Management\n3. Enrollment Management\n4. Exit"),
    STUDENT_MENU("\n1. Add Student\n2. View All Students\n3. Search Student\n4. Deactivate Student\n5. Back"),
    COURSE_MENU("\n1. Add Course\n2. View All Courses\n3. Toggle Course Status\n4. Back"),
    ENROLLMENT_MENU("\n1. Enroll Student\n2. View Student Enrollments\n3. Update Enrollment Status\n4. Back");

    private final String text;

    MenuOptions(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
