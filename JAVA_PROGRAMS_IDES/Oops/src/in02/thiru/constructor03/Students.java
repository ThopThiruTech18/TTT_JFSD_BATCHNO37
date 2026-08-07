package in02.thiru.constructor03;

public class Students extends CollegeMember {

	double g_marks;

	Students(int l_id, String l_name, double l_marks) {
		super(l_id, l_name);
		g_marks = l_marks;

	}

	void printData() {
		System.out.println(super.g_id);
		System.out.println(super.g_name);
		super.printData();
		System.out.println(g_marks);
	}

}
