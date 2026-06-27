class Solution {
    public List<Integer> getRow(int rowIndex) {
        // Result list to store the row
        List<Integer> row = new ArrayList<>();
        
        // First value of the row is always 1
        long val = 1;
        row.add(1);
        
        // Compute remaining values using the relation:
        // C(n, k) = C(n, k-1) * (n-k) / k
        for (int k = 1; k <=rowIndex; k++) {
            val = val * (rowIndex - k+1) / k;
            row.add((int)val);
        }
        
        return row;
    
    }
}