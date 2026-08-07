package in01.thiru.methods;

public class Main {
	
	public static void main(String[] args) {
		
		Calculator1 cal=new Calculator1();
		int output = cal.add(100, 200);
		System.out.println(output);
		
		
		Calculator2 name=new Calculator2();	
		name.add(10, 20);
		
		
		Calculator3 name1=new Calculator3();	
		int addOutput = name1.add();
		System.out.println(addOutput);
		
		Calculator4 name4=new Calculator4();
		name4.add();
		
	}

}
