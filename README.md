# 🔍 Searching Algorithms

This README explains three common searching algorithms with figures and icons:

1. 🚶 **Linear Search**  
2. ⚡ **Binary Search (Iterative)**  
3. 🔁 **Binary Search (Recursive)**  

---

## 📘 1. Linear Search

👉 Linear Search checks each element **one by one** until the target is found or the list ends.  
It works on **unsorted** as well as **sorted** arrays.

### 🔑 Steps
1. Start from the first element.  
2. Compare with the target.  
3. Stop if found, else move to the next.  


---

## 📘 2. Binary Search (Iterative)

👉 Binary Search works on **sorted arrays only**.  
It repeatedly divides the array into halves until the target is found.

### 🔑 Steps
1. Find the middle element.  
2. If target = middle → Found.  
3. If target < middle → Search left half.  
4. If target > middle → Search right half.  


---

## 📘 3. Binary Search (Recursive)

👉 Same idea as iterative, but it calls itself on a smaller half of the array.  


---

## 📊 Comparison Table

| Algorithm                  | Works on Sorted? | Time Complexity (Best) | Time Complexity (Worst) | Space |
|-----------------------------|------------------|------------------------|--------------------------|-------|
| 🚶 Linear Search            | No               | O(1)                   | O(n)                     | O(1)  |
| ⚡ Binary Search (Iterative)| Yes              | O(1)                   | O(log n)                 | O(1)  |
| 🔁 Binary Search (Recursive)| Yes              | O(1)                   | O(log n)                 | O(log n) (stack) |

---

## ✅ Conclusion
- Use **Linear Search** for unsorted arrays.  
- Use **Binary Search** for sorted arrays.  
- Iterative version is more memory efficient, while recursive is cleaner to understand.  






