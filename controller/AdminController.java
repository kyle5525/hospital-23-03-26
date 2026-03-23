package com.hospital.controller;

import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    private boolean isAuthenticatedAndAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        model.addAttribute("doctorCount", doctorRepository.count());
        model.addAttribute("patientCount", patientRepository.count());
        return "admin/dashboard";
    }

    // Doctors Management
    @GetMapping("/doctors")
    public String doctors(HttpSession session, Model model) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        model.addAttribute("doctors", doctorRepository.findAll());
        return "admin/doctors";
    }

    @PostMapping("/doctors/add")
    public String addDoctor(@ModelAttribute Doctor doctor, HttpSession session) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        doctorRepository.save(doctor);
        return "redirect:/admin/doctors";
    }

    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id, HttpSession session) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        doctorRepository.deleteById(id);
        return "redirect:/admin/doctors";
    }

    // Patients Management
    @GetMapping("/patients")
    public String patients(HttpSession session, Model model) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        model.addAttribute("patients", patientRepository.findAll());
        return "admin/patients";
    }

    @PostMapping("/patients/add")
    public String addPatient(@ModelAttribute Patient patient, HttpSession session) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        patientRepository.save(patient);
        return "redirect:/admin/patients";
    }

    @GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id, HttpSession session) {
        if (!isAuthenticatedAndAdmin(session)) return "redirect:/login";
        patientRepository.deleteById(id);
        return "redirect:/admin/patients";
    }
}
