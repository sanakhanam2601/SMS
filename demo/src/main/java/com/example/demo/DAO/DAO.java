
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.Schema;
import com.example.demo.Repository.Repository;

@Component
public class DAO {

    private final Repository repository;

    public DAO(Repository repository) {
        this.repository = repository;
    }

    // Add student
    public Schema saveStudent(Schema student) {
        return repository.save(student);
    }

    // Get all students
    public List<Schema> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Schema getStudent(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update student
    public Schema updateStudent(int id, Schema student) {

        Schema oldData = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        oldData.setStudent_name(student.getStudent_name());
        oldData.setEmail(student.getEmail());
        oldData.setPhone_number(student.getPhone_number());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmission_date(student.getAdmission_date());
        oldData.setFee_status(student.getFee_status());

        return repository.save(oldData);
    }

    // Delete student
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    // Search by department
    public List<Schema> getStudentByDepartment(String department) {
        return repository.getByDepartment(department);
    }

    // Search by fee status
    public List<Schema> getStudentByFeeStatus(String fee_status) {
        return repository.getByFeeStatus(fee_status);
    }
}
