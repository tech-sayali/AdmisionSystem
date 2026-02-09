package com.techstac.admission.service;

import com.techstac.admission.model.Student;
import com.techstac.admission.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

 private final StudentRepository repo;

 public StudentService(StudentRepository repo) {
  this.repo = repo;
 }

 // Save student (Registration)
 public Student saveStudent(Student student) {
  student.setStatus("PENDING"); // IMPORTANT
  return repo.save(student);
 }

 // Get all students
 public List<Student> all() {
  return repo.findAll();
 }

 // Get only pending students
 public List<Student> getPending() {
  return repo.findByStatus("PENDING");
 }

 // Approve
 public void approve(Long id) {
  Student student = repo.findById(id).orElseThrow();
  student.setStatus("APPROVED");
  repo.save(student);
 }

 // Reject
 public void reject(Long id) {
  Student student = repo.findById(id).orElseThrow();
  student.setStatus("REJECTED");
  repo.save(student);
 }

 public Student getLatestStudent() {
  return repo.findAll()
          .stream()
          .reduce((first, second) -> second)
          .orElse(null);
 }

 // LOGIN
 public Student login(String email, String password) {
  return repo.findByEmail(email)
          .filter(s -> s.getPassword().equals(password))
          .orElse(null);
 }

 // Upload document
  public void saveDocument(Long id, String path) {
  Student student = repo.findById(id).orElseThrow();
  student.setDocumentPath(path);
  repo.save(student);
 }


 // Update payment status
 public void updatePaymentStatus(Long studentId, String status) {
  Student student = repo.findById(studentId).orElseThrow();
  student.setPaymentStatus(status);
  if ("PAID".equals(status)) student.setFeesPaid(true);
  repo.save(student);
 }

 public Student getStudentById(Long id) {
  return repo.findById(id).orElse(null);
 }

 public List<Student> getByStatus(String status) {
  return repo.findByStatus(status);
 }

 public List<Student> getPaidStudents() {
  return repo.findByPaymentStatus("PAID");
 }

 // FEES PAID
 public List<Student> getFeesPaidStudents() {
  return repo.findByPaymentStatus("PAID");
 }

 // FEES NOT PAID
 public List<Student> getFeesUnpaidStudents() {
  return repo.findByPaymentStatus("NOT_PAID");
 }

 public long totalStudents() {
  return repo.count();
 }

 public long pendingStudents() {
  return repo.countByStatus("PENDING");
 }

 public long approvedStudents() {
  return repo.countByStatus("APPROVED");
 }

 public long paidFeesStudents() {
  return repo.countByFeesPaid(true);
 }

 public long unpaidFeesStudents() {
  return repo.countByFeesPaid(false);
 }

 public List<Student> getRollCallList() {
  return repo.findByStatusOrderByIdAsc("APPROVED");
 }

 public List<Student> getApprovedStudents() {
  return repo.findByStatusOrderByIdAsc("APPROVED");
 }


}
