package in02.thiru.constructor03;

public class CollegeMember {

	int g_id;
	String g_name;

	CollegeMember(int l_id, String l_name) {

		g_id = l_id;
		g_name = l_name;

	}
	
	void  printData()
	{
		System.out.println(this.g_id);
		System.out.println(this.g_name);
	}

}
