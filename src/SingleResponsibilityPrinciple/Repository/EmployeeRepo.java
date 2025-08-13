package SingleResponsibilityPrinciple.Repository;

import SingleResponsibilityPrinciple.Employee.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepo {
    List<Employee> employeeList=new ArrayList<>();

    public void add(Employee e){
        employeeList.add(e);
    }

    public List<Employee> findAll(){
        return employeeList;
    }
}
