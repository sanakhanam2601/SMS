
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.Schema;

public interface Repository extends JpaRepository<Schema, Integer> {

    List<Schema> getByDepartment(String department);

    @Query("SELECT s FROM Schema s WHERE s.fee_status = :feeStatus")
    List<Schema> getByFeeStatus(@Param("feeStatus") String feeStatus);
}
