//Write a Java program that creates a class hierarchy for employees of a company.
// The base class should be Employee, with subclasses Manager, Developer, and Programmer.
// Each subclass should have properties such as name, address, salary, and job title.
// Implement methods for calculating bonuses, generating performance reports,
// and managing projects.



package Inheritance;

class Employee {
    String name;
    String address;
    double salary;
    String jobTitle;

    Employee(String name, String address, double salary, String jobTitle){
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    void calculateBonus(){};

    void generatePerformanceReport(){};

    void manageProject(){};

}

class Manager extends Employee{
    Manager(String name, String address, double salary){
        super(name,address,salary,"Manager");
    }
    @Override
    void calculateBonus() {
        System.out.println("Manager Bonus: " + (salary * 0.20));
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " Performance: Excellent");
    }

    @Override
    void manageProject() {
        System.out.println(name + " manages company projects.");
    }

}


class Developer extends Employee{
    Developer(String name, String address, double salary){
        super(name,address,salary,"Developer");
    }

    @Override
    void calculateBonus() {
        System.out.println("Developer Bonus: " + (salary * 0.10));
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " Performance: Awesome");
    }

    @Override
    void manageProject() {
        System.out.println(name + " develops application modules.");
    }
}

class Programmer extends Employee{
    Programmer(String name, String address, double salary){
        super(name,address,salary,"Programmer");
    }

    void calculateBonus() {
        System.out.println("Programmer Bonus: " + (salary * 0.10));
    }

    @Override
    void generatePerformanceReport() {
        System.out.println(name + " Performance: Average");
    }

    @Override
    void manageProject() {
        System.out.println(name + " writes program code.");
    }
}

class Main6{
    public static void main(String[] args) {
        Employee e1 = new Manager("Arjun", "Chennai", 80000);
        Employee e2 = new Developer("Rahul", "Bangalore", 60000);
        Employee e3 = new Programmer("Kiran", "Hyderabad", 50000);

        e1.calculateBonus();
        e1.generatePerformanceReport();
        e1.manageProject();

        System.out.println();

        e2.calculateBonus();
        e2.generatePerformanceReport();
        e2.manageProject();

        System.out.println();

        e3.calculateBonus();
        e3.generatePerformanceReport();
        e3.manageProject();
    }
}