

// / Kadane's Algorithmhvjh

// function maxSubArray(arr) {
//     let currmax = 0;
//     let maxsofar = Number.NEGATIVE_INFINITY;

//     for (let i = 0; i < arr.length; i++) {
//         currmax = currmax + arr[i];
//         if (currmax < 0) {
//             currmax = 0;
//         }
//         maxsofar = Math.max(maxsofar, currmax);
//     }
//     return maxsofar;
// }

// // Test Kadane's Algorithm
// let arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4];
// console.log("Maximum Subarray Sum is: " + maxSubArray(arr));

// =======================================================================================================================

// Trapping Rain Water Problem

// let height = [4, 2, 0, 6, 3, 2, 5];
// function trap(height) {
//     let n = height.length;
//     if (n === 0) return 0;
//     let leftmax = new Array(n).fill(0);
//     let rightmax = new Array(n).fill(0);
//     let watertrapped = 0;
//     leftmax[0] = height[0];
//     for (let i = 1; i < n; i++) {
//         leftmax[i] = Math.max(leftmax[i - 1], height[i]);
//     }
//     rightmax[n - 1] = height[n - 1];
//     for (let i = n - 2; i >= 0; i--) {
//         rightmax[i] = Math.max(rightmax[i + 1], height[i]);
//     }
//     for (let i = 0; i < n; i++) {
//         watertrapped += Math.min(leftmax[i], rightmax[i]) - height[i];
//     }
//     return watertrapped;
// }
// console.log("Total Water Trapped: " + trap(height));

// ======================================================================================================================================
// Buy and Sell Stock Problem

// let price = [10, 30, 40, 10, 50, 10, 50];
// function maxprofit(price) {
//     let buyprice = price[0];
//     let profit = 0;
//     for (let i = 1; i < price.length; i++) {
//         if (price[i] >= buyprice) {
//             profit = Math.max(profit, price[i] - buyprice);
//         }
//     }
//     return profit;
// }
// console.log("Maximum profit: " + maxprofit(price));

// =====================================================================================================================
// Bubble Sort

// let arr2 = [2, 4, 5, 10, 4, 2];
// let sortedarray = bubblesort(arr2);

// for (let i = 0; i < sortedarray.length; i++) {
//     console.log(sortedarray[i]);
// }
// function bubblesort(arr) {
//     let temp = 0;
//     for (let j = 0; j < arr.length; j++) {
//         for (let i = 0; i < arr.length - 1; i++) {
//             if (arr[i] > arr[i + 1]) {
//                 temp = arr[i + 1];
//                 arr[i + 1] = arr[i];
//                 arr[i] = temp;
//             }
//         }
//     }
//     return arr;
// }

// ==============================================================================================================================

// Selection Sort

// function selectionSort(arr) {
//     let n = arr.length;

//     // One by one move the boundary of the unsorted subarray
//     for (let i = 0; i < n - 1; i++) {
//         // Find the minimum element in the unsorted subarray
//         let minIndex = i;
//         for (let j = i + 1; j < n; j++) {
//             if (arr[j] < arr[minIndex]) {
//                 minIndex = j; // Found a new smaller element
//             }
//         }

//         // Swap the found minimum element with the first element of the unsorted part
//         let temp = arr[minIndex];
//         arr[minIndex] = arr[i];
//         arr[i] = temp;
//     }
//     return arr;
// }

// // Helper function to print the array
// function printArray(arr) {
//     console.log(arr.join(" "));
// }

// let arr3 = [64, 25, 12, 22, 11];
// console.log("Original Array:");
// printArray(arr3);

// let sortedArr = selectionSort(arr3);

// console.log("Sorted Array:");
// printArray(sortedArr);

// ==========================================================================================
// Insertion Sort

// function insertionSort(arr) {
//     let n = arr.length;

//     for (let i = 1; i < n; i++) {
//         let key = arr[i]; // The element we are currently "inserting"
//         let j = i - 1;

//         /* Move elements of arr[0..i-1], that are
//            greater than key, to one position ahead
//            of their current position */
//         while (j >= 0 && arr[j] > key) {
//             arr[j + 1] = arr[j]; // Shifting
//             j--;
//         }
//         arr[j + 1] = key; // Placing the key in its correct slot
//     }
//     return arr;
// }

// let arr4 = [12, 11, 13, 5, 6];
// let sortedArr4 = insertionSort(arr4);
// console.log("Sorted Array: " + sortedArr4.join(" "));


// ===========================================================================================

// Palindrom

// let str = "RACECARa";
// let n = str.length;
// console.log("Palindrom: ", palindrom(str));
// function palindrom(str){
// for(let i=0;i<str.length/2;i++){
//  if(str[i] == str[n-i-1]){
//     return true;
//  }
//  else{
//     return false;
//  }
// }
// }


// import java.util.*;

// class Node implements Comparable<Node> {
//     int vertex, weight;
//     Node(int v, int w) { vertex = v; weight = w; }
    
//     // Help PriorityQueue sort nodes by weight
//     public int compareTo(Node other) {
//         return this.weight - other.weight;
//     }
// }

// public class Start {
//     public static void shortestPath(int source, int V, ArrayList<ArrayList<Node>> adj) {
//         int[] dist = new int[V];
//         Arrays.fill(dist, Integer.MAX_VALUE); // Start with Infinity
//         dist[source] = 0;

//         PriorityQueue<Node> pq = new PriorityQueue<>();
//         pq.add(new Node(source, 0));

//         while (!pq.isEmpty()) {
//             Node current = pq.poll();
//             int u = current.vertex;

//             // Explore neighbors
//             for (Node neighbor : adj.get(u)) {
//                 int v = neighbor.vertex;
//                 int weight = neighbor.weight;

//                 // Relaxation step
//                 if (dist[u] + weight < dist[v]) {
//                     dist[v] = dist[u] + weight;
//                     pq.add(new Node(v, dist[v]));
//                 }
//             }
//         }

//         // Print results
//         System.out.println("Vertex \t Distance from Source");
//         for (int i = 0; i < V; i++)
//             System.out.println(i + " \t\t " + dist[i]);
//     }

//     public static void main(String[] args) {
//         int V = 5;
//         ArrayList<ArrayList<Node>> adj = new ArrayList<>();
//         for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

//         // Adding edges (source, destination, weight)
//         adj.get(0).add(new Node(1, 9));
//         adj.get(0).add(new Node(2, 6));
//         adj.get(0).add(new Node(3, 5));
//         adj.get(0).add(new Node(4, 3));
//         adj.get(2).add(new Node(1, 2));
//         adj.get(2).add(new Node(3, 4));

//         shortestPath(0, V, adj);
//     }
// }

String s1 = "Apple";
String s2 = "Banana";

System.out.println(s1.compareTo(s2)); // Returns a negative number (-1)