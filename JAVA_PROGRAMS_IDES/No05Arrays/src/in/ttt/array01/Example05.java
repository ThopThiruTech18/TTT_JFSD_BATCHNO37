package in.ttt.array01;

public class Example05 {
//	1] WAJP to find the sum of all elements in the array.
	public static void main(String[] args) {
		
		int[] numbers= {10,78,56,89,98};
		
		int sum=0;
		
		for (int num : numbers) {
			
			sum=sum+num;  //0+10->sum(10)-->10+20=30(sum)-->30+30=60(sum)
			              //sum=sum+num
		}
		
		System.out.println("Average of the all elements is : "+(sum/numbers.length));

		

	}

}
