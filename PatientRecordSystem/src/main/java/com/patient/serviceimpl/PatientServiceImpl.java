package com.patient.serviceimpl;

import com.patient.entity.Patients;
import com.patient.repository.PatientRepository;
import com.patient.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    PatientRepository patientRepository;

    //add patient
    @Override
    public Patients savePatient(Patients patients) {
       Patients newPatients= patientRepository.save(patients);
        return newPatients;
    }

    @Override
    public List<Patients> getAllPatient() {
        List<Patients>patientsList=patientRepository.findAll();
        return patientsList;
    }

    @Override
    public Patients updateById(int id, Patients patients) {
        Patients patients1=patientRepository.findById(id).orElseThrow(()->new IllegalArgumentException());
        patients1.setAdmittedDate(patients.getAdmittedDate());
        patients1.setDisease(patients.getDisease());
       Patients updateValues= patientRepository.save(patients1);
        return updateValues;
    }

    @Override
    public String deleteById(int id) {
        patientRepository.deleteById(id);
        String message="patient deleted with id" +id;
        return message;
    }
}
