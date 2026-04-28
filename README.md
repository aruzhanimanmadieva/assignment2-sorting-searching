# assignment2-sorting-searching
# Sorting and Searching Algorithm Analysis

## A. Project Overview
This project compares sorting and searching algorithms using execution time.

Algorithms:
- Bubble Sort (basic)
- Heap Sort (advanced)
- Binary Search (searching)

Purpose: analyze performance based on array size and input type.

---

## B. Algorithm Description

### Bubble Sort
Compares adjacent elements and swaps them.
Time Complexity: O(n²)

### Heap Sort
Uses a binary heap structure and repeatedly extracts the largest element.
Time Complexity: O(n log n)

### Binary Search
Searches by dividing the array into halves.
Requires sorted array.
Time Complexity: O(log n)

---
### Screenshots
1.Sorter class(Bubble,Heap sort)
<img width="1771" height="1019" alt="image" src="https://github.com/user-attachments/assets/0929b424-dbf4-41fe-bf5f-39b4c0fecdb2" />
<img width="1829" height="958" alt="image" src="https://github.com/user-attachments/assets/9edf10da-b65d-4ea3-bda9-2d252c1bc691" />

2.Search class(Binary search)
<img width="1903" height="1068" alt="image" src="https://github.com/user-attachments/assets/8a71f740-fc07-4c44-ba1b-8ad2e4b1a4b1" />

3.Experiment class
<img width="1917" height="1119" alt="image" src="https://github.com/user-attachments/assets/92e44844-aeb0-4c1a-9e07-31d5fea65eb0" />
<img width="1850" height="594" alt="image" src="https://github.com/user-attachments/assets/f5eeb2ff-6df0-4981-b77f-5d63d90e8349" />

4.Main Java(Result)
<img width="1916" height="1104" alt="image" src="https://github.com/user-attachments/assets/5748a214-6aff-4209-a43d-8af645809746" />



## C. Experimental Results

| Size | Bubble Random | Heap Random | Bubble Sorted | Heap Sorted | Binary |
|------|-------------|------------|---------------|------------|--------|
| 10   | 6500        | 4700       | 1600          | 3200       | 1900   |
| 100  | 152700      | 62700      | 99100         | 52800      | 1400   |
| 1000 | 4430100     | 137400     | 1425500       | 96900      | 1400   |

---

## D. Analysis

1. Which sorting algorithm performed faster? Why?

Heap Sort performed faster than Bubble Sort because it uses O(n log n) complexity, while Bubble Sort uses O(n²).

2. How does performance change with input size?

When the array size increases:

Bubble Sort becomes much slower
Heap Sort grows slower and remains efficient

3. How does sorted vs unsorted data affect performance?

Bubble Sort works faster on sorted arrays
Heap Sort works almost the same for both sorted and unsorted arrays

4. Do results match Big-O complexity?

Yes, the results match the expected complexity:

Bubble Sort behaves like O(n²)
Heap Sort behaves like O(n log n)

5. Which searching algorithm is more efficient? Why?

Binary Search is more efficient because it reduces the search space by half each time (O(log n)).

 6.Why does Binary Search require a sorted array?

Binary Search needs a sorted array because it must decide:

go left
or go right

Without sorting, this decision is impossible.

## E. Reflection

This project helped me understand how algorithm complexity affects real performance.

I learned that theoretical complexity matches practical results.

The most difficult part was understanding Heap Sort.
