package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final StudentRepository studentRepository = new StudentRepository();
    private static final CourseRepository courseRepository = new CourseRepository();
    private static final EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

    private static final StudentService studentService = new StudentService(studentRepository);
    private static final CourseService courseService = new CourseService(courseRepository);
    private static final EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository);
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("  Welcome to " + AppConstants.APP_NAME);
        System.out.println("  Version: " + AppConstants.VERSION);
        System.out.println("=====================================");

        boolean exit = false;

        while (!exit) {
            System.out.println(MenuOptions.MAIN_MENU);
            try {
                System.out.print("Select an option: ");
                int choice = InputValidator.readInt(scanner);

                switch (choice) {
                    case 1:
                        studentManagementMenu();
                        break;
                    case 2:
                        courseManagementMenu();
                        break;
                    case 3:
                        enrollmentManagementMenu();
                        break;
                    case 4:
                        System.out.println("Exiting " + AppConstants.APP_NAME + ". Goodbye!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void studentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println(MenuOptions.STUDENT_MENU);
            try {
                System.out.print("Select: ");
                int choice = InputValidator.readInt(scanner);

                switch (choice) {
                    case 1:
                        System.out.print("First Name: ");
                        String fName = InputValidator.readString(scanner, false);
                        System.out.print("Last Name: ");
                        String lName = InputValidator.readString(scanner, false);
                        System.out.print("Batch: ");
                        String batch = InputValidator.readString(scanner, false);
                        System.out.print("Email (optional): ");
                        String email = scanner.nextLine().trim();

                        if (email.isEmpty()) {
                            studentService.addStudent(fName, lName, batch);
                        } else {
                            studentService.addStudent(fName, lName, email, batch);
                        }
                        break;
                    case 2:
                        List<Student> students = studentService.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students registered.");
                        } else {
                            students.forEach(System.out::println);
                        }
                        break;
                    case 3:
                        System.out.print("Enter Student ID: ");
                        int sid = InputValidator.readInt(scanner);
                        Student s = studentService.findStudentById(sid);
                        System.out.println("Found: " + s);
                        break;
                    case 4:
                        System.out.print("Enter Student ID to deactivate: ");
                        int deactId = InputValidator.readInt(scanner);
                        studentService.deactivateStudent(deactId);
                        break;
                    case 5:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid Option.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void courseManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println(MenuOptions.COURSE_MENU);
            try {
                System.out.print("Select: ");
                int choice = InputValidator.readInt(scanner);
                switch (choice) {
                    case 1:
                        System.out.print("Course Name: ");
                        String cName = InputValidator.readString(scanner, false);
                        System.out.print("Description: ");
                        String desc = InputValidator.readString(scanner, false);
                        System.out.print("Duration (weeks): ");
                        int duration = InputValidator.readInt(scanner);
                        courseService.addCourse(cName, desc, duration);
                        break;
                    case 2:
                        List<Course> courses = courseService.getAllCourses();
                        if (courses.isEmpty()) {
                            System.out.println("No courses available.");
                        } else {
                            courses.forEach(System.out::println);
                        }
                        break;
                    case 3:
                        System.out.print("Enter Course ID: ");
                        int cid = InputValidator.readInt(scanner);
                        Course c = courseService.findCourseById(cid);
                        courseService.setCourseActiveStatus(cid, !c.isActive());
                        break;
                    case 4:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid Option.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollmentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println(MenuOptions.ENROLLMENT_MENU);
            try {
                System.out.print("Select: ");
                int choice = InputValidator.readInt(scanner);

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int sid = InputValidator.readInt(scanner);
                        System.out.print("Enter Course ID: ");
                        int cid = InputValidator.readInt(scanner);
                        studentService.findStudentById(sid);
                        courseService.findCourseById(cid);
                        enrollmentService.enrollStudent(sid, cid);
                        break;
                    case 2:
                        System.out.print("Enter Student ID: ");
                        int enrollSid = InputValidator.readInt(scanner);
                        List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(enrollSid);
                        if (enrollments.isEmpty()) {
                            System.out.println("No enrollments for this student.");
                        } else {
                            enrollments.forEach(System.out::println);
                        }
                        break;
                    case 3:
                        System.out.print("Enter Enrollment ID: ");
                        int eid = InputValidator.readInt(scanner);
                        System.out.println("Select Status (1: ACTIVE, 2: COMPLETED, 3: CANCELLED): ");
                        int stat = InputValidator.readInt(scanner);
                        EnrollmentStatus newStatus = switch (stat) {
                            case 1 -> EnrollmentStatus.ACTIVE;
                            case 2 -> EnrollmentStatus.COMPLETED;
                            default -> EnrollmentStatus.CANCELLED;
                        };
                        enrollmentService.updateEnrollmentStatus(eid, newStatus);
                        break;
                    case 4:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid Option.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
