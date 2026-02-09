
package com.techstac.admission.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
 @GetMapping("/") public String home(){ return "home"; }
 @GetMapping("/about") public String about(){ return "about"; }
 @GetMapping("/courses") public String courses(){ return "courses"; }
 @GetMapping("/contact") public String contact(){ return "contact"; }
 @GetMapping("/eligibility")
 public String eligibility() {
  return "eligibility";
 }

 @GetMapping("/admission-rules")
 public String admissionRules() {
  return "admission-rules";
 }

 @GetMapping("/documents")
 public String documents() {
  return "documents";
 }

}
