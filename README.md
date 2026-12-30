# DSA Algorithm Visualizer

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A22?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java_Swing-blue?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

A Java Swing desktop app for learning data structures and algorithms by
watching them run step by step. Each module animates one topic on a canvas,
with controls, pseudocode or trace output, and an animation-speed slider.

This is a student learning project, not a production library. The
visualizations are simplified teaching models: for example, the memory
module draws a simulated grid with made-up addresses, and the BST module
shows insertion only (no deletion, search, or rebalancing).

**Developed by:** [Syad Alvi (alvi164)](https://github.com/alvi164)

---

## Modules

The app opens with seven tabs (`MainApp`):

1. **Sorting Algorithms** (`SortingModule`) — Selection, Bubble, Insertion,
   Merge, and Quick Sort drawn as bars, with pseudocode highlighting, a
   live commentary line, play/pause/reset, random data, and manual
   comma-separated input.
2. **DSA Fundamentals Tour** (`DSAFundamentalsTourModule`) — a slide tour
   covering complexity growth, memory types, linked lists, stacks and
   queues, trees, and graphs.
3. **Graph Traversal** (`GraphTraversalModule`) — build a graph by clicking
   and dragging on the canvas, then run Breadth-First Search (BFS) or
   Depth-First Search (DFS) with a step-by-step trace of the queue/stack.
4. **Stack & Queue** (`StackQueueModule`) — push/pop, enqueue/dequeue, and
   priority-queue insertion animations with a trace log.
5. **BST & Heaps** (`BSTHeapModule`) — insert values into a Binary Search
   Tree, a Min-Heap, or a Max-Heap and watch the node travel to its place.
   Heap mode also shows the underlying array representation.
6. **Linked List** (`LinkedListModule`) — add and delete nodes at an index,
   with head/tail/temporary pointers and simulated node addresses.
7. **Memory Allocation** (`MemoryModule`) — a simulated RAM grid contrasting
   how an array's elements sit contiguously with how tree nodes are
   scattered. Addresses shown are illustrative, not real process memory.

`GraphTreeViewerModule` (static connected/disconnected graph and
balanced/imbalanced tree diagrams) exists in the source but is not
currently wired into the tab list.

All modules extend `BaseModulePanel`, which provides the shared layout
(control panel, canvas, speed slider). Sorting and graph traversal run on
background threads so the Swing UI stays responsive, with pause/resume
handled through `volatile` flags and a synchronized pause lock.

---

## Screenshots

Screenshots are not included yet.

<!-- TODO: add screenshots under docs/screenshots/ and link them here, e.g.
![Sorting module](docs/screenshots/sorting.png)
![Graph traversal module](docs/screenshots/graph-traversal.png)
-->

---

## Getting Started

### Prerequisites

- **JDK 21** (the project compiles with `maven.compiler.release` set to 21).
- **Apache Maven** 3.9 or newer recommended.
- A graphical display: this is a Swing GUI app, so it will not open a
  window in a headless environment.

### Clone and run

```bash
git clone https://github.com/alvi164/DSA-Algorithm-Visualizer.git
cd DSA-Algorithm-Visualizer
mvn exec:java
```

`mvn exec:java` runs the entry point configured in `pom.xml`
(`org.example.Launch`), which sets the Nimbus look and feel and opens the
main window.

### Build a runnable jar

```bash
mvn package
java -jar target/DSA-Algorithm-Visualizer-1.0-SNAPSHOT.jar
```

The jar manifest's `Main-Class` is `org.example.Launch`, so no classpath
arguments are needed. There are no runtime dependencies beyond the JDK;
JUnit is test-scoped only.

---

## Tests

JUnit 5 tests cover the sorting algorithms in `SortingModule`. The test
subclass overrides the animation hooks, so the sorts run instantly without
opening a window.

```bash
mvn test
```

Covered: all five sorts on a fixed unsorted array, plus edge cases across
every algorithm (empty, single element, two elements, already sorted,
reverse sorted, duplicates, negative and zero values, and a larger
deterministic array checked against `Arrays.sort`).

The other modules keep their logic private and mixed with animation
threads and repaint calls, so they have no unit tests yet. Extracting that
logic into plain, Swing-free classes is the planned next step before
testing graph traversal, BST, and heap behaviour.

---

## Project layout

```text
pom.xml                     Maven build (Java 21, JUnit 5, exec + jar plugins)
src/main/java/org/example/  Launch (entry point), MainApp (tabs), modules
src/test/java/org/example/  SortingModuleTest
.github/dependabot.yml      Weekly Maven and GitHub Actions update checks
LICENSE                     MIT license
```

---

## License

MIT. See [LICENSE](LICENSE).
