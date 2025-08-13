package SingleResponsibilityPrinciple.Employee;

public class Employee {
    private String firstName;
    private String lastName;
        private int Income;
        private int nbHoursPerWeek;

    public Employee(String firstName,String lastName,int income,int nbHoursPerWeek){
            setIncome(income);
            setNbHoursPerWeek(nbHoursPerWeek);
            this.firstName=firstName;
            this.lastName=lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getIncome() {
        return Income;
    }

    public void setIncome(int income) {
        if(income<0){
            throw new IllegalArgumentException("Income must be positive");
        }

        Income = income;
    }

    public int getNbHoursPerWeek() {
        return nbHoursPerWeek;
    }

    public void setNbHoursPerWeek(int nbHoursPerWeek) {
        if(nbHoursPerWeek<=0){
            throw new IllegalArgumentException("Income must be positive");
        }
        this.nbHoursPerWeek=nbHoursPerWeek;
    }

    public String getFullName(){
        return this.firstName+" "+this.lastName;
    }
}
