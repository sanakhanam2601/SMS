
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.DAO.DAO;
import com.example.demo.Model.Schema;

@Component
public class Service {

    private final DAO dao;

    public Service(DAO dao) {
        this.dao = dao;
    }

    // Add student
    public Schema addStudent(Schema student) {
        return dao.saveStudent(student);
    }

    // Get all students
    public List<Schema> getAllStudents() {
        return dao.getAllStudents();
    }

    // Get student by ID
    public Schema getStudById(int id) {
        return dao.getStudent(id);
    }

    // Update student
    public Schema updateStud(int id, Schema student) {
        return dao.updateStudent(id, student);
    }

    // Delete student
    public void delStudById(int id) {
        dao.deleteStudent(id);
    }

    // Search by department
    public List<Schema> getStudByDepartment(String department) {
        return dao.getStudentByDepartment(department);
    }

    // Search by fee status
    public List<Schema> getStudByFee(String fee_status) {
        return dao.getStudentByFeeStatus(fee_status);
    }
}
