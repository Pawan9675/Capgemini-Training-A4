package com.gal.bootcomapny;

import com.gal.bootcomapny.dao.DepartmentDao;
import com.gal.bootcomapny.model.Department;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BootcomapnyApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(BootcomapnyApplication.class, args);
        DepartmentDao dao = context.getBean(DepartmentDao.class);
        Department department = dao.find(10);
        System.out.println(department);
    }

}
