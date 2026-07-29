import java.util.Scanner;

class Employee {
    private int empId;
    private String name;
    private double salary;

    public void setDetails(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;

        if (salary < 0) {
            System.out.println("Invalid Salary");
        } else {
            this.salary = salary;
        }
    }

    public void display() {
        if (salary >= 0) {
            System.out.println("Employee ID : " + empId);
            System.out.println("Employee Name : " + name);
            System.out.println("Salary : " + (int)salary);
        }
    }
}

    class TCS1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empId = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();

        Employee emp = new Employee();
        emp.setDetails(empId, name, salary);
        emp.display();
    }
}