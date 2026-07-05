package com.ayurveda.backend.service;

import com.ayurveda.backend.repository.FormDataRepository;
import com.ayurveda.backend.entity.FormData;
import com.opencsv.CSVReader;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.charset.StandardCharsets;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Service
public class CSVService {

    @Autowired
    private FormDataRepository formDataRepository;

    @Transactional
    public String uploadCsv(MultipartFile file) throws Exception {
        List<FormData> data = new ArrayList<>();
        Set<String> seenEmails = new HashSet<>();

        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream(), StandardCharsets.ISO_8859_1))) {
            String[] line;
            boolean isFirstLine = true;
            while ((line = reader.readNext()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    System.out.println("Total columns in header: " + line.length);
                    for (int i = 0; i < line.length; i++) {
                        System.out.println("Column " + i + ": " + line[i]);
                    }
                    continue;
                }

                // Guard against short/malformed rows
                if (line.length < 29) {
                    System.out.println("Skipping malformed row with only " + line.length + " columns.");
                    continue;
                }

                // ── Column index mapping (0-based) ──────────────────────────────
                String timestamp                 = safeGet(line, 0);  // Timestamp
                String villageName               = safeGet(line, 1);  // Village Name
                String patientName               = safeGet(line, 2);  // Patient Name
                String age                       = safeGet(line, 3);  // Age
                String vargClass                 = safeGet(line, 4);  // वर्ग (class 10,12)
                String mobileNumber              = safeGet(line, 5);  // Mobile number of Patient
                String familyMembersCount        = safeGet(line, 6);  // How many members are there in the family?
                String gender                    = safeGet(line, 7);  // Gender Of Patient
                String medicinePanchakarma       = safeGet(line, 8);  // Medicine/ Panchakarma
                String surgery                   = safeGet(line, 9);  // Surgery  ← WAS MISSING
                String panchakarma               = safeGet(line, 10); // पंचकर्म Panchakarma
                String gynecology                = safeGet(line, 11); // Gynecology
                String pediatrics                = safeGet(line, 12); // Pediatrics
                String ophthalmologyEnt          = safeGet(line, 13); // Ophthalmology & ENT
                String neurologicalPhysiotherapy = safeGet(line, 14); // Neurological Physiotherapy
                String otherHealthIssues         = safeGet(line, 15); // Any other health issues
                String studentName               = safeGet(line, 16); // Student Name(form filled by)
                String adhaarCard                = safeGet(line, 17); // Do the patients have their Adhaar Card?
                String emailAddress              = safeGet(line, 18); // Email Address  ← WAS AT 17, NOW 18
                String score                     = safeGet(line, 19); // Score
                String educationLevel            = safeGet(line, 20); // Education Level
                String wardArea                  = safeGet(line, 21); // Ward/Area
                String occupation                = safeGet(line, 22); // Occupation
                String distanceFromHospital      = safeGet(line, 23); // Distance from Hospital
                String heardAboutDmamchrc        = safeGet(line, 24); // Have you heard about DMAMCHRC
                String howHeardAboutDmamchrc     = safeGet(line, 25); // How did you hear about DMAMCHRC
                String studentRollNumber         = safeGet(line, 26); // Roll number of student
                String date                      = safeGet(line, 27); // Date
                String studentPhoneNumber        = safeGet(line, 28); // Student Phone Number
                String studentEmailAddress       = safeGet(line, 29); // Student Email Address


                // ── Duplicate check on Email Address ────────────────────────────
                if (formDataRepository.existsByTimestampAndPatientNameAndMobileNumber(
                        timestamp, patientName, mobileNumber)) {
                    System.out.println("Duplicate skipped: " + patientName + " | " + timestamp);
                    continue;
                }
                // ── Build entity ─────────────────────────────────────────────────
                FormData formData = new FormData();
                formData.setTimestamp(timestamp);
                formData.setVillageName(villageName);
                formData.setPatientName(patientName);
                formData.setAge(age);
                formData.setVargClass(vargClass);
                formData.setMobileNumber(mobileNumber);
                formData.setFamilyMembersCount(familyMembersCount);
                formData.setGender(gender);
                formData.setMedicinePanchakarma(medicinePanchakarma);
                formData.setPanchakarma(panchakarma);
                formData.setGynecology(gynecology);
                formData.setPediatrics(pediatrics);
                formData.setOphthalmologyEnt(ophthalmologyEnt);
                formData.setNeurologicalPhysiotherapy(neurologicalPhysiotherapy);
                formData.setOtherHealthIssues(otherHealthIssues);
                formData.setStudentName(studentName);
                formData.setAdhaarCard(adhaarCard);
                formData.setEmailAddress(emailAddress);
                formData.setScore(score);
                formData.setEducationLevel(educationLevel);
                formData.setWardArea(wardArea);
                formData.setOccupation(occupation);
                formData.setDistanceFromHospital(distanceFromHospital);
                formData.setHeardAboutDmamchrc(heardAboutDmamchrc);
                formData.setHowHeardAboutDmamchrc(howHeardAboutDmamchrc);
                formData.setStudentRollNumber(studentRollNumber);
                formData.setDate(date);
                formData.setStudentPhoneNumber(studentPhoneNumber);
                formData.setStudentEmailAddress(studentEmailAddress);
                formData.setSurgery(surgery);

                data.add(formData);
            }
        }

        if (data.isEmpty()) {
            return "No new records to save!";
        }

        formDataRepository.saveAll(data);
        return "Saved " + data.size() + " new records successfully!";
    }

    // Safely get a column value, returns null if index is out of bounds
    private String safeGet(String[] line, int index) {
        if (index >= line.length) return null;
        String val = line[index].trim();
        return val.isEmpty() ? null : val;
    }
}