package com.gal.bootcomapny.api;

import com.gal.bootcomapny.model.Department;
import com.gal.bootcomapny.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DepartmentController {
    @Autowired
    DepartmentService departmentService;

    @RequestMapping("/department")
    @ResponseBody
    public String getDepartment() {
        Department department = departmentService.find(10);
        return department.toString();
    }
}
