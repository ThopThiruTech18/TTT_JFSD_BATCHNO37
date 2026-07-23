package in.ttt.array01;

public class Example04 {
//	1] WAJP to find the sum of all elements in the array.
	public static void main(String[] args) {
		
		int[] numbers= {10,20,30,40};
		
		int sum=1;
		
		for (int num : numbers) {
			
			sum=sum*num;  //0+10->sum(10)-->10+20=30(sum)-->30+30=60(sum)
			              //sum=sum+num
		}
		
		System.out.println("Sum of the all elements is : "+sum);

		

	}

}
