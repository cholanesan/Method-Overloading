class Employee{
    int ID;
    double Salary;
    String name;
    double bonus;
    double finalSalary;

    Employee(int a, double b, String c){
        ID = a;
        Salary = b;
        name = c;
    }

     void calculateBonus(){
        bonus = Salary * 10.0/100;
        finalSalary = Salary + bonus;
    }

    void displayDetails(){
        System.out.println("Employee ID : "+ID);
        System.out.println("Employee name : "+name);
        System.out.println("Salary : "+Salary);
        System.out.println("Bonus : "+bonus);
        System.out.println("Final Salary : "+finalSalary);
    }
}

public class Example {
    public static void main(String[] args) {
        Employee e1 = new Employee(001,15000,"Rahul");
        Employee e2 = new Employee(002,36000,"Hemanth");
        e1.calculateBonus();
        e2.calculateBonus();
        e1.displayDetails();
        System.out.println("\n");
        e2.displayDetails();
    }
}
