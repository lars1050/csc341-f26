### Heap and Hash Exercise 
_Practice for Exam 4_

Priority Queues are used to store data that has an ordering based on the importance of that data (its priority). Two potential implementations for a priority queue are 1) an array sorted by priority such that the highest priority item is at the end, or 2) a heap, which is also an array, but it is operated on and visualized as a tree.

Typically with any type of queue, we only operate at the "end" of the structure, not in the middle. However, if an element changes priority, the element may have to be reordered in the tree. This means it must first be found, then modified.

Runtimes:

| Implementation | add | remove | find |
| :--- | :--- | :--- | :--- |
| ordered array | O(n) | O(1) | O(lg n) |
| heap | O(lg n) | O(lg n) | O(n) |

As you can see from the runtimes, if you are removing frequently and adding infrequently, an ordered array is a great option. However, these data are typically very dynamic with lots of adds and removes. Furthermore, if data changes priority frequently, that find method will really slow it down.

Combining data structures can be a way to create more efficient code with respect to runtime, at the cost of being memory efficient (it takes twice as much). One of those combinations is a Heap+HashTable. The Hash Table stores the index of each value in the Heap, changing the find runtime from O(n) to O(1).

- Heap stores an object with a priority at a given index. Note that the Heap stores a PriorityValuePair which is an (Integer, Basic) tuple.
- HashTable is keyed on a heap object and its value is the index of that object within the heap. HashMap\<Basic,Integer>.
	
In this exercise, the heap has been implemented for you. Your task is to add the functionality of a HashTable.

- When adding an element to the Heap, also add it to the HashMap
- In the helper function swap(), change the index values within the HashMap, as appropriate.
- Write the changePriority() method, which uses the HashMap to find an element. It then changes its priority, and reorders the heap, as appropriate.

Note how an element is added to the heap as a (priority,value). This is converted to a PriorityValuePair object and stored in the heap.

```
// in main
Basic basic = new Basic("AA",1);
queue.push(50,basic);

// in PriorityQueue
public void push(Integer priority, Basic basic) {
   PriorityValuePair pv = new PriorityValuePair(priority, basic);
   heap[size] = pv;
```



