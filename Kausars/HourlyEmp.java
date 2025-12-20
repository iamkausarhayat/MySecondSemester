package Kausars;

class HourlyEmp implements Employee {

    public String name;
    public int age;
    public int no_of_hrs;
    public double rate_per_hrs;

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


