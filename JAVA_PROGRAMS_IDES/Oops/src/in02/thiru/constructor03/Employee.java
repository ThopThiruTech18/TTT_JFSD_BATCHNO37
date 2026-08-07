package in02.thiru.constructor03;

public class Employee extends CollegeMember {

	double g_salary;

	Employee(int l_id, String l_name, double l_salary) {
		super(l_id, l_name);
		g_salary = l_salary;

	}

	void printData() {
		
		super.printData();
		System.out.println(g_salary);
	}

}
