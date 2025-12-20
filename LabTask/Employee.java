package LabTask;
interface Employee {
    void setName(String myName);
    void setAge(int myAge);
    double Salary();
}
class SalariedEmp implements Employee {

    String name;
    int age;
    double basic_pay;
    int no_of_days;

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
class HourlyEmp implements Employee {

    String name;
    int age;
    int no_of_hrs;
    double rate_per_hrs;

    public void setName(String myName) {
        name = myName;
    }

    public void setAge(int myAge) {
        age = myAge;
    }

    public double Salary() {
        return no_of_hrs * rate_per_hrs;
    }
}
public class Employee implements Employee extends 
