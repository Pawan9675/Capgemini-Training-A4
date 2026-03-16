package com.gal.bootcomapny.dao;

import com.gal.bootcomapny.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DepartmentDaoImpl implements DepartmentDao {
    @Autowired
    EntityManagerFactory emf;

    @Override
    public Department find(int deptid) {
        EntityManager em = emf.createEntityManager();
        Department department = em.find(Department.class, deptid);
        return department;
    }
}
