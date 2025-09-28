package payroll; import employee.*; 
 
public class PayrollSystem {     public static void generatePayslip(Employee e) {         System.out.println("---- Payslip ----"); 
        e.displayDetails(); 
        System.out.println("Total Salary: " + e.getSalary()); 
        System.out.println("-----------------"); 
    } 
    public static void main(String[] args) { 
        Manager m = new Manager("Ravi", 50000, 10000);         HR h = new HR("Neha", 30000, 5000);         generatePayslip(m); 
        m.approveLeave();         generatePayslip(h); 
        h.hireEmployee(); 
    } 
} 

