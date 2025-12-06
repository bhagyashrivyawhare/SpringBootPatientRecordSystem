package com.patient.service;

import com.patient.entity.Patients;

import java.util.List;

public interface PatientService {
//    Add new patient
    Patients savePatient(Patients patients);


//    View all records
    List<Patients> getAllPatient();
//    Update disease or admitted date
    Patients updateById(int id,Patients patients);

//    Delete patient by ID
    String deleteById(int id);
}
