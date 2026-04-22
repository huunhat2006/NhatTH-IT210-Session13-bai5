package com.restaurant.it210session13bai5.reporitory;

import com.restaurant.it210session13bai5.entity.Prescription;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public PrescriptionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription", Prescription.class)
                .getResultList();
    }

    public void save(Prescription p) {
        sessionFactory.getCurrentSession().saveOrUpdate(p);
    }

    public List<Prescription> searchByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription p WHERE p.patientCode = :code", Prescription.class)
                .setParameter("code", code)
                .getResultList();
    }
}