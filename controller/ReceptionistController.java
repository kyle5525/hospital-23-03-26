package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.User;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/receptionist")
public class ReceptionistController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    private boolean isAuthenticatedAndReceptionist(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "RECEPTIONIST".equals(user.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAuthenticatedAndReceptionist(session)) return "redirect:/login";
        model.addAttribute("appointmentCount", appointmentRepository.count());
        return "receptionist/dashboard";
    }

    @GetMapping("/appointments")
    public String appointments(HttpSession session, Model model) {
        if (!isAuthenticatedAndReceptionist(session)) return "redirect:/login";
        model.addAttribute("appointments", appointmentRepository.findAll());
        model.addAttribute("doctors", doctorRepository.findAll());
        model.addAttribute("patients", patientRepository.findAll());
        return "receptionist/appointments";
    }

    @PostMapping("/appointments/add")
    public String addAppointment(@ModelAttribute Appointment appointment, HttpSession session) {
        if (!isAuthenticatedAndReceptionist(session)) return "redirect:/login";
        appointmentRepository.save(appointment);
        return "redirect:/receptionist/appointments";
    }

    @GetMapping("/appointments/delete/{id}")
    public String deleteAppointment(@PathVariable Long id, HttpSession session) {
        if (!isAuthenticatedAndReceptionist(session)) return "redirect:/login";
        appointmentRepository.deleteById(id);
        return "redirect:/receptionist/appointments";
    }
}
