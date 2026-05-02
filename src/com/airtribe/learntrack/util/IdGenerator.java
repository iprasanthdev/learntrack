package com.airtribe.learntrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
    private static final AtomicInteger studentIdCounter = new AtomicInteger(1);
    private static final AtomicInteger courseIdCounter = new AtomicInteger(1);
    private static final AtomicInteger enrollmentIdCounter = new AtomicInteger(1);

    public static int getNextStudentId() {
        return studentIdCounter.getAndIncrement();
    }

    public static int getNextCourseId() {
        return courseIdCounter.getAndIncrement();
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter.getAndIncrement();
    }
}
