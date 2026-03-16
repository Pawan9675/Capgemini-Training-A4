package com.gal.bootcomapny.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Department {
    @Id
    @Column(name="department_id")
    int department_id;

    @Column(name="department_name")
    String department_name;

    @Column(name="manager_id")
    Integer manager_id;

    public int getDepartment_id() {
        return department_id;
    }
    public String getDepartment_name() {
        return department_name;
    }
    public Integer getManager_id() {
        return manager_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }
    public void setDepartment_name(String department_name) {
        this.department_name = department_name;
    }
    public void setManager_id(Integer manager_id) {
        this.manager_id = manager_id;
    }

    @Override
    public String toString() {
        return "Department{" +
                "department_id=" + department_id +
                ", department_name='" + department_name + '\'' +
                ", manager_id=" + manager_id +
                '}';
    }
}
