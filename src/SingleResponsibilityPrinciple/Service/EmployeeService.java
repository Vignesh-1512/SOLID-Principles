package SingleResponsibilityPrinciple.Service;

import SingleResponsibilityPrinciple.Employee.Employee;
import SingleResponsibilityPrinciple.Repository.EmployeeRepo;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    EmployeeRepo repo;

    public EmployeeService(EmployeeRepo repo){
        this.repo=repo;
    }

    public void createEmployee(String firstName, String lastName, int income, int nbHoursPerWeek){
        repo.add(new Employee(firstName, lastName, income,nbHoursPerWeek));
    }
}
