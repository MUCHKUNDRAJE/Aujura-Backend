package com.ayurveda.backend.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "formdata")
public class FormData {

    @Id
    @Column(updatable = false, nullable = false)
    private String id = UUID.randomUUID().toString();

    // --- Timestamp & Location ---
    private String timestamp;

    @Column(name = "village_name")
    private String villageName;

    @Column(name = "ward_area")
    private String wardArea;

    @Column(name = "distance_from_hospital")
    private String distanceFromHospital;

    // --- Patient Info ---
    @Column(name = "patient_name")
    private String patientName;

    private String age;

    private String gender;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "family_members_count")
    private String familyMembersCount;

    @Column(name = "adhaar_card")
    private String adhaarCard;

    @Column(name = "email_address")
    private String emailAddress;

    // --- Academic / Class Info ---
    @Column(name = "varg_class")  // वर्ग (class 10, 12)
    private String vargClass;

    @Column(name = "education_level")
    private String educationLevel;

    @Column(name = "occupation")
    private String occupation;

    // --- Medical Details ---
    @Column(name = "medicine_panchakarma_surgery")
    private String medicinePanchakarma;

    @Column(name = "panchakarma")
    private String panchakarma;

    private String gynecology;

    private String pediatrics;

    @Column(name = "ophthalmology_ent")
    private String ophthalmologyEnt;

    @Column(name = "neurological_physiotherapy")
    private String neurologicalPhysiotherapy;

    @Column(name = "other_health_issues")
    private String otherHealthIssues;

    // --- Awareness ---
    @Column(name = "heard_about_dmamchrc")
    private String heardAboutDmamchrc;

    @Column(name = "how_heard_about_dmamchrc")
    private String howHeardAboutDmamchrc;

    // --- Student Info ---
    @Column(name = "student_name")
    private String studentName;

    @Column(name = "student_roll_number")
    private String studentRollNumber;

    @Column(name = "student_phone_number")
    private String studentPhoneNumber;

    @Column(name = "student_email_address")
    private String studentEmailAddress;

    @Column(name = "surgery")
    private String surgery;

    public String getSurgery() { return surgery; }
    public void setSurgery(String surgery) { this.surgery = surgery; }

    private String date;

    private String score;

    // ─── Getters & Setters ───────────────────────────────────────────

    public String getId() { return id; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getVillageName() { return villageName; }
    public void setVillageName(String villageName) { this.villageName = villageName; }

    public String getWardArea() { return wardArea; }
    public void setWardArea(String wardArea) { this.wardArea = wardArea; }

    public String getDistanceFromHospital() { return distanceFromHospital; }
    public void setDistanceFromHospital(String distanceFromHospital) { this.distanceFromHospital = distanceFromHospital; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getFamilyMembersCount() { return familyMembersCount; }
    public void setFamilyMembersCount(String familyMembersCount) { this.familyMembersCount = familyMembersCount; }

    public String getAdhaarCard() { return adhaarCard; }
    public void setAdhaarCard(String adhaarCard) { this.adhaarCard = adhaarCard; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getVargClass() { return vargClass; }
    public void setVargClass(String vargClass) { this.vargClass = vargClass; }

    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public String getMedicinePanchakarma() { return medicinePanchakarma; }
    public void setMedicinePanchakarma(String medicinePanchakarma) { this.medicinePanchakarma = medicinePanchakarma; }

    public String getPanchakarma() { return panchakarma; }
    public void setPanchakarma(String panchakarma) { this.panchakarma = panchakarma; }

    public String getGynecology() { return gynecology; }
    public void setGynecology(String gynecology) { this.gynecology = gynecology; }

    public String getPediatrics() { return pediatrics; }
    public void setPediatrics(String pediatrics) { this.pediatrics = pediatrics; }

    public String getOphthalmologyEnt() { return ophthalmologyEnt; }
    public void setOphthalmologyEnt(String ophthalmologyEnt) { this.ophthalmologyEnt = ophthalmologyEnt; }

    public String getNeurologicalPhysiotherapy() { return neurologicalPhysiotherapy; }
    public void setNeurologicalPhysiotherapy(String neurologicalPhysiotherapy) { this.neurologicalPhysiotherapy = neurologicalPhysiotherapy; }

    public String getOtherHealthIssues() { return otherHealthIssues; }
    public void setOtherHealthIssues(String otherHealthIssues) { this.otherHealthIssues = otherHealthIssues; }

    public String getHeardAboutDmamchrc() { return heardAboutDmamchrc; }
    public void setHeardAboutDmamchrc(String heardAboutDmamchrc) { this.heardAboutDmamchrc = heardAboutDmamchrc; }

    public String getHowHeardAboutDmamchrc() { return howHeardAboutDmamchrc; }
    public void setHowHeardAboutDmamchrc(String howHeardAboutDmamchrc) { this.howHeardAboutDmamchrc = howHeardAboutDmamchrc; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentRollNumber() { return studentRollNumber; }
    public void setStudentRollNumber(String studentRollNumber) { this.studentRollNumber = studentRollNumber; }

    public String getStudentPhoneNumber() { return studentPhoneNumber; }
    public void setStudentPhoneNumber(String studentPhoneNumber) { this.studentPhoneNumber = studentPhoneNumber; }

    public String getStudentEmailAddress() { return studentEmailAddress; }
    public void setStudentEmailAddress(String studentEmailAddress) { this.studentEmailAddress = studentEmailAddress; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getScore() { return score; }
    public void setScore(String score) { this.score = score; }
}