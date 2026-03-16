package com.gal.bootcomapny.service;

import com.gal.bootcomapny.dao.DepartmentDao;
import com.gal.bootcomapny.model.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    DepartmentDao departmentDao;

    @Autowired
    public DepartmentServiceImpl(DepartmentDao departmentDao) {
        this.departmentDao = departmentDao;
    }

    @Override
    public Department find(int deptid) {
        return departmentDao.find(deptid);
    }
}
