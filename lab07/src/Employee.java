class Intern extends Employee{
    int INetSalary;  // intern Net Salary
    Intern(int b,int a,int d){
        super(b,a,d);
    }
    Intern(){

    }

    @Override
    void calculateSalary() {
        INetSalary = BaseSalary + Allowances - Deduction;
        System.out.println("The Salary of Intern is:"+INetSalary);
    }
}
class Developer extends Employee{
    int DNetSalary;  // Developer net Salary
    Developer(int a,int b,int c){
        super(a,b,c);
    }
    Developer(){

    }

    @Override
    void calculateSalary() {
        DNetSalary = BaseSalary + Allowances - Deduction;
        System.out.println("The Developer Salary is:"+DNetSalary);
    }
}

class Manager extends Employee{
    int MNetSalary;    // MNetSalary --> Manager net Salary
    Manager(int x,int y,int z){
        super(x,y,z);
    }
    Manager(){

    }

    @Override
    void calculateSalary() {
        MNetSalary = BaseSalary + Allowances - Deduction;
        System.out.println("The Salary of Manager is:"+MNetSalary);
    }
}


public class Employee {
    int Allowances;
    int Deduction;
    int BaseSalary;

    void calculateSalary(){

    }
    // parametrized Constructor
    Employee(int Allowances,int Deduction,int BaseSalary){
        this.Allowances = Allowances;
        this.Deduction = Deduction;
        this.BaseSalary = BaseSalary;
    }
    // default Constructor
    Employee(){

    }
    public static void main(String[] args){
        Employee M = new Manager(50000,23000,2000);  // M stands for Manager object
        Employee D = new Developer(13000,5900,1500); // D stands for Developer object
        Employee I = new Intern(3000,6000,1000); // I stands for intern object

        M.calculateSalary();   // calls the manager calculate salary method

        D.calculateSalary();     // calls the developer calculate salary method
        I.calculateSalary();       // calls the intern calculate salary method
    }
}
