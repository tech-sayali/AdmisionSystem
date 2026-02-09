package com.techstac.admission.controller;

import com.techstac.admission.model.Student;
import com.techstac.admission.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;



@Controller
@RequestMapping("/student")
public class StudentController {

 private final StudentService service;

 public StudentController(StudentService service) {
  this.service = service;
 }

 // Open Registration Page
 @GetMapping("/register")
 public String registerPage(Model model) {
  model.addAttribute("student", new Student());
  return "student/register";
 }

 // Save Student
 @PostMapping("/save")
 public String saveStudent(@ModelAttribute Student student) {
  service.saveStudent(student);
  return "redirect:/student/dashboard";
 }

 @GetMapping("/dashboard")
 public String dashboard(HttpSession session, Model model) {

  Student sessionStudent =
          (Student) session.getAttribute("loggedInStudent");

  if (sessionStudent == null) {
   return "redirect:/student/login";
  }

  // 🔥 FETCH FRESH DATA FROM DATABASE
  Student student =
          service.getStudentById(sessionStudent.getId());

  // 🔄 UPDATE SESSION WITH LATEST DATA
  session.setAttribute("loggedInStudent", student);

  model.addAttribute("student", student);
  return "student/dashboard";
 }



 // LOGIN
 @GetMapping("/login")
 public String loginPage() {
  return "student/login";
 }

 @PostMapping("/login")
 public String login(@RequestParam String email,
                     @RequestParam String password,
                     HttpSession session,
                     Model model) {

  Student student = service.login(email, password);

  if (student != null) {
   session.setAttribute("loggedInStudent", student); // 🔥 LOGIN STORED
   return "redirect:/student/dashboard";
  }

  model.addAttribute("error", "Invalid credentials");
  return "student/login";
 }


 // Document Upload
 @GetMapping("/upload")
 public String uploadPage(HttpSession session) {

  Student student = (Student) session.getAttribute("loggedInStudent");

  if (student == null) {
   return "redirect:/student/login";
  }

  return "student/upload";
 }

 @PostMapping("/upload")
 public String uploadDocument(@RequestParam("file") MultipartFile file,
                              HttpSession session) throws Exception {

  Student student = (Student) session.getAttribute("loggedInStudent");
  if (student == null) return "redirect:/student/login";

  if (file.isEmpty()) return "redirect:/student/upload";

  // ✅ SAFE ABSOLUTE PATH
  Path uploadPath = Paths.get("C:/uploads");
  Files.createDirectories(uploadPath);

  String fileName = student.getId() + "_" + file.getOriginalFilename();
  Path filePath = uploadPath.resolve(fileName);

  Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

  service.saveDocument(student.getId(), filePath.toString());

  // refresh session
  Student updatedStudent = service.getStudentById(student.getId());
  session.setAttribute("loggedInStudent", updatedStudent);

  return "redirect:/student/dashboard";
 }


 // Payment
 @GetMapping("/payment")
 public String paymentPage(HttpSession session, Model model) {

  Student student = (Student) session.getAttribute("loggedInStudent");

  if (student == null) {
   return "redirect:/student/login";
  }

  model.addAttribute("student", student);
  return "student/payment";
 }


 @PostMapping("/payment")
 public String payFees(HttpSession session) {

  Student student = (Student) session.getAttribute("loggedInStudent");
  if (student == null) return "redirect:/student/login";

  service.updatePaymentStatus(student.getId(), "PAID");

  return "redirect:/student/dashboard";
 }



 @GetMapping("/logout")
 public String logout(HttpSession session) {
  session.invalidate(); // 🔥 clears login
  return "redirect:/student/login";
 }


}
