package com.ayurveda.backend.controller;


import com.ayurveda.backend.entity.FormData;
import com.ayurveda.backend.repository.FormDataRepository;
import com.ayurveda.backend.service.CSVService;
import com.ayurveda.backend.service.FormDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/csv")
public class CsvController {

   @Autowired
    private CSVService csvService ;

   @Autowired
   private FormDataRepository formDataRepository;

    @Autowired
    private FormDataService formDataService;
    private String wardArea;


    @PostMapping("/upload")
    public ResponseEntity <String> uploadCsv(@RequestParam("file")MultipartFile file){
       try{
           if (file.isEmpty()){
               return ResponseEntity.badRequest().body("Please upload a CSV file.");
           }
           String result = csvService.uploadCsv(file);
           return ResponseEntity.ok(result);
       } catch (Exception e) {
           return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
       }
   }

  @GetMapping("/recivedData")
    public ResponseEntity <List<FormData>> GetData()
  {
      List <FormData> data = formDataRepository.findAll();
      return ResponseEntity.ok(data) ;
  }


    @GetMapping("/filter")
    public ResponseEntity<List<FormData>> filterData(
            @RequestParam(required = false) String villageName,
            @RequestParam(required = false) String patientName,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String age,
            @RequestParam(required = false) String wardArea,
            @RequestParam(required = false) String occupation,
            @RequestParam(required = false) String educationLevel,
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String studentRollNumber,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String distanceFromHospital,
            @RequestParam(required = false) String vargClass,
            @RequestParam(required = false) String medicinePanchakarma,
            @RequestParam(required = false) String panchakarma,
            @RequestParam(required = false) String gynecology,
            @RequestParam(required = false) String pediatrics,
            @RequestParam(required = false) String ophthalmologyEnt,
            @RequestParam(required = false) String neurologicalPhysiotherapy,
            @RequestParam(required = false) String surgery

    ) {
        this.wardArea = wardArea;

        List<FormData> result = formDataService.filterData(
                villageName, patientName, gender, age,
                wardArea, occupation, educationLevel,
                studentName, studentRollNumber, date,
                distanceFromHospital, vargClass,   me
        );
        return ResponseEntity.ok(result);
    }


}
