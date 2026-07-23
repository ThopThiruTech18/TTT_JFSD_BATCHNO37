package in.ttt.array01;

public class Example23 {

	public static void main(String[] args) {
		
		//1 to 5

		int[] array1 = { 1, 2, 4,5};
		
		int sum2=0;  //12
		for (int i = 0; i < array1.length; i++) {
			sum2=sum2+array1[i];
		}
		
		
		int sum1=0;
		for (int i = 1; i <=5; i++) {//1+2+3+4+5=15
			sum1=sum1+i;
		}
		
		System.out.println(sum1-sum2);
		
		
		
	}

}
