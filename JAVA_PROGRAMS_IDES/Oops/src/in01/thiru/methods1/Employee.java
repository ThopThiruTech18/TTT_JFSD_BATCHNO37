package in01.thiru.methods1;

public class Employee {

	String name;
	int age;
	double salary;

	void takeInputs(String l_name, int l_age, double l_salary) {
		name = l_name;
		age = l_age;
		salary = l_salary;
	}

	void printData() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(salary);
	}
	
	static void display()
	{
		
	}

	public static void main(String[] args) {

		Employee emp1 = new Employee();
		emp1.takeInputs("vijay", 15, 80000.0);
		emp1.printData();
		
		
	
		

	}

}
