### CSC341 F26 – Using AI for Graphs and Graph Algorithms

#### DUE: Wednesday, Dec 16 end-of-day

There is flexibility on the deadline, but please discuss with Dr. Larson so she knows when to expect your assignment.

This lesson was developed with claude.ai. You are welcome to use a different AI to generate the code, including claude code if you have a subscription. Note that you might run out of free tokens with your AI. Let Dr. Larson know if this becomes an issue.

In this lab you will use AI-assisted coding to build a graph from a real-world dataset, and implement the breadth-first search (BFS), depth-first search (DFS), and Dijkstra's algorithm. There are questions to be answered related to code development, code analysis, and process reflection.

__Deliverables__:
- Graph implementation in the folder prog11-ai-graphs.
- A simple readme.md to explain how to use the code.
- AI prompts in a text file. Submit with the code on gitlab.
- Answers to questions (at the bottom of this file). Submit on Moodle.

Please read all the directions carefully before starting this assignment. You will need to see the big picture before starting to prompt the AI.

_Tips for Effective AI Coding (from AI)_

- Be specific about language, data structures, and method names in your prompts. Vague prompts produce vague code.
- Ask AI to explain its choices, not just write the code. Follow up with: "Why did you use a HashMap here instead of an array?"
- Test small before testing large. Build a 5-node graph by hand and verify your algorithms produce the correct output before loading the full dataset.
- If AI’s implementation fails on the large dataset, ask it to diagnose the problem: "This runs out of memory on a 2M node graph. What is wrong and how do you fix it?"

<hr>

### Create a Graph Structure

Prompt AI to build your Graph class and any helper classes that you need. There are example prompts below, but before you simply copy and paste, think carefully about how you feed the sequence of prompts to the AI. You are welcome to let the AI choose the structure. Sometimes if you give a huge prompt for the whole problem, it can be hard to understand the code it produces. But if you are not specific enough, you end up doing a lot of back and forth with the AI to confirm using lots of tokens. 

**Please write out your prompts in a text file** that you will be submitting. Then copy and paste this into the AI. If you are using a subscription to claude code, this can be configured as a markdown file that claude will read.

Let the system know that you will be reading in a real-world dataset, and there will be code to parse the csv file to create the graph. You will be applying BFS, DFS, and/or Dijkstra's algorithm to the graphs. Also, the command line will be used to execute the code and prompting the user to choose a dataset, algorithm, a source vertex, and a destination.

_Example_: Build a Graph class in Java where each Vertex object stores its own adjacency list as a list of adjacent vertex references and edge weights). The Graph class holds a collection of all vertices. Use a HashMap to look up a vertex by its ID. 

_Example_: Implement the following methods on Graph: addVertex(id), addEdge(id1, id2, weight), adjacent(id), and hasEdge(id1, id2). Graphs can be either directed or undirected and weighted or unweighted.

<hr>

### Datasets

Choose either Facebook or Amazon as one dataset. Use the DIMACS for the other dataset. You will prompt AI to create a parser to read these files and convert them into a Graph class in Java.

Note the node count, edge count, and whether the graph is directed or weighted — these properties will guide your prompts. 

| Dataset | Source | Nodes | Edges | Directed? | Weighted? | Best For |
|---|---|---|---|---|---|---|
| ego-Facebook | SNAP | ~4,000 | ~88,000 | No | No | BFS, SCC |
| com-amazon | SNAP | ~335,000 | ~925,000 | No | No | SCC, BFS |
| DIMACS NY Road Network | DIMACS | ~264,000 | ~733,000 | Yes | Yes (distance) | BFS, Dijkstra |

- ego-Facebook: https://snap.stanford.edu/data/ego-Facebook.html
- com-amazon: https://snap.stanford.edu/data/com-Amazon.html
- DIMACS NY Road Network: <del>https://www.diag.uniroma1.it/challenge9/download.shtml</del> Pull from this repo instead: https://github.com/lars1050/csc341-f26/blob/main/programming-csc341f26/prog11-ai-graphs/NY_roads_csv.zip


**_Read Files to Build A Graph_**

Ask AI to build a parser to read the two different files and create a graph for each using the above Graph class structure. To test this, create a test file from a dataset with only the first 10 entries and see the results.

Parser Tips by Dataset:

_ego-Facebook and com-amazon (SNAP)_: These are the easiest to parse. The file is a plain integer edge list with # comment lines at the top. Your AI will handle this correctly on the first attempt in almost every case. Just make sure your prompt specifies that lines starting with # should be skipped.

_DIMACS NY Road Network_: The format uses single-letter line prefixes — ‘c’ for comments, ‘p’ for the header, and ‘a’ for edge lines. Each ‘a’ line contains source node, destination node, and weight separated by spaces. Your AI should know this format well and will parse it reliably. Ask it to skip any line that doesn't start with ‘a’.

<hr>

### Graph Algorithm Implementations

Using the graph implementation above, prompt AI to create the following graph algorithms that work with the dataset and Graph class from above. It should be constructed such that the user can interact with the system and select the algorithm.

**Breadth-First Search**: Implement BFS with AI. It should use the Graph representation that you just implemented. To interact with the BFS, you can implement the prompting of the user for a source and destination vertex, and report the distance and path from source to destination.

**Depth-First Search**: Implement DFS with AI. It should use the Graph representation that you just implemented. Create it so that there is an initial source vertex to start. Typically, DFS does not have a designated initial vertex, and it uses whichever one is the first in its list. To interact with the DFS, you can implement the prompting of the user for a source and destination vertex, and report the distance and path from source to destination. Note that DFS is used as part of the Strongly Connected Components (SCC) algorithm, but you are not required to implement SCC.

**Dijkstra's Algorithm**: Implement Dijkstra's algorithm with AI. It should use the Graph representation that you just implemented. To interact with Dijstra, you can implement the prompting of the user for a source and destination vertex, and report the distance and path from source to destination.

> Don't forget to write a short readme to explain how to run the code. The user needs to be able to interact with the code to choose the dataset, algorithm, starting vertex, and destination.

<hr>

### Homework Questions

Submit the implementation via your Gitlab repo. Submit these questions on Moodle.

Please answer the following questions (typed). Please use complete sentences. I think a range of 2-4 sentences per question is reasonable.

Dataset

1. Describe the datasets you selected. How many edges and vertices are there? How are edges and vertices represented in the data file? What did the data represent?

2. Describe the data structures that were used to construct the graph. What data structures did AI use and what are the types stored in those structures?

Comparing Algorithms

3. Run experiments to compare BFS and DFS, then BFS and Dijkstra's on a graph. Prompt for the same source and destination and reflect on the differences in path length. Try a couple of different vertices and see how big of a difference that you get.

4. Explain why there can be very significant differences between the path length results of BFS and DFS. Under what circumstances will you see differences in the paths of a BFS versus Dijkstra's algorithm?

Reflection on Using AI

5. How would you characterize your prompts that produced the best results?

6. Did AI make any design choices — naming, data structures, method signatures — that you would not have made? Were those choices better, worse, or just different?

7. What programming skills do you think that you brought to the process that helped you complete the implementation? How do you think this process would have gone if you did not know how to program?

8. What bugs or correctness problems could you have missed if you did not already understand graph representations? How would you catch those errors if you didn't know about graphs?








