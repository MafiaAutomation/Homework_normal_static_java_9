package StaticMethod;

public class Kichen {
	
	

	public static void main(String[] args) {
		// static/non static method practise
		Kichen halima = new Kichen();
		halima.rafik();
		
	}

	public void rafik() {
		String A = "Samuel ";
		String B = "Robert";
		String fullname = A+B;
		System.out.println(fullname);
	}
}
