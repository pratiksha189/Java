package Day02.AccessSpecifier1;

public class Employee {
    public String name;
    private int salary;
    float incentive;
    protected String department;
    public Employee(String name, int salary, float incentive){
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.incentive = incentive;
    }
    public String getName(){
        return this.name;
    }

    @Override
    public String toString() {
        return this.name+" "+this.salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department=department;
    }

    public void setIncentive(float incentive) {

        this.incentive = incentive;
    }
}