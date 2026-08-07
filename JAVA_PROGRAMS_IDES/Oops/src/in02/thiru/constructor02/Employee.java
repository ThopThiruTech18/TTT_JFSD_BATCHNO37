package in02.thiru.constructor02;

public class Employee {

	String g_name;
	int g_age;
	double g_salary;

	Employee() {

	}

	Employee(String l_name, int l_age, double l_salary) {

		g_name = l_name;
		g_age = l_age;
		g_salary = l_salary;

	}

	void printData() {
		System.out.println(g_name);
		System.out.println(g_age);
		System.out.println(g_salary);
	}

	public static void main(String[] args) {
		Employee emp1 = new Employee("Vinay", 30, 30000);

		emp1.printData();
		
		System.out.println("--------------------------------");

		Employee emp2 = new Employee("kiran", 30, 30000);

		emp2.printData();
		System.out.println("--------------------------------");
		
		Employee emp3 = new Employee("vikas", 30, 30000);

		emp3.printData();
		System.out.println("--------------------------------");

		Employee emp4 = new Employee("bhanu", 30, 30000);

		emp4.printData();
	}

}
