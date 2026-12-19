import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> ans = new ArrayList<>();
        // 1 << n calculates 2^n
        int totalNumbers = 1 << n;
        
        for (int i = 0; i < totalNumbers; i++) {
            // XOR the current number with itself shifted right by 1
            ans.add(i ^ (i >> 1));
        }
        
        return ans;
    }
}

// Time Complexity: O(2^n)
// Space Complexity: O(1) auxiliary space (O(2^n) including the output list)
