import SingleResponsibilityPrinciple.Repository.EmployeePrinter;
import SingleResponsibilityPrinciple.Repository.EmployeeRepo;
import SingleResponsibilityPrinciple.Service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        EmployeeRepo repo = new EmployeeRepo();
        EmployeeService service = new EmployeeService(repo);
        EmployeePrinter printer = new EmployeePrinter();

        service.createEmployee("Vignesh", "S", 45678, 12);
        service.createEmployee("John", "Doe", 50000, 10);

        printer.printAll(repo.findAll());
    }
}
