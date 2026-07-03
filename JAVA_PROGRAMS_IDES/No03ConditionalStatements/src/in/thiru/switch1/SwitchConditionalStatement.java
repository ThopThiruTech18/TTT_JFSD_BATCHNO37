package in.thiru.switch1;

public class SwitchConditionalStatement {
	
	
	public static void main(String[] args) {
		
		int roomNo=4;
		
		switch(roomNo)
		{
		case 1: System.out.println("Room No-1 Glow the bulb");break;
		case 2: System.out.println("Room No-2 Glow the bulb");
		case 3: System.out.println("Room No-3 Glow the bulb");break;
		case 4: System.out.println("Room No-4 Glow the bulb");
		case 5: System.out.println("Room No-5 Glow the bulb");break;
		
		default: System.out.println("Please Give valid room no(1-5)");
		}
		
	}

}
