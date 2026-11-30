  abstract class Employee
{
     String name;
      final int id;
    private static int count= 0;
    String department;

    abstract double calculatePay();

    Employee(String name, String department)
    {
        count= count+1;
        id= count;
        // assigns the final id a value

        this.name= name;
        this.department= department;

    }

}
class FullTimeEmployee extends Employee
{
    double FixedSalary;
    FullTimeEmployee(String name, String department, double FixedSalary)
    {
        super(name, department);
        this.FixedSalary= FixedSalary;
    }
    double calculatePay()
    {
        return FixedSalary;
    }

}
 class PartTimeEmployee extends Employee
 {
    double hourlyRate;
    int hoursWorked;
     PartTimeEmployee(String name, String department, double hourlyRate, int hoursWorked)
     {
        super( name, department);
        this.hourlyRate= hourlyRate;
        this.hoursWorked= hoursWorked;
     }

     double calculatePay()
     {
        return hourlyRate * hoursWorked;
     }
 }
 class ContractEmployee extends Employee
 {

    String projectName;
    double contractAmount;
     ContractEmployee(String name, String department, String projectName, double contractAmount)
     {
         super( name, department);
         this.projectName= projectName;
         this.contractAmount= contractAmount;
     }
     double calculatePay()
     {
         return contractAmount;
     }

 }

 class test
 {
     public static void main(String[] args)
     {
          ContractEmployee a= new ContractEmployee("Rain", "accounting", "testing", 3000.00);
         // a.id= 8;
        // a.department= "accounting";
         // a.name= "Rain";
          System.out.println(a.id);
         System.out.println(a.name);
         System.out.println(a.department);
         System.out.println(a.calculatePay());
          // a.id= 8;
     }
 }




