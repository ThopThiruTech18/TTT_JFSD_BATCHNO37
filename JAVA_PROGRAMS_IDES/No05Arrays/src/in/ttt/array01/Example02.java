package in.ttt.array01;

import java.util.Arrays;

public class Example02 {
	
	
	
	
	

	public static void main(String[] args) {

		int[] array7 = new int[4];
		

		array7[0] = 100;
		array7[1] = 200;
		array7[2] = 400;
		array7[3] = 600;
//		array7[4]=100;

		System.out.println(array7);
		System.out.println(Arrays.toString(array7));
		// 0,1 //4
		for (int i = 0; i < array7.length; i++) {

			System.out.println(array7[i]);// 100,200

		}
	System.out.println();	
		for (int i : array7) {
			System.out.println(i);
		}
		
		System.out.println("while loop");	
		int start=0;
		int end =array7.length-1;
		while(start <= end)
		{
			System.out.println(array7[start]);
			start+=1; //start+=1
		}
		
		
		System.out.println("do-while loop");	
		int start1=0;
		int end1 =array7.length-1;
		do
		{
			System.out.println(array7[start1]);
			start1+=1; //start+=1
		}
		while(start1 <= end1);
		
		
		
//		Example02 name1=new Example02();
//		System.out.println(name1.hashCode());
//		
//		Example02 name2=new Example02();
//		System.out.println(name2.hashCode());
//		
//		Example02 name3=new Example02();
//		System.out.println(name3.hashCode());


	}

}
