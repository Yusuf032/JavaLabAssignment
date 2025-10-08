abstract class Employee {
    abstract double calculateSalary();
}

class PermanentEmployee extends Employee {
    double calculateSalary() {
        return 50000;
    }
}

class ContractEmployee extends Employee {
    double calculateSalary() {
        return 30000;
    }

    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee();
        Employee e2 = new ContractEmployee();
        System.out.println(e1.calculateSalary());
        System.out.println(e2.calculateSalary());
    }
}
