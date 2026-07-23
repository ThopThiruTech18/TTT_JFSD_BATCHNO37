package in.ttt.loops.patterns;

public class Pattern10 {

	public static void main(String[] args) {// 100X100=10000

		System.out.println("Stated the loop");

		for (int i = 1; i <= 5; i++) {

			for (int j = 1; j <=5; j++) {
				
				if(i == 1 || i==5 || j == 1 || j==5 )
				{
					System.out.print(i+" "+j);
				}
				else
				{
					System.out.print(" 			");
				}

			}
			
			System.out.println();

		}
	}

}
