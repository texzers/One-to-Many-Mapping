package com.employee.one_to_many.Service;

import com.employee.one_to_many.Entity.Companies;
import com.employee.one_to_many.Entity.Employee;
import com.employee.one_to_many.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Services {
    @Autowired
   private EmployeeRepo employeeRepo;

    public Employee employeeInfo(Employee employee){
        for (Companies company : employee.getCompanies()) {
            company.setEmployee(employee);
        }
       return employeeRepo.save(employee);
    }

}
