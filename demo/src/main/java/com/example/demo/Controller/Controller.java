
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.Schema;
import com.example.demo.Service.Service;

@RestController
@RequestMapping("/api/students")
public class Controller {

    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    // Add student
    @PostMapping
    public Schema addStudent(@RequestBody Schema student) {
        return service.addStudent(student);
    }

    // Get all students
    @GetMapping
    public List<Schema> getAllStudents() {
        return service.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Schema getStudentById(@PathVariable int id) {
        return service.getStudById(id);
    }

    // Update student
    @PutMapping("/{id}")
    public Schema updateStudent(
            @PathVariable int id,
            @RequestBody Schema student) {

        return service.updateStud(id, student);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.delStudById(id);
        return "Student deleted successfully";
    }

    // Search by department
    @GetMapping("/department/{department}")
    public List<Schema> getStudentByDepartment(
            @PathVariable String department) {

        return service.getStudByDepartment(department);
    }

    // Search by fee status
    @GetMapping("/fee/{fee}")
    public List<Schema> getStudentByFee(
            @PathVariable String fee_status) {

        return service.getStudByFee(fee_status);
    }
}
