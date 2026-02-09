package com.techstac.admission.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "students")
public class Student {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String name;
 private String email;
 private String mobile;
 private String course;
 private String status = "PENDING";

 // NEW FIELDS
 private String password;// for login
 @Column(nullable = false)
 private Boolean feesPaid = false; // track if fees are paid
 @Column(nullable = false)
 private String paymentStatus = "NOT_PAID"; // NOT_PAID / PENDING / PAID
 private String documentPath;      // uploaded document file path
}
