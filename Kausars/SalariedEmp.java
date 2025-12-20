package Kausars;

public class SalariedEmp implements Employee{
    public String name;
    public int age;
    public double basic_pay;
    public int no_of_days;

    public void setName(String myName) {
        name = myName;
    }

    public void setAge(int myAge) {
        age = myAge;
    }

    public double Salary() {
        return basic_pay * no_of_days;
    }
}

