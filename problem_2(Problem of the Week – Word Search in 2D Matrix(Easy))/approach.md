
### Explanation:
- `"FOAM"` appears in the **first column**: F → O → A → M (top to bottom).  
- `"MASS"` appears in the **last row**: M → A → S → S (left to right).  

---

## 📝 Approach

1. **Check Rows (Horizontal Scan)**  
   - For each row, convert it into a string.  
   - Check if the target word is a substring.  

2. **Check Columns (Vertical Scan)**  
   - Loop column by column.  
   - Construct the column string.  
   - Check if the target word is a substring.  

3. **Return Result**  
   - If the word is found in any row or column → return `true`.  
   - Otherwise, return `false`.  

---

## ⏱️ Complexity Analysis
- **Time Complexity:** `O(M * N)`  
  - Scanning all rows = `O(M * N)`  
  - Scanning all columns = `O(M * N)`  
- **Space Complexity:** `O(1)` (ignoring string concatenation overhead).  

---

## 💡 Hint
This is simpler than the full **Word Search backtracking problem**.  
Here, you only need to search in **horizontal and vertical straight lines**, not diagonals or zig-zags.  
