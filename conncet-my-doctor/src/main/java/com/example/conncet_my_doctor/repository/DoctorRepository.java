package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByHospitalName(String hospitalName);
    List<Doctor> findByDepartment(String department);
    List<Doctor> findBySpecialization(String specialization);
    List<Doctor> findByDoctorNameContainingIgnoreCase(String doctorName);

    @Query("SELECT d FROM Doctor d WHERE d.experience >= :minExp")
    List<Doctor> findByExperienceGreaterThanEqual(int minExp);

    @Query("SELECT d FROM Doctor d WHERE d.consultationFee BETWEEN :min AND :max")
    List<Doctor> findByConsultationFeeRange(double min, double max);

    Doctor findByEmail(String email);
    Doctor findByContactNo(String contactNo);
}
