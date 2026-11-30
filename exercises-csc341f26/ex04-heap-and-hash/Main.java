import java.util.Random;

public class Main {

	public static Random rand = new Random();

	public static void main(String[] args) {
	
		// Create 200 Basics (just in case you need that many)
		Basic[] array = new Basic[200];
		Integer number = 100;
		int alpha = 65;		// ascii "A"
		for (int i=0; i<200; i++) {
			array[i] = new Basic(Character.toString((char) alpha), number);
			number++;
			alpha++;
			alpha = alpha==91 ? 65 : alpha;
		}
		
		// Number of Basics being placed into the queue for testing
		int testSize = 6;
		
		// Push elements, giving them random priority
		PriorityQueue queue = new PriorityQueue();
		for (int i=0; i<testSize; i++) {
			queue.push(rand.nextInt(200),array[i]);
		}
		System.out.println("\nPushed elements with random priority.");
		System.out.println(queue);
		
		System.out.println("\nPopping all back out.");
		for (int i=0; i<testSize; i++) {
			System.out.print(queue.pop() + " ");
		}
		System.out.println();
		
		// -----   Testing for Changing Priority
		
		for (int i=0; i<testSize; i++) {
			queue.push(rand.nextInt(200),array[i]);
		}
		Basic toChange = new Basic("AA",1);
		queue.push(50,toChange);
		System.out.println("\nRe-populated and added AA,1 at priority 50");
		System.out.println(queue);
		
		queue.changePriority(500,toChange);	// make it top priority
		System.out.println("\nAfter priority changed.");
		System.out.println(queue);
		
		// and another priority change
		toChange = new Basic("ZZ",10);
		queue.push(50,toChange);
		System.out.println("\nAdded ZZ,10 at priority 50");
		System.out.println(queue);
		
		queue.changePriority(0,toChange);	// make it top priority
		System.out.println("\nAfter priority changed.");
		System.out.println(queue);

	}
}