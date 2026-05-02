package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;
import java.util.logging.Logger;

public class EnrollmentService {
    private static final Logger LOGGER = Logger.getLogger(EnrollmentService.class.getName());
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public void enrollStudent(int studentId, int courseId) {
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, java.time.LocalDate.now(), EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(enrollment);
        LOGGER.info("Student " + studentId + " successfully enrolled in Course " + courseId + "!");
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment with ID " + id + " not found."));
    }

    public void updateEnrollmentStatus(int id, EnrollmentStatus status) throws EntityNotFoundException {
        Enrollment e = findEnrollmentById(id);
        e.setStatus(status);
        enrollmentRepository.save(e);
        LOGGER.info("Enrollment " + id + " status updated to " + status);
    }
}
