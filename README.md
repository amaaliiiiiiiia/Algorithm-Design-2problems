# Algorithm-Design

## Problem 1: Distance Vector to Graph
### Problem Statement:
Given a vector `V` of `N` integers where `V[i]` represents the distance from node 1 to node `i`, the task is to construct an undirected graph with `N` nodes such that a `Breadth-First Search` (BFS) starting from node 1 yields the exact distances provided in `V`. The solution must use at most `10^6` edges.

### Solution Description
In the `getEdges` method, I create a list for each level to store the nodes belonging to that specific distance. The value `V[i]` represents the distance from the source node to node `i`.
- Validation: I traverse the vector and add nodes to their respective level lists. If any distance `V[i]` exceeds `N`, a valid graph cannot be built, and an empty list is returned. Similarly, if there are multiple source nodes (more than one node at level 0) or if the first node is not the source (`V[1] not equal 0`), the graph is impossible to construct.
- Edge Construction: I iterate through the levels and verify if nodes on the next level (`dist + 1`) can connect to nodes on the current level (`dist`). For each node at level `dist + 1`, I find a parent node at level `dist`, add the edge to the edges list, and increment the edge counter, while ensuring it stays below the `10^6` limit.
- Output: In the main function, if the returned list is empty, I output -1. Otherwise, I display the number of edges (calculated as `edges.size() / 2`) followed by the pairs of nodes.

### Complexity
#### Time Complexity: O(N)
- Grouping nodes by levels: O(N)
- Traversing nodes by levels: O(N)
- Adding edges: O(N) in the worst case

#### Space Complexity: O(N)
- Vector V: O(N)
- edges list: O(2N) in the worst case
- levelNodes list array: O(N)

## Problem 2: Maximum Connected Area
### Problem Statement:
Given an `N x M` matrix of integers, find the area of the largest connected zone where the difference between the maximum and minimum values in that zone is at most `K`. Two cells are considered connected if they are adjacent horizontally or vertically.

### Solution Description
- Preprocessing: While reading the matrix, I store all unique cell values in a list `c`, using a `HashSet` to remove duplicates, and then sort it in ascending order.
- Interval Selection: Using two pointers, I define intervals `[low, high]` such that the condition `high - low <= K` is satisfied.
- BFS Implementation: For each value in the list and for every unvisited cell within the `[low, high]` range, I initiate a `Breadth-First Search`.
The `bfs` method uses a queue to traverse connected cells.
I utilize two direction vectors, `dx` and `dy`, to check all 4 cardinal neighbors (up, down, left, right).
If a neighbor is within matrix bounds, has not been visited, and its value falls within the `[low, high]` interval, it is marked as visited and added to the queue.
- Result: The `bfs` returns the calculated area for that specific zone. In `main`, I track the `best` area found across all possible intervals and display it in the output file.

### Complexity
#### Time Complexity: O(N x M x S)
- Matrix reading and duplicate removal: O(N x M)
- Sorting the list c: O(S x log(S)), where S is the number of unique values.
- Two-pointer traversal: O(S)
- BFS for each interval: O(N x M x S) in the worst case.

#### Space Complexity: O(N x M)
- Matrix C[N][M] and visited matrix: O(N x M)
- List c and HashSet: O(N x M)
- BFS queue: O(N x M)
