package com.restaurant.it210session13bai5.service;

import com.restaurant.it210session13bai5.entity.Prescription;
import com.restaurant.it210session13bai5.reporitory.PrescriptionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }

    public List<Prescription> getAll() {
        return repository.findAll();
    }
    @Transactional
    public void save(Prescription p) {
        repository.save(p);
    }

    public List<Prescription> search(String code) {
        return repository.searchByPatientCode(code);
    }
}