package in.thiru.unaryoparator;

//Unery Operator :
//-----------------
//       pre-> first --> same line(1)
//		 post->last  --> next line (1)
//		1)Increment Operator
//				1)Pre-Increment(++a)
//				2)Post-Increment(a++)
//				NOTE:
//				++a --> increasing by 1 in same line
//				a++ --> increasing by 1 in next line
//		2)Decrement Operator
//				1)Pre-Decrement(--a)
//				2)Post-Decrement(a--)
//				NOTE:
//				--a --> decreasing by 1 in same line
//				a-- --> decreasing by 1 in next line
public class UnaryOparator5 {

	public static void main(String[] args) {

		// pre-increment
		int a = 10;

		System.out.println(a--); //10
		System.out.println(a--); //10-1=9
		System.out.println(a--); //9-1=8
		System.out.println(a--); //8-1=7
		System.out.println(a--);//7-1 =6
		System.out.println(a--);//6-1 =5
		System.out.println(a--);//5-1 =4
		System.out.println(a--); //4-1=3
		System.out.println(a);	//3-1=2
		
		

	}

}
