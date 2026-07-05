package com.ayurveda.backend.service;

import com.ayurveda.backend.entity.FormData;
import com.ayurveda.backend.repository.FormDataRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
public class FormDataService {

    @Autowired
    private FormDataRepository formDataRepository;

    public List<FormData> filterData(
            String villageName, String patientName, String gender, String age,
            String wardArea, String occupation, String educationLevel,
            String studentName, String studentRollNumber, String date,
            String distanceFromHospital, String vargClass,
            // ── new filters ──
            String medicinePanchakarma, String panchakarma, String gynecology,
            String pediatrics, String ophthalmologyEnt,
            String neurologicalPhysiotherapy, String surgery
    ) {
        return formDataRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (villageName != null && !villageName.isBlank())
                predicates.add(cb.like(cb.lower(root.get("villageName")), "%" + villageName.toLowerCase() + "%"));

            if (patientName != null && !patientName.isBlank())
                predicates.add(cb.like(cb.lower(root.get("patientName")), "%" + patientName.toLowerCase() + "%"));

            if (gender != null && !gender.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("gender")), gender.toLowerCase()));

            if (age != null && !age.isBlank())
                predicates.add(cb.equal(root.get("age"), age));

            if (wardArea != null && !wardArea.isBlank())
                predicates.add(cb.like(cb.lower(root.get("wardArea")), "%" + wardArea.toLowerCase() + "%"));

            if (occupation != null && !occupation.isBlank())
                predicates.add(cb.like(cb.lower(root.get("occupation")), "%" + occupation.toLowerCase() + "%"));

            if (educationLevel != null && !educationLevel.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("educationLevel")), educationLevel.toLowerCase()));

            if (studentName != null && !studentName.isBlank())
                predicates.add(cb.like(cb.lower(root.get("studentName")), "%" + studentName.toLowerCase() + "%"));

            if (studentRollNumber != null && !studentRollNumber.isBlank())
                predicates.add(cb.equal(root.get("studentRollNumber"), studentRollNumber));

            if (date != null && !date.isBlank())
                predicates.add(cb.equal(root.get("date"), date));

            if (distanceFromHospital != null && !distanceFromHospital.isBlank())
                predicates.add(cb.equal(root.get("distanceFromHospital"), distanceFromHospital));

            if (vargClass != null && !vargClass.isBlank())
                predicates.add(cb.equal(root.get("vargClass"), vargClass));

            // ── new predicates ──
            if (medicinePanchakarma != null && !medicinePanchakarma.isBlank())
                predicates.add(cb.like(cb.lower(root.get("medicinePanchakarma")), "%" + medicinePanchakarma.toLowerCase() + "%"));

            if (panchakarma != null && !panchakarma.isBlank())
                predicates.add(cb.like(cb.lower(root.get("panchakarma")), "%" + panchakarma.toLowerCase() + "%"));

            if (gynecology != null && !gynecology.isBlank())
                predicates.add(cb.like(cb.lower(root.get("gynecology")), "%" + gynecology.toLowerCase() + "%"));

            if (pediatrics != null && !pediatrics.isBlank())
                predicates.add(cb.like(cb.lower(root.get("pediatrics")), "%" + pediatrics.toLowerCase() + "%"));

            if (ophthalmologyEnt != null && !ophthalmologyEnt.isBlank())
                predicates.add(cb.like(cb.lower(root.get("ophthalmologyEnt")), "%" + ophthalmologyEnt.toLowerCase() + "%"));

            if (neurologicalPhysiotherapy != null && !neurologicalPhysiotherapy.isBlank())
                predicates.add(cb.like(cb.lower(root.get("neurologicalPhysiotherapy")), "%" + neurologicalPhysiotherapy.toLowerCase() + "%"));

            if (surgery != null && !surgery.isBlank())
                predicates.add(cb.like(cb.lower(root.get("surgery")), "%" + surgery.toLowerCase() + "%"));

            return cb.and(predicates.toArray(new Predicate[0]));
        });
    }
}