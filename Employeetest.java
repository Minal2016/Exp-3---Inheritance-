class Employeetest{
public static void main(String[] args){
Employee emp1=new Employee("suhana","bagwan",20000);
Employee emp2=new Employee("suhani","khan",20000);
System.out.println("Yearly salary before raise: ");
System.out.println(emp1.getfirstname()+" "+emp1.getlastname()+":"+emp1.getYearlySalary());
System.out.println(emp2.getfirstname()+" "+emp2.getlastname()+":"+emp2.getYearlySalary());
emp1.setmsalary(emp1.getmsalary()*1.10);
emp2.setmsalary(emp1.getmsalary()*1.10);
System.out.println("yearly salary after 10% raise");
System.out.println(emp1.getfirstname()+" "+emp1.getlastname()+" :"+emp1.getyearlysalary());
System.out.println(emp2.getfirstname()+" "+emp2.getlastname()+" :"+emp2.getyearlysalary());
}
}


