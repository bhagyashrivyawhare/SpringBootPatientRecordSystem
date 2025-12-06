package com.patient.controller;

import com.patient.entity.Patients;
import com.patient.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {
    @Autowired
    PatientService patientService;

    @PostMapping("/addpatient")
    public ResponseEntity<Patients> savePatient(@RequestBody Patients patients){
        Patients newPatient=patientService.savePatient(patients);
        return new ResponseEntity<>(newPatient, HttpStatus.CREATED);
    }

    @GetMapping ("/getAll")

    public ResponseEntity<List<Patients>> getAllpatient() {
       List<Patients> patientsList= patientService.getAllPatient();
        return new ResponseEntity<>(patientsList,HttpStatus.FOUND);
    }
    //Update by id
    @PutMapping("/update/{id}")
    public ResponseEntity<Patients> updateById(@PathVariable("id") int id,@RequestBody Patients patients){
      Patients updatepatient=  patientService.updateById(id, patients);
      return new ResponseEntity<>(updatepatient,HttpStatus.OK);
    }
@DeleteMapping("/delete-by-id/{id}")
    public ResponseEntity<String > deleteById(@PathVariable("id") int id){
        String msg=patientService.deleteById(id);
        return new ResponseEntity<>(msg,HttpStatus.OK);
}

}
