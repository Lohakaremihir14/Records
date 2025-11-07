package pack1;

public class Main 
{
		public static void main(String[] args) 
		{
			Employee emp=new Employee("Mihir","Java",30000);
			System.out.println(emp.name());
			System.out.println(emp.branch());
			System.out.println(emp.salary());
			Employee emp1=new Employee("Mihir","Java",30000);
			System.out.println(emp.equals(emp1));
		}
}
