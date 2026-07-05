package com.ayurveda.backend.repository;
import com.ayurveda.backend.entity.FormData;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface FormDataRepository extends JpaRepository<FormData, String>,
        JpaSpecificationExecutor<FormData> {
    boolean existsByTimestampAndPatientNameAndMobileNumber(
            String timestamp, String patientName, String mobileNumber
    );
}