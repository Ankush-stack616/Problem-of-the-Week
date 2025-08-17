## 📝 Approach

1. **Calculate the Total Sum**  
   - Find the sum of all elements in the array.  
   - If the sum is **odd**, it's impossible to split it into two equal subsets → return `false`.

2. **Set the Target**  
   - If the total sum is even, the problem reduces to finding whether there exists a **subset** whose sum is `target = totalSum / 2`.  
   - If such a subset exists, then the remaining elements automatically form the other subset with the same sum.

3. **Use Dynamic Programming (Subset Sum)**  
   - We use a 1D boolean DP array `dp[target + 1]`, where:  
     - `dp[j] = true` → means there exists a subset with sum `j`.  
     - `dp[0] = true` (empty subset always possible).  

4. **Iterate Through Numbers**  
   - For each number `num` in the array, update the DP array **backwards**:  
     ```
     for j = target → num:
         dp[j] = dp[j] OR dp[j - num]
     ```
   - This ensures each number is only used once.

5. **Final Answer**  
   - At the end, if `dp[target]` is true → partition is possible.  
   - Otherwise, return false.

---

## ⏱️ Complexity Analysis
- **Time Complexity:** `O(n * target)`  
  where `n` is the number of elements, and `target = totalSum / 2`.  
- **Space Complexity:** `O(target)`  
  due to the 1D DP array.
