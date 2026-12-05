package com.airtribe.learntrack.entity;

/**
 * The only three states an enrollment can be in.
 * An enum is safer than a plain String: a typo like "COMPLTED" won't compile,
 * while a wrong String would silently slip through.
 */
public enum EnrollmentStatus {
    ACTIVE,
    COMPLETED,
    CANCELLED
}
