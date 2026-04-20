package edu.bi.springdemo.entity;

public enum UserRole {
    USER,
    STAFF;

    public String asAuthority() {
        return "ROLE_" + name();
    }
}
