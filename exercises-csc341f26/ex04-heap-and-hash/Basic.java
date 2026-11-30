public class Basic {
	String alpha;
	int number;
	Basic(String a, int n) {
		alpha = a;
		number = n;
	}
	
	@Override
	public String toString() {
		return alpha+number;
	}
}