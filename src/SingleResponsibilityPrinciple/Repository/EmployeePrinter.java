package SingleResponsibilityPrinciple.Repository;

import SingleResponsibilityPrinciple.Employee.Employee;
import SingleResponsibilityPrinciple.Service.EmployeeService;

import java.util.List;

public class EmployeePrinter {
    EmployeeRepo repo;

//    public EmployeePrinter(){
//        this.repo=repo;
//    }

    public void printAll(List<Employee> employeeList){
        for (Employee e:employeeList){
            System.out.println(e.getFullName());
        }
    }
}
