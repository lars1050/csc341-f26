import java.util.HashMap;

public class PriorityQueue {

	class PriorityValuePair {
		Integer priority;
		Basic value;
		
		PriorityValuePair(Integer p, Basic v) {
			priority = p;
			value = v;
		}
	}

	// Maximum number of elements that can be stored 
	private static final int capacity = 500;
	
	// current count of elements in the heap
	private int size = 0;
		    
	// Double data structures (heap and hash)
	private PriorityValuePair[] heap = new PriorityValuePair[capacity];
	private HashMap<Basic, Integer> hashMap = new HashMap<>();
	
	@Override
	public String toString() {
		String toReturn = "";
		
		// display at most 10
		int idxLimit = (size>10) ? 10 : size;
		for (int i=0; i<idxLimit; i++) {
			toReturn += "("+ heap[i].priority +", "+ heap[i].value + ") ";
		}
		return toReturn;
	}
	
	// emptiness determined by size
    public boolean empty() {
		return size==0;
	}
    
	// push, adjusting tree to maintain order
    public void push(Integer priority, Basic basic) {
    	PriorityValuePair pv = new PriorityValuePair(priority, basic);
		heap[size] = pv;
		
		// >>>>>>>>> TODO: Add to HashMap too
		
		size++;
		floatUp(size-1);
	}

    // pop max value, adjusting tree to maintain order
    public Basic pop() {
		
		//create variable to store return value
		Basic returnElement = heap[0].value;
		
		//set root to last value in array and sink it
		size--;
		swap(0,size);
		sinkDown(0);
		
		//return temp
		return returnElement;
	}
	
	// modify the key of the element, adjusting tree to maintain order
	public void changePriority(Integer priority, Basic value) {
	
		System.out.println("Changing priority of "+value+" to "+priority);
	
		// >>>>>>>>> TODO: use hashmap to find the element.
		// TODO: adjust the key value in the heap
		// floatUp or sinkDown, as appropriate
	}
	
	// swap the 2 values in the heap
	private void swap(int index1, int index2) {
	
		// >>>>>>>>> TODO: fix the hashmap for corresponding values

		PriorityValuePair temp = heap[index1];
		heap[index1] = heap[index2];
		heap[index2] = temp;
	}
	
	// return index of corresponding elements (relative to given index)
	private int left(int index) { return index*2 + 1; }
	private int right(int index) { return index*2 + 2; } 
	private int parent(int index) { return (index - 1) / 2; }
	
	//sink the value at heap[i] "down" the tree, as appropriate
	private void sinkDown(int i) {
	
		// are there children??
		boolean ordered = false;	
	
		// while there are children and it is not yet ordered
		while (left(i) < size && !ordered) {
		
			// initialize with i (parent) as max
			int indexOfMax = i;
			
			// is left child bigger ??
			if (heap[left(i)].priority > heap[i].priority) {
				indexOfMax = left(i);
			}
			// is right child bigger (if it exists) ??
			if (right(i)<size && heap[right(i)].priority > heap[indexOfMax].priority) {
				indexOfMax = right(i);
			}
			
			// do we swap ??
			if (i != indexOfMax) {
				swap(i,indexOfMax);
				i = indexOfMax;
			} else {
				ordered = true;
			}
		}
	}
	
	// recursively move heap[i] value up the tree, as appropriate
	private void floatUp(int i) {
	
		// if it is root, no where to go
		if (i==0) return;
		
		// is heap[i] bigger than parent ??
		if (heap[parent(i)].priority < heap[i].priority) {
			swap(i,parent(i));
			floatUp(parent(i));	
		}
	}
}