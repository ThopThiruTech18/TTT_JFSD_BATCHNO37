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
public class UnaryOparator2 {

	public static void main(String[] args) {

		// pre-increment
		int a = 10;

		System.out.println(a++);// 10
		System.out.println(a++);// 10+1=11
		System.out.println(a++);// 11+1=12
		System.out.println(a++);// 12+1=13
		System.out.println(a++);// 13+1=14
		System.out.println(a++);// 14+1=15
		System.out.println(a++);// 15+1=16
		System.out.println(a++);// 16+1=17

	}

}
