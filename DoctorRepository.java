package com.madhav.hospital.repository;

import com.madhav.hospital.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    java.util.List<Doctor> findByDepartmentIgnoreCase(String department);
}
