package com.techstac.admission.controller;

import com.techstac.admission.model.Student;
import com.techstac.admission.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

 private final StudentService service;

 public AdminController(StudentService service) {
  this.service = service;
 }

 // 🔐 CHECK ADMIN LOGIN
 private boolean isAdminLoggedIn(HttpSession session) {
  return session.getAttribute("admin") != null;
 }


 // 🔐 ADMIN LOGIN
 @GetMapping("/login")
 public String loginPage() {
  return "admin/login";
 }

 @PostMapping("/login")
 public String login(@RequestParam String username,
                     @RequestParam String password,
                     HttpSession session,
                     Model model) {

  if ("admin".equals(username) && "admin123".equals(password)) {
   session.setAttribute("admin", "ADMIN");
   return "redirect:/admin/dashboard";
  }

  model.addAttribute("error", "Invalid admin credentials");
  return "admin/login";
 }

 // 🔁 COMMON METHOD TO LOAD COUNTS
 private void loadDashboardCounts(Model model) {
  model.addAttribute("totalCount", service.totalStudents());
  model.addAttribute("pendingCount", service.pendingStudents());
  model.addAttribute("approvedCount", service.approvedStudents());
  model.addAttribute("paidCount", service.paidFeesStudents());
  model.addAttribute("unpaidCount", service.unpaidFeesStudents());
 }

 // 📊 ALL STUDENTS
 @GetMapping("/dashboard")
 public String dashboard(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.all());
  loadDashboardCounts(model);
  return "admin/dashboard";
 }



 // ⏳ PENDING STUDENTS
 @GetMapping("/pending")
 public String pending(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.getPending());
  loadDashboardCounts(model);
  return "admin/dashboard";
 }


 // 💰 FEES PAID
 @GetMapping("/paid")
 public String paid(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.getFeesPaidStudents());
  loadDashboardCounts(model);
  return "admin/dashboard";
 }


 // ❌ FEES NOT PAID
 @GetMapping("/unpaid")
 public String unpaid(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.getFeesUnpaidStudents());
  loadDashboardCounts(model);
  return "admin/dashboard";
 }


 // ✅ APPROVE
 @GetMapping("/approve/{id}")
 public String approve(@PathVariable Long id) {
  service.approve(id);
  return "redirect:/admin/dashboard";
 }

 // ❌ REJECT
 @GetMapping("/reject/{id}")
 public String reject(@PathVariable Long id) {
  service.reject(id);
  return "redirect:/admin/dashboard";
 }

 // 👁️ VIEW APPLICATION
 @GetMapping("/view/{id}")
 public String viewApplication(@PathVariable Long id,
                               HttpSession session,
                               Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("student", service.getStudentById(id));
  return "admin/view-application";
 }



 // 🚪 LOGOUT
 @GetMapping("/logout")
 public String logout(HttpSession session) {
  session.invalidate();
  return "redirect:/admin/login";
 }

 // 📋 ROLL CALL LIST
 @GetMapping("/rollcall")
 public String rollCall(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.getRollCallList());

  // ✅ USE COMMON METHOD
  loadDashboardCounts(model);

  return "admin/rollcall";
 }



 // 🆔 ID CARD STUDENT LIST
 @GetMapping("/idcards")
 public String idCardList(HttpSession session, Model model) {

  if (!isAdminLoggedIn(session)) {
   return "redirect:/admin/login";
  }

  model.addAttribute("students", service.getApprovedStudents());

  // ✅ USE COMMON METHOD
  loadDashboardCounts(model);

  return "admin/id-card";
 }




}
