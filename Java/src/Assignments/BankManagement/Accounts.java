package Assignments.BankManagement;

public class Accounts {
    int id;
    String name;
    double acBalance;

    public Accounts(int id,String name,double acBalance){
        this.id = id;
        this.name = name;
        this.acBalance = acBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAcBalance() {
        return acBalance;
    }

    public void setAcBalance(double acBalance) {
        this.acBalance = acBalance;
    }
}
