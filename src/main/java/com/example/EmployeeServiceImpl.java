package com.example;

import com.google.inject.persist.Transactional;
import com.example.entity.EmployeeEntity;
import com.google.inject.Provider;
import com.google.inject.Inject;
import jakarta.persistence.EntityManager;

import java.sql.Date;
import java.time.Instant;

public class EmployeeServiceImpl implements EmployeeService {

    private Provider<EntityManager> entityManagerProvider;

    @Inject
    public EmployeeServiceImpl(Provider<EntityManager> entityManagerProvider) {
        this.entityManagerProvider = entityManagerProvider;
    }

    @Override
    @Transactional
    public String update() {
        System.out.println("*** STARTING THE UPDATE ***");
        updateTimestamp();
        System.out.println("*** UPDATE COMPLETED ***");
        return "OK";
    }

    private void updateTimestamp() {
        EntityManager entityManager = entityManagerProvider.get();
        EmployeeEntity employeeEntity = entityManager.find(EmployeeEntity.class, Integer.valueOf(1));
        System.out.println("Record retrieved from DB: " + employeeEntity.getTimestamp());
        employeeEntity.setTimestamp(Date.from(Instant.now()).toString());
        entityManager.persist(employeeEntity);
        System.out.println("Record updated to: " + employeeEntity.getTimestamp());
        System.out.println("Request served using entity manager: " + entityManager.hashCode());
    }
}